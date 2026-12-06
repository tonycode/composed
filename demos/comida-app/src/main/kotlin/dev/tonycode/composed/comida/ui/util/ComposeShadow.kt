package dev.tonycode.composed.comida.ui.util

import android.graphics.BlurMaskFilter
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativePaint
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// origin: https://gist.github.com/Andrew0000/3edb9c25ebc20a2935c9ff4805e05f5d
fun Modifier.shadowCustom(
    color: Color = Color.Black,
    offsetX: Dp = 0.dp,
    offsetY: Dp = 0.dp,
    blurRadius: Dp = 0.dp,
    shapeRadius: Dp = 0.dp,
) = composed {
    val paint: Paint = remember { Paint() }
    val blurRadiusPx = blurRadius.px(LocalDensity.current)
    val maskFilter =
        remember {
            BlurMaskFilter(blurRadiusPx, BlurMaskFilter.Blur.NORMAL)
        }

    drawBehind {
        // Do not draw a blurred shadow before API 28 (Android 9). Draw nothing there.
        //
        // The problem: below API 28, the hardware canvas ignores the BlurMaskFilter. The paint then
        // draws a solid, offset rectangle: a grey tile behind the element, not a soft shadow.
        //
        // The cause, from the AOSP source (frameworks/base/libs/hwui):
        // - Properties.cpp, getRenderPipelineType(): the default HWUI renderer is "opengl" on
        //   Android 8.0 and 8.1, and "skiagl" from Android 9.0 (API 28).
        // - PathCache.cpp, initPaint() (android-8.0.0_r1): the old OpenGL pipeline calls
        //   paint.setMaskFilter(nullptr), so it drops the blur.
        // - The Skia pipeline sends the paint to Skia without changes, so Skia applies the blur.
        // The "Hardware acceleration" docs give no API level for setMaskFilter() (the table shows ✗),
        // so the docs cannot give this cut-off. Other Paint rows in that table show API 28.
        //
        // Emulator checks (Comida main screen, menu button and category chips, build without this guard):
        // - API 24, 26 and 27 (debug.hwui.renderer not set, so the OpenGL default): grey tiles.
        // - API 28 (debug.hwui.renderer=skiagl), 29 and 34: soft shadows.
        // API 27 is the last level with the OpenGL default, so a level below 28 is not possible.
        // API 25 is not tested. It also has the OpenGL default.
        if (blurRadius != 0.dp && Build.VERSION.SDK_INT < Build.VERSION_CODES.P) return@drawBehind

        drawIntoCanvas { canvas ->
            val frameworkPaint = paint.nativePaint
            if (blurRadius != 0.dp) {
                frameworkPaint.maskFilter = maskFilter
            }
            frameworkPaint.color = color.toArgb()

            val leftPixel = offsetX.toPx()
            val topPixel = offsetY.toPx()
            val rightPixel = size.width + leftPixel
            val bottomPixel = size.height + topPixel

            if (shapeRadius > 0.dp) {
                val radiusPx = shapeRadius.toPx()
                canvas.drawRoundRect(
                    left = leftPixel,
                    top = topPixel,
                    right = rightPixel,
                    bottom = bottomPixel,
                    radiusX = radiusPx,
                    radiusY = radiusPx,
                    paint = paint,
                )
            } else {
                canvas.drawRect(
                    left = leftPixel,
                    top = topPixel,
                    right = rightPixel,
                    bottom = bottomPixel,
                    paint = paint,
                )
            }
        }
    }
}

private fun Dp.px(density: Density): Float = with(density) { toPx() }

@Preview(
    widthDp = 160,
    heightDp = 160,
    showBackground = true,
    backgroundColor = 0xffffff,
)
@Composable
private fun Preview() {
    Box(
        modifier =
            Modifier
                .requiredSize(100.dp)
                .background(Color.Yellow),
    ) {
        Box(
            modifier =
                Modifier
                    .fillMaxSize()
                    .padding(25.dp)
                    .shadowCustom(
                        offsetX = 0.dp,
                        offsetY = 6.dp,
                        blurRadius = 8.dp,
                    ),
        ) {
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .background(Color.Blue),
            ) {
            }
        }
    }
}
