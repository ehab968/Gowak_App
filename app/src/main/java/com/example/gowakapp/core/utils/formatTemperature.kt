import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.BaselineShift
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.example.gowakapp.R
import com.example.gowakapp.core.utils.AppConstants

@Composable
fun formatTemperature(
    value: String,
    unit: String,
    fontSize: TextUnit = 12.sp
): AnnotatedString {

    val unitSymbol = when (unit) {
        AppConstants.METRIC -> stringResource(R.string.c)
        AppConstants.IMPERIAL -> stringResource(R.string.f)
        AppConstants.STANDARD -> stringResource(R.string.k)
        else -> ""
    }

    return buildAnnotatedString {

        append(value)

        withStyle(
            SpanStyle(
                fontSize = fontSize,
                baselineShift = BaselineShift.Superscript
            )
        ) {
            append("°$unitSymbol")
        }
    }
}