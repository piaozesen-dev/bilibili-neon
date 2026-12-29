package com.android.purebilibili.core.store

/** 小窗、音频和画质编辑共用一次存储快照；仅保存真实配置，不作为加载占位。 */
internal data class PlaybackPreferencesSettings(
    val miniPlayerMode: SettingsManager.MiniPlayerMode,
    val stopPlaybackOnExit: Boolean,
    val backgroundPlaybackEnabled: Boolean,
    val audioFocusEnabled: Boolean,
    val audioModeAutoPipEnabled: Boolean,
    val audioNowPlayingBarEnabled: Boolean,
    val audioNowPlayingBarImmersiveEnabled: Boolean,
    val audioNowPlayingBarOpensAudioMode: Boolean,
    val musicPlayerUiStyle: SettingsManager.MusicPlayerUiStyle = SettingsManager.MusicPlayerUiStyle.ALBUM,
    val musicLyricsUiStyle: SettingsManager.MusicLyricsUiStyle,
    val loudnessNormalizationEnabled: Boolean,
    val audioSpectrumEnabled: Boolean,
    val startupAutoPlayEnabled: Boolean,
    val listenVideoAutoResume: Boolean,
    val wifiQuality: Int,
    val mobileQuality: Int,
    val autoHighestQualityEnabled: Boolean,
    val videoCodecPreference: String,
    val videoSecondCodecPreference: String,
    val defaultAudioQuality: Int,
    val dataSaverMode: SettingsManager.DataSaverMode,
    val superIslandMediaShareEnabled: Boolean = true,
)

internal data class ResolvedPlaybackExitPreferences(
    val miniPlayerMode: SettingsManager.MiniPlayerMode,
    val stopPlaybackOnExit: Boolean,
    val backgroundPlaybackEnabled: Boolean,
)

internal fun resolveStoredPlaybackExitPreferences(
    rawMiniPlayerMode: Int?,
    rawStopPlaybackOnExit: Boolean?,
    rawBackgroundPlaybackEnabled: Boolean?,
): ResolvedPlaybackExitPreferences {
    val miniPlayerMode = SettingsManager.MiniPlayerMode.fromValue(
        rawMiniPlayerMode ?: SettingsManager.MiniPlayerMode.OFF.value
    )
    // bilibili-neon 默认开启后台听视频（退出/切后台继续播放音频），用户手动关闭后按显式设置生效。
    val defaultBackgroundActive =
        rawStopPlaybackOnExit != true && rawBackgroundPlaybackEnabled != false
    return ResolvedPlaybackExitPreferences(
        miniPlayerMode = miniPlayerMode,
        stopPlaybackOnExit = rawStopPlaybackOnExit ?: !defaultBackgroundActive,
        backgroundPlaybackEnabled = rawBackgroundPlaybackEnabled ?: defaultBackgroundActive,
    )
}
