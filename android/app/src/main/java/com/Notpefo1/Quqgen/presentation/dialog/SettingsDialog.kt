package com.Notpefo1.Quqgen.presentation.dialog

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.theme.PrimaryPink
import com.Notpefo1.Quqgen.core.theme.SurfaceAlt
import com.Notpefo1.Quqgen.core.theme.SurfaceSunken
import com.Notpefo1.Quqgen.core.theme.SurfaceWhite
import com.Notpefo1.Quqgen.core.theme.TextInverse
import com.Notpefo1.Quqgen.core.theme.TextPrimary
import com.Notpefo1.Quqgen.core.theme.TextSecondary
import com.Notpefo1.Quqgen.core.ui.SecondaryButton

@Composable
fun SettingsDialog(
    bigHandles: Boolean,
    calmMotion: Boolean,
    startingFloors: Int,
    onBigHandles: (Boolean) -> Unit,
    onCalmMotion: (Boolean) -> Unit,
    onStartingFloors: (Int) -> Unit,
    onClose: () -> Unit
) {
    Dialog(onDismissRequest = onClose) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = SurfaceWhite,
            border = BorderStroke(1.dp, SurfaceSunken),
            shadowElevation = 12.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.settings_title),
                    style = MaterialTheme.typography.headlineMedium,
                    color = TextPrimary,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(18.dp))

                ToggleRow(
                    title = stringResource(R.string.settings_big_handles),
                    note = stringResource(R.string.settings_big_handles_note),
                    checked = bigHandles,
                    onChange = onBigHandles
                )

                Spacer(modifier = Modifier.height(12.dp))

                ToggleRow(
                    title = stringResource(R.string.settings_calm_motion),
                    note = stringResource(R.string.settings_calm_motion_note),
                    checked = calmMotion,
                    onChange = onCalmMotion
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = stringResource(R.string.settings_start_floors),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    for (option in 4..6) {
                        FloorOption(
                            value = option,
                            selected = startingFloors == option,
                            onSelect = { onStartingFloors(option) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                SecondaryButton(
                    text = stringResource(R.string.settings_close),
                    onClick = onClose,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun ToggleRow(
    title: String,
    note: String,
    checked: Boolean,
    onChange: (Boolean) -> Unit
) {
    val description = stringResource(
        if (checked) R.string.option_on else R.string.option_off
    )
    Surface(
        modifier = Modifier.fillMaxWidth().semantics { stateDescription = description },
        shape = RoundedCornerShape(18.dp),
        color = SurfaceAlt,
        border = BorderStroke(1.dp, SurfaceSunken)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = note,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
            Switch(
                checked = checked,
                onCheckedChange = onChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = TextInverse,
                    checkedTrackColor = PrimaryPink,
                    uncheckedThumbColor = TextInverse,
                    uncheckedTrackColor = SurfaceSunken
                )
            )
        }
    }
}

@Composable
private fun FloorOption(
    value: Int,
    selected: Boolean,
    onSelect: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    Box(
        modifier = modifier
            .height(52.dp)
            .clip(shape)
            .background(if (selected) PrimaryPink else SurfaceAlt)
            .border(1.5.dp, if (selected) PrimaryPink else SurfaceSunken, shape)
            .clickable(onClick = onSelect),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.titleLarge,
            color = if (selected) TextInverse else TextSecondary
        )
    }
}
