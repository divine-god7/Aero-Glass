package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Paint;
import android.graphics.RuntimeShader;
import android.graphics.Shader;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xm4 {
    public static final gr4 e = new gr4(new sr3((byte) 11));
    public static final String f = "\nuniform shader worldA;\nuniform shader worldB;\nuniform float2 size;\nuniform float px;\nuniform float reveal;\nuniform float boost;\nuniform float wave;\nuniform float direction;\nuniform float dim;\nuniform float3 drop;\nuniform float ripple;\nuniform float2 ambient;\nuniform float4 panes[16];\nuniform float4 looks[16];\n\n// The light comes from the top, a little to the left.\nconst float2 LIGHT = float2(-0.287, -0.958);\n\nfloat sq(float x) { return x * x; }\n\n// Where the wave's front is at height y: across the screen as it runs, its edge wobbling.\nfloat front(float y) {\n    float x = direction > 0.0 ? mix(size.x * 1.2, -size.x * 0.2, wave) : mix(-size.x * 0.2, size.x * 1.2, wave);\n    return x + sin(y / size.y * 7.0 + wave * 2.3) * 22.0 * px * sin(wave * 3.14159);\n}\n\nfloat side(float2 q) { return (q.x - front(q.y)) * direction; }\n\n// The wallpaper living while the setup speaks over it: drawn a little closer, drifting slowly.\nfloat2 drift(float2 q) {\n    if (ambient.y <= 0.0) { return q; }\n    float t = ambient.x;\n    float zoom = 1.0 + ambient.y * (0.05 + 0.02 * sin(t * 0.21));\n    float2 pan = float2(sin(t * 0.13), cos(t * 0.11)) * 14.0 * px * ambient.y;\n    return (q - size * 0.5) / zoom + size * 0.5 + pan;\n}\n\nfloat3 world(float2 q) {\n    float2 c = clamp(drift(q), float2(0.5), size - 0.5);\n    if (wave > 0.0 && side(q) > 0.0) { return float3(worldB.eval(c).rgb); }\n    return float3(worldA.eval(c).rgb);\n}\n\n// The world as it reaches the eye: through the wave's thick edge while it passes, and dimmed under\n// Control Center.\nfloat3 bg(float2 p) {\n    float3 c;\n    if (wave <= 0.0) {\n        c = world(p);\n    } else {\n        float s = side(p);\n        float w = 46.0 * px;\n        float band = exp(-sq(s / w));\n        float2 off = float2(-direction, 0.0) * band * 70.0 * px * sign(s);\n        c = float3(world(p + off * 0.9).r, world(p + off).g, world(p + off * 1.15).b) * (1.0 + 0.25 * band);\n        c += exp(-sq((abs(s) - w * 0.9) / (5.0 * px))) * 0.55;\n    }\n    return c * (1.0 - 0.55 * dim);\n}\n\nfloat sdBox(float2 p, float2 b, float r) {\n    float2 q = abs(p) - b + r;\n    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;\n}\n\n// The box's distance gradient, pointing out.\nfloat2 boxNormal(float2 p, float2 b, float r) {\n    float2 q = abs(p) - b + r;\n    float2 g = max(q.x, q.y) > 0.0 ? normalize(max(q, 0.0) + 0.0001) : (q.x > q.y ? float2(1.0, 0.0) : float2(0.0, 1.0));\n    return float2(p.x < 0.0 ? -g.x : g.x, p.y < 0.0 ? -g.y : g.y);\n}\n\nhalf4 main(float2 p) {\n    // The drop, a metaball; its normal points to its middle, where it's thickest.\n    float dropH = 0.0;\n    float2 dropN = float2(0.0);\n    if (drop.z > 0.0) {\n        float2 q = p - drop.xy;\n        float v = drop.z * drop.z / (dot(q, q) + 1.0);\n        dropH = smoothstep(0.55, 2.4, v);\n        if (v > 0.55 && v < 2.4 && dot(q, q) > 0.0) { dropN = -normalize(q); }\n    }\n\n    // The home's glass: the row's icons and Control Center as rounded boxes, bevelled inside; the\n    // Island a black capsule. A pane condensing brings its edge, bend and frost in together.\n    float paneH = 0.0;\n    float rm = 0.0;\n    float edge = 0.0;\n    float black = 0.0;\n    float2 paneN = float2(0.0);\n    for (int i = 0; i < 16; i++) {\n        float4 r = panes[i];\n        float4 look = looks[i];\n        if (r.z > 0.0 && abs(p.x - r.x) < r.z + 2.0 * px && abs(p.y - r.y) < r.w + 2.0 * px) {\n            float2 local = p - r.xy;\n            float d = sdBox(local, r.zw, look.x);\n            float m = clamp(0.5 - d / px, 0.0, 1.0);\n            if (look.y > 0.5) {\n                black = max(black, m);\n            } else {\n                float amount = look.z;\n                m *= smoothstep(0.0, 0.35, amount);\n                float bevel = 0.42 * min(r.z, r.w);\n                float h = m * (0.22 + 0.78 * smoothstep(0.0, bevel, -d)) * amount;\n                if (h > paneH) {\n                    paneH = h;\n                    paneN = (d < 0.5 * px && -d < bevel) ? -boxNormal(local, r.zw, look.x) : float2(0.0);\n                }\n                rm = max(rm, m);\n                edge = max(edge, m * (1.0 - smoothstep(0.0, 1.6 * px, -d)));\n            }\n        }\n    }\n\n    float h = max(dropH, paneH);\n    float2 n = dropH >= paneH ? dropN : paneN;\n\n    // Outside the glass: the world, with rings of light where the drop landed.\n    float3 outside = bg(p) * reveal;\n    if (ripple > 0.0) {\n        float d = length(p - drop.xy);\n        float radius = ripple * 420.0 * px;\n        float fade = exp(-ripple * 1.6);\n        float2 away = d > 0.0 ? (p - drop.xy) / d : float2(0.0);\n        for (int i = 0; i < 3; i++) {\n            float x = (d - (radius - float(i) * 70.0 * px)) / (14.0 * px);\n            if (abs(x) < 4.0) {\n                float ring = exp(-x * x) * fade * (1.0 - float(i) * 0.3);\n                outside += bg(p + away * ring * 30.0 * px) * ring * 0.55;\n            }\n        }\n    }\n\n    // Two pools of light wandering slowly over it, the rest a little dimmer, so the words read.\n    if (ambient.y > 0.0) {\n        float t = ambient.x;\n        float r = max(size.x, size.y) * 0.32;\n        float2 a = size * float2(0.3 + 0.22 * sin(t * 0.17), 0.32 + 0.16 * cos(t * 0.13));\n        float2 b = size * float2(0.7 + 0.2 * cos(t * 0.15 + 1.7), 0.68 + 0.14 * sin(t * 0.19 + 0.6));\n        float glow = exp(-dot(p - a, p - a) / (r * r)) + 0.8 * exp(-dot(p - b, p - b) / (r * r));\n        outside *= 1.0 - ambient.y * (0.22 - 0.3 * glow);\n        outside += ambient.y * glow * 0.04;\n    }\n\n    float mask = smoothstep(0.0, 0.05, h);\n    float3 c = outside;\n    if (h > 0.0) {\n        // Inside: the world bent toward the rim and split into its colours there, as thick glass.\n        float2 off = -n * pow(1.0 - h, 1.6) * mix(46.0, 24.0, rm) * px;\n        float3 col = float3(bg(p + off * 0.92).r, bg(p + off).g, bg(p + off * 1.1).b);\n        col = col * (boost + 0.18 * h) + 0.035 + rm * (0.07 + 0.08 * dim);\n        // Light on the rim, brightest where it faces the light, and a soft sheen on the face.\n        float facing = sq(max(dot(n, -LIGHT), 0.0));\n        float rim = smoothstep(0.0, 0.06, h) * (1.0 - smoothstep(0.06, 0.38, h)) * (1.0 - rm);\n        col += rim * (0.22 + 0.95 * facing);\n        col += edge * (0.18 + 0.5 * facing);\n        col += smoothstep(0.35, 1.0, h) * pow(max(dot(-n, LIGHT), 0.0), 3.0) * 0.16;\n        c = mix(outside, col, mask);\n    }\n    c = mix(c, float3(0.0), black);\n    return half4(half3(clamp(c, 0.0, 1.0)), 1.0);\n}\n";
    public final RuntimeShader a;
    public final Paint b;
    public Bitmap c;
    public Bitmap d;

    public xm4() {
        en1.b();
        RuntimeShader a = en1.a(f);
        this.a = a;
        Paint paint = new Paint();
        paint.setShader(a);
        this.b = paint;
        a(null, null);
    }

    public final void a(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap == null) {
            bitmap = (Bitmap) e.getValue();
        }
        if (bitmap2 == null) {
            bitmap2 = bitmap;
        }
        if (bitmap == this.c && bitmap2 == this.d) {
            return;
        }
        this.c = bitmap;
        this.d = bitmap2;
        RuntimeShader runtimeShader = this.a;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        runtimeShader.setInputShader("worldA", new BitmapShader(bitmap, tileMode, tileMode));
        this.a.setInputShader("worldB", new BitmapShader(bitmap2, tileMode, tileMode));
    }
}
