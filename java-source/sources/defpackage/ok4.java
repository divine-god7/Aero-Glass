package defpackage;

import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ok4 {
    public static final /* synthetic */ int a = 0;

    public static final long a(float f, float f2) {
        long floatToRawIntBits = (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
        int i = o15.c;
        return floatToRawIntBits;
    }

    public static final d20 b(fb5 fb5Var) {
        vj3 vj3Var;
        fb5Var.getClass();
        cb5 cb5Var = fb5Var instanceof cb5 ? (cb5) fb5Var : null;
        bb5 bb5Var = (cb5Var == null || (vj3Var = cb5Var.a) == null) ? null : vj3Var.b;
        za5 za5Var = bb5Var instanceof za5 ? (za5) bb5Var : null;
        if (za5Var != null) {
            return za5Var.a;
        }
        return null;
    }

    public static final int c(float f) {
        return Math.round((float) Math.ceil(f));
    }

    public static final int d(int i, int i2) {
        return (i >> i2) & 31;
    }

    public static final float e(long j, float f, tu0 tu0Var) {
        float c;
        long b = lw4.b(j);
        if (mw4.a(b, 4294967296L)) {
            if (tu0Var.n() <= 1.05d) {
                return tu0Var.v0(j);
            }
            c = lw4.c(j) / lw4.c(tu0Var.B0(f));
        } else {
            if (!mw4.a(b, 8589934592L)) {
                return Float.NaN;
            }
            c = lw4.c(j);
        }
        return c * f;
    }

    public static final void f(Spannable spannable, long j, int i, int i2) {
        if (j != 16) {
            spannable.setSpan(new ForegroundColorSpan(x92.h0(j)), i, i2, 33);
        }
    }

    public static final void g(Spannable spannable, long j, tu0 tu0Var, int i, int i2) {
        long b = lw4.b(j);
        if (mw4.a(b, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(b33.W(tu0Var.v0(j)), false), i, i2, 33);
        } else if (mw4.a(b, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(lw4.c(j)), i, i2, 33);
        }
    }
}
