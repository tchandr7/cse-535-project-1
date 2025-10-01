package com.example.contextmonitoringapp

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Color
import android.media.MediaMetadataRetriever
import android.net.Uri
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.math.min

// MODIFIED: The function now accepts a Context instead of a ContentResolver
suspend fun heartRateCalculator(uri: Uri, context: Context): Int {
    return withContext(Dispatchers.IO) {
        val retriever = MediaMetadataRetriever()

        // MODIFIED: This is a more robust way to open the video file.
        // It works for both camera videos and our test video.
        retriever.setDataSource(context, uri)

        // The rest of the function remains the same
        val frameList = ArrayList<Bitmap>()
        try {
            val duration =
                retriever.extractMetadata(
                    MediaMetadataRetriever.METADATA_KEY_VIDEO_FRAME_COUNT
                )
            val frameDuration = min(duration!!.toInt(), 425)
            var i = 10
            while (i < frameDuration) {
                val bitmap = retriever.getFrameAtIndex(i)
                bitmap?.let { frameList.add(it) }
                i += 15
            }
        } catch (e: Exception) {
            Log.d("HeartRateCalculator", "Frame extraction failed: ${e.message}")
            throw e // Re-throw the exception to be caught in the Activity
        } finally {
            retriever.release()
        }

        var redBucket: Long
        var pixelCount: Long = 0
        val a = mutableListOf<Long>()
        for (i in frameList) {
            redBucket = 0
            for (y in 350 until 450) {
                for (x in 350 until 450) {
                    val c: Int = i.getPixel(x, y)
                    pixelCount++
                    redBucket += Color.red(c) + Color.blue(c) + Color.green(c)
                }
            }
            a.add(redBucket)
        }
        val b = mutableListOf<Long>()
        for (i in 0 until a.lastIndex - 5) {
            val temp = (a[i] + a[i+1] + a[i+2] + a[i+3] + a[i+4]) / 4
            b.add(temp)
        }
        var x = b.elementAt(0)
        var count = 0
        for (i in 1 until b.lastIndex) {
            val p = b.elementAt(i)
            if ((p - x) > 3500) {
                count += 1
            }
            x = b.elementAt(i)
        }
        val rate = ((count.toFloat()) * 60).toInt()
        (rate / 4)
    }
}