package defpackage;

import android.graphics.Paint;
import android.graphics.Rect;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class uz6 {
    public static bt1 a(String str, mj1 mj1Var, float f, float f2) {
        str.getClass();
        mj1Var.getClass();
        Paint b = jz6.b(mj1Var, f);
        float strokeWidth = b.getStrokeWidth();
        float f3 = 0.0f;
        if (str.length() != 0) {
            Rect rect = new Rect();
            b.getTextBounds(str, 0, str.length(), rect);
            float f4 = rect.bottom;
            Float valueOf = Float.valueOf(f4);
            if (f4 <= f * 0.08f) {
                valueOf = null;
            }
            if (valueOf != null) {
                f3 = valueOf.floatValue();
            }
        }
        float max = Math.max(1.0f, b.measureText(str) + strokeWidth);
        b.getTextBounds("0123456789", 0, 10, new Rect());
        return new bt1(max, Math.max(1.0f, ((r4.height() + strokeWidth) * f2) + f3), f3);
    }
}
