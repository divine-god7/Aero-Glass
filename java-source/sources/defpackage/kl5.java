package defpackage;

import android.graphics.Paint;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kl5 {
    public static final kl5 a = new kl5();

    public final long a(Paint paint) {
        int i = b80.m;
        long colorLong = paint.getColorLong();
        long j = 63 & colorLong;
        return j < 16 ? colorLong : (colorLong & (-64)) | (j + 1);
    }

    public final void b(Paint paint, int i) {
        paint.setBlendMode(e44.X(i));
    }

    public final void c(Paint paint, long j) {
        paint.setColor(or4.l0(j));
    }
}
