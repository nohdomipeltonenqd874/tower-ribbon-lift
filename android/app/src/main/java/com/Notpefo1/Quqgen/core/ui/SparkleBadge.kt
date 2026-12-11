package com.Notpefo1.Quqgen.core.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Notpefo1.Quqgen.R
import com.Notpefo1.Quqgen.core.theme.RibbonStar
import com.Notpefo1.Quqgen.core.theme.SurfaceSunken
import com.Notpefo1.Quqgen.core.theme.TextPrimary

@Composable
fun SparkleBadge(
    count: Int,
    modifier: Modifier = Modifier
) {
    val description = stringResource(R.string.sparkle_state, count)
    Surface(
        modifier = modifier.height(32.dp).semantics { stateDescription = description },
        shape = RoundedCornerShape(16.dp),
        color = SurfaceSunken
    ) {
        Row(
            modifier = Modifier.fillMaxHeight().padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.sparkle_glyph),
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 15.sp),
                color = RibbonStar
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 16.sp),
                color = TextPrimary
            )
        }
    }
}
