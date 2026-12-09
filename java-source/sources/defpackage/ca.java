package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.TextUtils;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ca {
    public final ga a;
    public final int b;
    public final long c;
    public final ov4 d;
    public final CharSequence e;
    public final float f;
    public final List g;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ca(defpackage.ga r22, int r23, int r24, long r25) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca.<init>(ga, int, int, long):void");
    }

    public final ov4 a(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        mr3 mr3Var;
        float c = c();
        ga gaVar = this.a;
        wc wcVar = gaVar.g;
        int i8 = gaVar.l;
        tk2 tk2Var = gaVar.i;
        iw4 iw4Var = gaVar.b;
        da daVar = ea.a;
        yr3 yr3Var = iw4Var.c;
        return new ov4(charSequence, c, wcVar, i, truncateAt, i8, (yr3Var == null || (mr3Var = yr3Var.a) == null) ? false : mr3Var.a, i3, i5, i6, i7, i4, i2, tk2Var);
    }

    public final long b(vy3 vy3Var, int i, g24 g24Var) {
        int[] b;
        RectF c = i16.c(vy3Var);
        byte b2 = 1;
        int i2 = (!ni6.a(i, 0) && ni6.a(i, 1)) ? 1 : 0;
        pw2 pw2Var = new pw2(g24Var, b2);
        int i3 = Build.VERSION.SDK_INT;
        ov4 ov4Var = this.d;
        if (i3 >= 34) {
            ov4Var.getClass();
            b = v1.a(ov4Var, c, i2, pw2Var);
        } else {
            b = vi6.b(ov4Var, ov4Var.f, ov4Var.c(), c, i2, pw2Var);
        }
        return b == null ? aw4.b : im4.a(b[0], b[1]);
    }

    public final float c() {
        return od0.h(this.c);
    }

    public final void d(b40 b40Var) {
        Canvas b = p5.b(b40Var);
        ov4 ov4Var = this.d;
        if (ov4Var.d) {
            b.save();
            b.clipRect(0.0f, 0.0f, c(), this.f);
        }
        int i = ov4Var.h;
        if (b.getClipBounds(ov4Var.o)) {
            if (i != 0) {
                b.translate(0.0f, i);
            }
            ThreadLocal threadLocal = sv4.a;
            Object obj = threadLocal.get();
            if (obj == null) {
                obj = new xs4();
                threadLocal.set(obj);
            }
            xs4 xs4Var = (xs4) obj;
            xs4Var.a = b;
            try {
                ov4Var.f.draw(xs4Var);
                if (i != 0) {
                    b.translate(0.0f, (-1.0f) * i);
                }
            } finally {
                xs4Var.a = null;
            }
        }
        if (ov4Var.d) {
            b.restore();
        }
    }

    public final void e(b40 b40Var, long j, mf4 mf4Var, yt4 yt4Var, ux5 ux5Var) {
        wc wcVar = this.a.g;
        byte b = wcVar.c;
        wcVar.d(j);
        wcVar.f(mf4Var);
        wcVar.g(yt4Var);
        wcVar.e(ux5Var);
        wcVar.b(3);
        d(b40Var);
        wcVar.b(b);
    }

    public final void f(b40 b40Var, w00 w00Var, float f, mf4 mf4Var, yt4 yt4Var, ux5 ux5Var) {
        wc wcVar = this.a.g;
        byte b = wcVar.c;
        wcVar.c(w00Var, (Float.floatToRawIntBits(c()) << 32) | (Float.floatToRawIntBits(this.f) & 4294967295L), f);
        wcVar.f(mf4Var);
        wcVar.g(yt4Var);
        wcVar.e(ux5Var);
        wcVar.b(3);
        new w8(this).k(b40Var);
        wcVar.b(b);
    }
}
