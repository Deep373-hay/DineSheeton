package com.dinesheeton.app.data

import android.content.Context
import android.content.Intent
import android.net.Uri
import com.dinesheeton.app.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

data class ReleaseUpdateInfo(
    val tagName: String,
    val versionName: String,
    val title: String,
    val notes: String,
    val downloadUrl: String,
    val releasePageUrl: String,
    val assetName: String,
    val sizeBytes: Long,
)

sealed class UpdateCheckResult {
    data class Available(val info: ReleaseUpdateInfo) : UpdateCheckResult()
    data class UpToDate(val currentVersion: String) : UpdateCheckResult()
    data class Error(val message: String) : UpdateCheckResult()
}

/**
 * Checks GitHub Releases for newer Dinecision versions and opens the verified
 * release download page in Android's browser so the app does NOT require the
 * restricted REQUEST_INSTALL_PACKAGES permission.
 */
object AppUpdater {
    private const val API_LATEST = "https://api.github.com/repos/${BuildConfig.GITHUB_REPO}/releases/latest"

    suspend fun checkLatestRelease(currentVersion: String = BuildConfig.VERSION_NAME): UpdateCheckResult =
        withContext(Dispatchers.IO) {
            try {
                val conn = (URL(API_LATEST).openConnection() as HttpURLConnection).apply {
                    requestMethod = "GET"
                    setRequestProperty("Accept", "application/vnd.github+json")
                    setRequestProperty("User-Agent", "Dinecision-Android/${BuildConfig.VERSION_NAME}")
                    connectTimeout = 10000
                    readTimeout = 10000
                }
                val code = conn.responseCode
                if (code != 200) {
                    return@withContext UpdateCheckResult.Error("GitHub returned HTTP $code")
                }
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                conn.disconnect()

                val json = JSONObject(body)
                val tag = json.optString("tag_name", "").trim()
                val remoteVer = tag.removePrefix("v").removePrefix("V").trim()
                val title = json.optString("name", "Dinecision $tag")
                val notes = json.optString("body", "Bug fixes and improvements.")
                val htmlUrl = json.optString(
                    "html_url",
                    "https://github.com/${BuildConfig.GITHUB_REPO}/releases/latest",
                )

                val assets = json.optJSONArray("assets")
                var apkUrl = ""
                var apkName = ""
                var apkSize = 0L
                if (assets != null) {
                    for (i in 0 until assets.length()) {
                        val a = assets.getJSONObject(i)
                        val name = a.optString("name", "")
                        if (name.endsWith(".apk", ignoreCase = true)) {
                            apkUrl = a.optString("browser_download_url", "")
                            apkName = name
                            apkSize = a.optLong("size", 0L)
                            break
                        }
                    }
                }

                if (isNewerVersion(remoteVer, currentVersion)) {
                    UpdateCheckResult.Available(
                        ReleaseUpdateInfo(
                            tagName = tag,
                            versionName = remoteVer,
                            title = title,
                            notes = notes,
                            downloadUrl = apkUrl.ifEmpty { htmlUrl },
                            releasePageUrl = htmlUrl,
                            assetName = apkName.ifEmpty { "Dinecision-$tag.apk" },
                            sizeBytes = apkSize,
                        ),
                    )
                } else {
                    UpdateCheckResult.UpToDate(currentVersion)
                }
            } catch (e: Exception) {
                UpdateCheckResult.Error(e.localizedMessage ?: "Unable to check for updates (offline?).")
            }
        }

    fun openReleaseDownload(context: Context, info: ReleaseUpdateInfo) {
        val target = info.downloadUrl.ifEmpty { info.releasePageUrl }
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(target)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }

    fun isNewerVersion(remote: String, current: String): Boolean {
        val rParts = remote.split(".").map { it.filter(Char::isDigit).toIntOrNull() ?: 0 }
        val cParts = current.split(".").map { it.filter(Char::isDigit).toIntOrNull() ?: 0 }
        val maxLen = maxOf(rParts.size, cParts.size)
        for (i in 0 until maxLen) {
            val r = rParts.getOrElse(i) { 0 }
            val c = cParts.getOrElse(i) { 0 }
            if (r > c) return true
            if (r < c) return false
        }
        return false
    }
}
