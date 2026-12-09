package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class nz5 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final defpackage.fu0 r18, final java.util.List r19, defpackage.g53 r20, long r21, defpackage.rg1 r23, defpackage.ih1 r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.a(fu0, java.util.List, g53, long, rg1, ih1, int, int):void");
    }

    public static final void b(int i) {
        if (i > 0) {
            return;
        }
        kp.n("Random range is empty: [", 0, ", ", Integer.valueOf(i), ").");
    }

    public static final void c(h01 h01Var, long j, float f, float f2, b15 b15Var) {
        if (f2 <= 0.0f || f <= 0.0f) {
            return;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        ((m04) h01Var.L().o).s(intBitsToFloat, intBitsToFloat2);
        try {
            sk L = h01Var.L();
            long t = L.t();
            L.i().o();
            try {
                ((m04) L.o).q(f, f, 0L);
                h01.s0(h01Var, b15Var.h, 1.0f, 0L, f2, 112);
                ((m04) h01Var.L().o).s(-intBitsToFloat, -intBitsToFloat2);
            } finally {
                L.i().l();
                L.D(t);
            }
        } catch (Throwable th) {
            ((m04) h01Var.L().o).s(-intBitsToFloat, -intBitsToFloat2);
            throw th;
        }
    }

    public static final float d(float f) {
        return f < 0.5f ? 4.0f * f * f * f : 1.0f - (((float) Math.pow((f * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
    }

    public static final float e(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 3.0d));
    }

    public static final int f(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final float g(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        float f2 = f - 1.0f;
        return (1.7f * f2 * f2) + (2.7f * f2 * f2 * f2) + 1.0f;
    }

    public static final float h(float f, float f2, float f3, float f4, float f5) {
        return (1.0f - d(i(f, f4, f5))) * d(i(f, f2, f3));
    }

    public static final float i(float f, float f2, float f3) {
        return f3 <= f2 ? f >= f3 ? 1.0f : 0.0f : b33.x((f - f2) / (f3 - f2), 0.0f, 1.0f);
    }

    public static final long j(float f, float f2) {
        return (Float.floatToRawIntBits(f2) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final int k(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    public static final z05 l(float f, long j) {
        return new z05(j, 0L, f, 0.0f, 0.0f, 140.0f + f + 60.0f, 946);
    }
}
