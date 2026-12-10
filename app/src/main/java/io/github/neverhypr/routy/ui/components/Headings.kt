package io.github.neverhypr.routy.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.neverhypr.routy.model.appConfig
import io.github.neverhypr.routy.ui.theme.DisplaySmallRounded
import io.github.neverhypr.routy.ui.theme.TitleLargeRounded
import io.github.neverhypr.routy.ui.theme.TitleMediumRounded
import io.github.neverhypr.routy.ui.theme.withRond0

@Composable
fun MoviHeading(
    text: String,
    modifier: Modifier = Modifier,
    level: Int = 2,
    pill: Boolean = level != 1,
    style: TextStyle? = null
) {
    val headingStyle = style ?: when (level) {
        1 -> DisplaySmallRounded.copy(fontWeight = FontWeight.Medium)
        3 -> TitleMediumRounded
        else -> TitleLargeRounded.copy(fontWeight = FontWeight.Medium)
    }
    Text(
        text = text,
        style = headingStyle,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = if (pill) {
            modifier.padding(horizontal = 13.dp, vertical = 4.dp)
        } else {
            modifier
        }
    )
}

@Composable
fun SupportingText(
    text: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.bodySmall.withRond0()
) {
    Text(
        text = text,
        style = style,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier
    )
}

@Composable
fun SectionTitle(
    title: String,
    modifier: Modifier = Modifier,
    description: String? = null,
    action: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.weight(1f)) {
            MoviHeading(text = title, level = 2)
            if (description != null) {
                SupportingText(
                    text = description,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }
        if (action != null) {
            action()
        }
    }
}

@Composable
fun Brand(
    modifier: Modifier = Modifier,
    text: String = appConfig.appName
) {
    Text(
        text = text,
        style = TitleLargeRounded.copy(
            fontWeight = FontWeight.Bold,
            letterSpacing = (-0.2).sp
        ),
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier
    )
}
