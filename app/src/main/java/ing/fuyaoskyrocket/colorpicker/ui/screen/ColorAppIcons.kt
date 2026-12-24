package ing.fuyaoskyrocket.colorpicker.ui.screen

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import ing.fuyaoskyrocket.colorpicker.R
import ing.fuyaoskyrocket.ui.AppIconOption

internal object ColorLauncherAliases {
    const val Default = "ing.fuyaoskyrocket.colorpicker.LauncherDefault"
    const val Violet = "ing.fuyaoskyrocket.colorpicker.LauncherViolet"
    const val Obsidian = "ing.fuyaoskyrocket.colorpicker.LauncherObsidian"
    const val Monet = "ing.fuyaoskyrocket.colorpicker.LauncherMonet"
    const val Classic = "ing.fuyaoskyrocket.colorpicker.LauncherClassic"

    val all = listOf(Default, Violet, Obsidian, Monet, Classic)
}

@Composable
internal fun colorAppIcons(): List<AppIconOption> = listOf(
    AppIconOption(
        id = "ceramic",
        aliasName = ColorLauncherAliases.Default,
        label = stringResource(R.string.app_icon_ceramic_label),
        previewRes = R.mipmap.ic_launcher,
        summary = stringResource(R.string.app_icon_ceramic_summary),
        isDefault = true,
    ),
    AppIconOption(
        id = "violet",
        aliasName = ColorLauncherAliases.Violet,
        label = stringResource(R.string.app_icon_violet_label),
        previewRes = R.mipmap.ic_launcher_violet,
        summary = stringResource(R.string.app_icon_violet_summary),
    ),
    AppIconOption(
        id = "obsidian",
        aliasName = ColorLauncherAliases.Obsidian,
        label = stringResource(R.string.app_icon_obsidian_label),
        previewRes = R.mipmap.ic_launcher_obsidian,
        summary = stringResource(R.string.app_icon_obsidian_summary),
    ),
    AppIconOption(
        id = "monet",
        aliasName = ColorLauncherAliases.Monet,
        label = stringResource(R.string.app_icon_monet_label),
        previewRes = R.mipmap.ic_launcher_monet,
        summary = stringResource(R.string.app_icon_monet_summary),
    ),
    AppIconOption(
        id = "classic",
        aliasName = ColorLauncherAliases.Classic,
        label = stringResource(R.string.app_icon_classic_label),
        previewRes = R.mipmap.ic_launcher_classic,
        summary = stringResource(R.string.app_icon_classic_summary),
    ),
)
