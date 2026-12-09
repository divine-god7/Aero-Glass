package defpackage;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gr3 {
    public final Paint a = new Paint(3);
    public final Paint b = new Paint(3);
    public final Paint c = new Paint(1);
    public final Paint d;
    public final Paint e;
    public final Matrix f;
    public final Matrix g;
    public final Matrix h;
    public final Paint i;
    public final Matrix j;
    public final RadialGradient k;
    public final LinearGradient l;

    public gr3() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.d = paint;
        this.e = new Paint(1);
        this.f = new Matrix();
        this.g = new Matrix();
        this.h = new Matrix();
        this.i = new Paint(1);
        this.j = new Matrix();
        long j = b80.d;
        int[] iArr = {x92.h0(b80.b(0.1f, j)), 0};
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.k = new RadialGradient(0.0f, 0.0f, 1.0f, iArr, (float[]) null, tileMode);
        this.l = new LinearGradient(0.0f, -1.0f, 0.0f, 1.0f, new int[]{0, x92.h0(b80.b(0.55f, j)), 0}, (float[]) null, tileMode);
    }
}
