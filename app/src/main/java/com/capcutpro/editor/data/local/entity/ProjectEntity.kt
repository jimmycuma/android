package com.capcutpro.editor.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.capcutpro.editor.data.local.converter.Converters

@Entity(tableName = "projects")
@TypeConverters(Converters::class)
data class ProjectEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val createdAt: Long,
    val updatedAt: Long,
    val durationMs: Long,
    val resolution: String, // "1080p", "720p", "480p"
    val frameRate: Int,
    val videoTracksJson: String, // JSON serialized List<VideoTrack>
    val audioTracksJson: String, // JSON serialized List<AudioTrack>
    val textOverlaysJson: String, // JSON serialized List<TextOverlay>
    val imageOverlaysJson: String, // JSON serialized List<ImageOverlay>
    val transitionsJson: String, // JSON serialized List<Transition>
    val exportSettingsJson: String, // JSON serialized ExportSettings
    val thumbnailPath: String?
)
