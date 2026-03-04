package com.capcutpro.editor.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "video_clips",
    foreignKeys = [
        ForeignKey(
            entity = ProjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("projectId")]
)
data class VideoClipEntity(
    @PrimaryKey
    val id: String,
    val projectId: String,
    val trackIndex: Int, // 0 = main video, 1+ = overlays
    val sourcePath: String,
    val startTimeMs: Long, // Start time in project timeline
    val endTimeMs: Long, // End time in project timeline
    val clipStartMs: Long, // Start time in source video
    val clipEndMs: Long, // End time in source video
    val durationMs: Long,
    val speed: Float, // 0.2x - 4.0x
    val volume: Float, // 0.0 - 1.0
    val rotation: Int, // 0, 90, 180, 270
    val isFlippedHorizontal: Boolean,
    val isFlippedVertical: Boolean,
    val filterJson: String?, // JSON serialized Filter
    val cropJson: String?, // JSON serialized CropSettings
    val positionX: Float, // 0.0 - 1.0 (relative to center)
    val positionY: Float,
    val scale: Float,
    val orderIndex: Int // Display order within track
)
