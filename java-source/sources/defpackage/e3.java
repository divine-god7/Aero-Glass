package defpackage;

import android.app.LocaleManager;
import android.graphics.RuntimeShader;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.inputmethod.EditorBoundsInfo;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract /* synthetic */ class e3 {
    public static /* bridge */ /* synthetic */ LocaleManager b(Object obj) {
        return (LocaleManager) obj;
    }

    public static /* synthetic */ RuntimeShader f() {
        return new RuntimeShader("\nuniform shader backdrop;\nuniform shader sharp;\nuniform shader soft;\nuniform float2 origin;\nuniform float textureScale;\nuniform float bevel;\nuniform float2 lightDir;\nuniform float4 tint;\nuniform float opacity;\n// The clean plate behind the photo's subject (ADR-0068), as the surfaces' shader has it.\nuniform shader plate;\nuniform float4 plateRect;\nuniform float2 plateSize;\nuniform float plateAmount;\n\nconst float STEP = 1.5;\nconst float BEND = 1.1;\nconst float TONE = 0.68;\nconst float OVER_DARK = 0.62;\nconst float OVER_LIGHT = 0.38;\nconst float LIT = 0.85;\nconst float FAR = 0.3;\nconst float HAIRLINE = 0.45;\n\nhalf3 sampleBackdrop(float2 p) {\n    float2 w = origin + p;\n    half4 texel = backdrop.eval(w * textureScale);\n    if (plateAmount > 0.0 && w.x >= plateRect.x && w.y >= plateRect.y && w.x < plateRect.z && w.y < plateRect.w) {\n        half4 cover = plate.eval((w - plateRect.xy) / (plateRect.zw - plateRect.xy) * plateSize);\n        half amount = half(plateAmount);\n        texel.rgb = texel.rgb * (1.0 - cover.a * amount) + cover.rgb * amount;\n    }\n    return texel.rgb;\n}\n\nfloat height(float2 p) {\n    half4 h = soft.eval(p);\n    return float(h.a);\n}\n\nhalf4 main(float2 p) {\n    half4 coverage = sharp.eval(p);\n    float cover = float(coverage.a);\n    if (cover <= 0.001) return half4(0.0);\n    float h = height(p);\n    float2 g = float2(height(p + float2(STEP, 0.0)) - height(p - float2(STEP, 0.0)),\n                      height(p + float2(0.0, STEP)) - height(p - float2(0.0, STEP)));\n    float gl = length(g);\n    // The outward normal, and how near the rim: 1 at the edge, 0 a bevel inside.\n    float2 n = gl > 0.0001 ? -g / gl : float2(0.0);\n    float t = 1.0 - clamp((h - 0.5) * 2.0, 0.0, 1.0);\n    float t2 = t * t;\n    // The bevel bends what's behind inward, strongest at the rim, as a thick glass edge does.\n    float2 offset = -n * t2 * t * bevel * BEND;\n    half3 seen = sampleBackdrop(p + offset);\n    half luma = dot(seen, half3(0.2126, 0.7152, 0.0722));\n    // The colour becomes a range of light tones mapped to the brightness under it, lightest over\n    // dark and a little deeper over light, so the time keeps its contrast; without a colour, the\n    // wallpaper's own, frosted.\n    half3 hue = tint.a > 0.5 ? half3(tint.rgb) : seen;\n    half3 tone = mix(hue, half3(1.0), half(mix(OVER_DARK, OVER_LIGHT, float(luma))));\n    half3 body = mix(seen, tone, half(TONE));\n    // Light from the top left across the bevels that face it, a softer glint on the far side, and\n    // a bright hairline all round the rim.\n    float lit = max(dot(n, -lightDir), 0.0);\n    float far = max(dot(n, lightDir), 0.0);\n    float light = t2 * (LIT * lit + FAR * far) + HAIRLINE * smoothstep(0.75, 1.0, t);\n    half3 color = clamp(body + half(light), 0.0, 1.0);\n    float alpha = cover * clamp(opacity + (1.0 - opacity) * clamp(light * 1.5, 0.0, 1.0), 0.0, 1.0);\n    return half4(color * half(alpha), half(alpha));\n}\n");
    }

    public static /* synthetic */ BoringLayout j(CharSequence charSequence, TextPaint textPaint, int i, Layout.Alignment alignment, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i2) {
        return new BoringLayout(charSequence, textPaint, i, alignment, 1.0f, 0.0f, metrics, z, truncateAt, i2, true);
    }

    public static /* synthetic */ EditorBoundsInfo.Builder k() {
        return new EditorBoundsInfo.Builder();
    }

    public static /* bridge */ /* synthetic */ Class l() {
        return LocaleManager.class;
    }

    public static /* synthetic */ RuntimeShader y() {
        return new RuntimeShader("\n        uniform shader content;\n        uniform float2 size;\n        uniform float threshold;\n        uniform float3 glow;\n\n        float hash(float2 p) {\n            return fract(sin(dot(p, float2(127.1, 311.7))) * 43758.547);\n        }\n\n        float noise(float2 p) {\n            float2 i = floor(p);\n            float2 f = fract(p);\n            float2 u = f * f * (3.0 - 2.0 * f);\n            return mix(\n                mix(hash(i), hash(i + float2(1.0, 0.0)), u.x),\n                mix(hash(i + float2(0.0, 1.0)), hash(i + float2(1.0, 1.0)), u.x),\n                u.y\n            );\n        }\n\n        float fbm(float2 p) {\n            float value = 0.0;\n            float amplitude = 0.5;\n            for (int octave = 0; octave < 5; octave++) {\n                value += amplitude * noise(p);\n                p *= 2.03;\n                amplitude *= 0.5;\n            }\n            return value;\n        }\n\n        half4 main(float2 xy) {\n            float2 centred = (xy - size * 0.5) / size.y;\n            float field = fbm(xy / size.y * 4.0) * 0.7 +\n                length(centred) * 0.75;\n            half4 color = content.eval(xy);\n            // Gone below the threshold, softly at its very edge.\n            float kept = smoothstep(threshold, threshold + 0.012, field);\n            // The glowing band just ahead of it: hot at the edge, cooling away from it; only on what's\n            // left of the setup (colours here are premultiplied), not on the home where it has opened.\n            float band = 1.0 - smoothstep(threshold, threshold + 0.09, field);\n            half3 hot = half3(glow) * color.a;\n            color.rgb = mix(color.rgb, hot, band * 0.85) + hot * band * band * 0.5;\n            return color * kept;\n        }\n    ");
    }
}
