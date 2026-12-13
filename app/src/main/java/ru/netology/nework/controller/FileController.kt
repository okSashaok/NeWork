package ru.netology.nework.controller

import android.content.Context
import android.content.res.AssetFileDescriptor
import android.net.Uri
import android.provider.OpenableColumns

class FileController(
    private val uri: Uri,
    private val requireContext: Context
) {
    fun fileSizeMetadata(): Long {
        return try {
            val columnSize = requireContext.contentResolver.query(
                uri,
                arrayOf(OpenableColumns.SIZE),
                null,
                null,
                null
            )?.use { cursor ->
                val sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE)
                if (sizeIndex != -1 && cursor.moveToFirst() && !cursor.isNull(sizeIndex)) {
                    cursor.getLong(sizeIndex)
                } else {
                    null
                }
            }
            if (columnSize != null && columnSize >= 0L) {
                return columnSize
            }
            val afd: AssetFileDescriptor? =
                requireContext.contentResolver.openAssetFileDescriptor(uri, "r")
            val descriptorLength = afd?.use { descriptor ->
                val len = descriptor.length
                if (len != AssetFileDescriptor.UNKNOWN_LENGTH) len else null
            }
            if (descriptorLength != null && descriptorLength >= 0L) {
                return descriptorLength
            }
            -1L
        } catch (_: Exception) {
            -1L
        }
    }

    fun determiningFileSize(): Long {
        return try {
            requireContext.contentResolver.openInputStream(uri)?.use { input ->
                val buffer = ByteArray(DEFAULT_BUFFER_SIZE)
                var totalBytes = 0L
                while (true) {
                    val read = input.read(buffer)
                    if (read == -1) break
                    totalBytes += read
                }
                totalBytes
            } ?: -1L
        } catch (_: Exception) {
            -1L
        }
    }
}