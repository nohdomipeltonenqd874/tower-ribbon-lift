package com.Notpefo1.Quqgen.presentation.rules

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.theme.BackgroundBase
import com.Notpefo1.Quqgen.core.theme.SurfaceAlt
import com.Notpefo1.Quqgen.core.theme.SurfaceSunken
import com.Notpefo1.Quqgen.core.theme.SurfaceWhite
import com.Notpefo1.Quqgen.core.theme.TextPrimary
import com.Notpefo1.Quqgen.core.theme.TextSecondary
import com.Notpefo1.Quqgen.core.ui.ScreenBackground
import com.Notpefo1.Quqgen.core.ui.SecondaryButton

@Composable
fun RulesPanel(onMenu: () -> Unit) {
    ScreenBackground(
        overlay = Brush.verticalGradient(
            0f to BackgroundBase.copy(alpha = 0.55f),
            1f to SurfaceAlt.copy(alpha = 0.95f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.rules_title),
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(18.dp))

            RuleStepCard(
                spriteRes = R.drawable.sprite_1,
                titleRes = R.string.rules_step_1_title,
                bodyRes = R.string.rules_step_1_body
            )
            Spacer(modifier = Modifier.height(14.dp))
            RuleStepCard(
                spriteRes = R.drawable.sprite_2,
                titleRes = R.string.rules_step_2_title,
                bodyRes = R.string.rules_step_2_body
            )
            Spacer(modifier = Modifier.height(14.dp))
            RuleStepCard(
                spriteRes = R.drawable.sprite_5,
                titleRes = R.string.rules_step_3_title,
                bodyRes = R.string.rules_step_3_body
            )

            Spacer(modifier = Modifier.height(18.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = SurfaceSunken.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, SurfaceSunken)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = stringResource(R.string.rules_note_sparkle),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.rules_note_tangle),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                modifier = Modifier.fillMaxWidth(),
                leadingPainter = painterResource(R.drawable.icon_home),
                leadingDescription = null
            )

            Spacer(modifier = Modifier.height(36.dp))
        }
    }
}

@Composable
private fun RuleStepCard(spriteRes: Int, titleRes: Int, bodyRes: Int) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        color = SurfaceWhite.copy(alpha = 0.88f),
        border = BorderStroke(1.dp, SurfaceSunken),
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            Image(
                painter = painterResource(spriteRes),
                contentDescription = null,
                modifier = Modifier.size(56.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = stringResource(titleRes),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(bodyRes),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
    }
}
