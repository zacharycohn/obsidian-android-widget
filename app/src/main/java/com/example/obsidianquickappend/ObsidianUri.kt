package com.example.obsidianquickappend

import android.net.Uri

internal object ObsidianUri {
    /**
     * Builds an Obsidian URI using the documented format:
     * obsidian://new?vault=...&file=...&content=...&append=true&silent=true
     *
     * Vault names with spaces are handled via Uri.Builder query encoding.
     */
    fun buildAppendToFileUri(
        vaultName: String,
        filePath: String,
        content: String,
    ): Uri {
        return Uri.Builder()
            .scheme("obsidian")
            .authority("new")
            .appendQueryParameter("vault", vaultName)
            .appendQueryParameter("file", filePath)
            .appendQueryParameter("content", content)
            .appendQueryParameter("append", "true")
            .appendQueryParameter("silent", "true")
            .build()
    }
}

