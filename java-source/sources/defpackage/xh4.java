package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xh4 {
    public static final List j = w70.R(Float.valueOf(0.5f), Float.valueOf(1.9f), Float.valueOf(3.3f), Float.valueOf(4.9f));
    public static final ha k;
    public static final ha l;
    public static final List m;
    public static final List n;
    public static final List o;
    public static final List p;
    public static final long q;
    public static final long r;
    public static final long s;
    public static final long t;
    public final w95 a;
    public final float b;
    public final tl5 c;
    public final List d;
    public final ArrayList e;
    public long f;
    public float g;
    public float h;
    public boolean i;

    static {
        ha a = ka.a();
        a.h(0.0f, 0.5f);
        a.e(-0.62f, 0.22f, -0.62f, -0.36f, -0.2f, -0.5f);
        a.g(0.0f, -0.38f);
        a.g(0.2f, -0.5f);
        a.e(0.62f, -0.36f, 0.62f, 0.22f, 0.0f, 0.5f);
        a.d();
        k = a;
        ha a2 = ka.a();
        a2.h(0.0f, -0.5f);
        a2.e(0.62f, -0.2f, 0.62f, 0.2f, 0.0f, 0.5f);
        a2.e(-0.62f, 0.2f, -0.62f, -0.2f, 0.0f, -0.5f);
        a2.d();
        l = a2;
        m = w70.R(new b80(x92.c(4294951379L)), new b80(x92.c(4294942138L)), new b80(x92.c(4294963444L)), new b80(x92.c(4293950624L)), new b80(x92.c(4294960108L)));
        n = w70.R(new b80(x92.c(4284385843L)), new b80(x92.c(4286554691L)), new b80(x92.c(4282673450L)));
        o = w70.R(new b80(x92.c(3875536895L)), new b80(x92.c(3657425604L)), new b80(x92.c(3439326176L)));
        p = w70.R(new b80(x92.c(2365568106L)), new b80(x92.c(2164232113L)), new b80(x92.b(2055189247)), new b80(x92.b(1979703434)));
        q = x92.c(4294955642L);
        r = x92.c(4294960808L);
        s = x92.c(4292738938L);
        t = x92.c(4294947930L);
    }

    public xh4(w95 w95Var, float f, tl5 tl5Var, List list) {
        w95Var.getClass();
        list.getClass();
        this.a = w95Var;
        this.b = f;
        this.c = tl5Var;
        this.d = list;
        this.e = new ArrayList();
        this.f = 0L;
    }

    public static void c(h01 h01Var, z8 z8Var, long j2, float f, float f2, float f3) {
        Bitmap bitmap = z8Var.a;
        float width = ((bitmap.getWidth() * f) / bitmap.getHeight()) * f2;
        long W = (b33.W(Float.intBitsToFloat((int) (j2 & 4294967295L)) - (f / 2.0f)) & 4294967295L) | (b33.W(Float.intBitsToFloat((int) (j2 >> 32)) - (width / 2.0f)) << 32);
        int W2 = b33.W(width);
        if (W2 < 1) {
            W2 = 1;
        }
        h01.s(h01Var, z8Var, 0L, 0L, W, (W2 << 32) | (4294967295L & b33.W(f)), b33.x(f3, 0.0f, 1.0f), null, 0, 966);
    }

    public final float a(float f, float f2) {
        return ((f2 - f) * this.c.b()) + f;
    }

    public final void b(h01 h01Var, Boolean bool) {
        sk L;
        long t2;
        xh4 xh4Var = this;
        Boolean bool2 = bool;
        ArrayList arrayList = xh4Var.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ym3 ym3Var = (ym3) obj;
            if (bool2 == null || Boolean.valueOf(ym3Var.l).equals(bool2)) {
                float f = ym3Var.n;
                int i2 = ym3Var.m;
                float f2 = ym3Var.e;
                long j2 = ym3Var.g;
                xm3 xm3Var = ym3Var.k;
                float f3 = ym3Var.h;
                float f4 = f / ym3Var.f;
                float x = b33.x(Math.min(f4 / 0.2f, (1.0f - f4) / 0.2f), 0.0f, 1.0f);
                if (x > 0.0f) {
                    int ordinal = xm3Var.ordinal();
                    List list = xh4Var.d;
                    switch (ordinal) {
                        case u42.s /* 0 */:
                            boolean z = ym3Var.l;
                            long j3 = ym3Var.g;
                            if (!z) {
                                h01.a0(h01Var, j3, ym3Var.e, (Float.floatToRawIntBits(ym3Var.a) << 32) | (Float.floatToRawIntBits(ym3Var.b) & 4294967295L), b80.c(j2) * x, null, 112);
                                break;
                            } else {
                                float f5 = f2 * 1.6f;
                                h01.s0(h01Var, new rx3(w70.R(new b80(j3), new b80(b80.b(0.0f, j2))), null, (Float.floatToRawIntBits(ym3Var.a) << 32) | (Float.floatToRawIntBits(ym3Var.b) & 4294967295L), f5), f5, (Float.floatToRawIntBits(ym3Var.a) << 32) | (Float.floatToRawIntBits(ym3Var.b) & 4294967295L), x, 112);
                                break;
                            }
                        case 1:
                            float sin = ((((((float) Math.sin((ym3Var.n * 3.2f) + f3)) + 1.0f) / 2.0f) * 0.65f) + 0.35f) * x;
                            long floatToRawIntBits = (Float.floatToRawIntBits(ym3Var.a) << 32) | (Float.floatToRawIntBits(ym3Var.b) & 4294967295L);
                            float f6 = f2 * 4.0f;
                            h01.s0(h01Var, new rx3(w70.R(new b80(b80.b(sin * 0.6f, j2)), new b80(b80.k)), null, floatToRawIntBits, f6), f6, floatToRawIntBits, 0.0f, 120);
                            h01.a0(h01Var, ym3Var.g, ym3Var.e, floatToRawIntBits, sin, null, 112);
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            float abs = (Math.abs((float) Math.cos((ym3Var.n * 3.1f) + f3)) * 0.75f) + 0.25f;
                            boolean z2 = xm3Var == xm3.q;
                            float f7 = abs * (z2 ? 0.78f : 0.45f) * f2;
                            float c = b80.c(j2) * x;
                            ha haVar = z2 ? k : l;
                            L = h01Var.L();
                            t2 = L.t();
                            L.i().o();
                            try {
                                m04 m04Var = (m04) L.o;
                                m04Var.p(ym3Var.i, (Float.floatToRawIntBits(ym3Var.b) & 4294967295L) | (Float.floatToRawIntBits(ym3Var.a) << 32));
                                m04Var.s(ym3Var.a, ym3Var.b);
                                m04Var.q(f7, f2, 0L);
                                h01.E(h01Var, haVar, ym3Var.g, c, null, 56);
                                h01.i0(h01Var, b80.d, (Float.floatToRawIntBits(-0.2f) << 32) | (Float.floatToRawIntBits(-0.3f) & 4294967295L), (Float.floatToRawIntBits(0.4f) << 32) | (Float.floatToRawIntBits(0.35f) & 4294967295L), c * 0.3f, null, 112);
                                ru3.w(L, t2);
                                break;
                            } finally {
                            }
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            float f8 = ym3Var.n;
                            if (f8 < f3) {
                                break;
                            } else {
                                float x2 = b33.x((f8 - f3) / 0.9f, 0.0f, 1.0f);
                                float x3 = b33.x(Math.min(x2 / 0.2f, (1.0f - x2) / 0.2f), 0.0f, 1.0f);
                                long floatToRawIntBits2 = (Float.floatToRawIntBits(ym3Var.a) << 32) | (Float.floatToRawIntBits(ym3Var.b) & 4294967295L);
                                long e = qc3.e(floatToRawIntBits2, qc3.g(0.22f, (Float.floatToRawIntBits(ym3Var.c) << 32) | (Float.floatToRawIntBits(ym3Var.d) & 4294967295L)));
                                long j4 = b80.d;
                                b80 b80Var = new b80(b80.b(x3, j4));
                                long j5 = b80.k;
                                h01.P0(h01Var, o63.p(w70.R(b80Var, new b80(j5)), floatToRawIntBits2, e), floatToRawIntBits2, e, ym3Var.e, 0.0f, 480);
                                float f9 = f2 * 4.0f * 2.0f;
                                h01.s0(h01Var, o63.q(w70.R(new b80(b80.b(x3 * 0.6f, j4)), new b80(j5)), floatToRawIntBits2, f9), f9, floatToRawIntBits2, 0.0f, 120);
                                break;
                            }
                        case 5:
                            long floatToRawIntBits3 = (Float.floatToRawIntBits(ym3Var.b) & 4294967295L) | (Float.floatToRawIntBits(ym3Var.a) << 32);
                            h01.s0(h01Var, o63.t(new dm3[]{new dm3(Float.valueOf(0.0f), new b80(b80.b(b80.c(j2) * 0.45f, j2))), new dm3(Float.valueOf(0.82f), new b80(j2)), new dm3(Float.valueOf(1.0f), new b80(b80.b(0.0f, j2)))}, floatToRawIntBits3, f2, 8), ym3Var.e, floatToRawIntBits3, x, 112);
                            break;
                        case 6:
                            z8 z8Var = (z8) v70.x0(i2, list);
                            if (z8Var != null) {
                                float sin2 = (((((float) Math.sin((ym3Var.n * 9.0f) + f3)) + 1.0f) * 0.39999998f) / 2.0f) + 0.6f;
                                long floatToRawIntBits4 = (Float.floatToRawIntBits(ym3Var.a) << 32) | (Float.floatToRawIntBits(ym3Var.b) & 4294967295L);
                                List R = w70.R(new b80(b80.b(0.32f * x * sin2, j2)), new b80(b80.k));
                                float f10 = f2 * 1.3f;
                                h01.s0(h01Var, new rx3(R, null, floatToRawIntBits4, f10), f10, floatToRawIntBits4, 0.0f, 120);
                                L = h01Var.L();
                                t2 = L.t();
                                L.i().o();
                                try {
                                    ((m04) L.o).p(ym3Var.i, floatToRawIntBits4);
                                    c(h01Var, z8Var, floatToRawIntBits4, ym3Var.e, 1.0f, ru3.z(sin2, 0.14999998f, 0.85f, x));
                                    break;
                                } finally {
                                }
                            } else {
                                continue;
                            }
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            z8 z8Var2 = (z8) v70.x0(i2, list);
                            if (z8Var2 != null) {
                                float abs2 = (Math.abs((float) Math.cos((ym3Var.n * 3.1f) + f3)) * 0.75f) + 0.25f;
                                long floatToRawIntBits5 = (Float.floatToRawIntBits(ym3Var.b) & 4294967295L) | (Float.floatToRawIntBits(ym3Var.a) << 32);
                                L = h01Var.L();
                                t2 = L.t();
                                L.i().o();
                                try {
                                    ((m04) L.o).p(ym3Var.i, floatToRawIntBits5);
                                    c(h01Var, z8Var2, floatToRawIntBits5, ym3Var.e, abs2, x);
                                    break;
                                } finally {
                                }
                            } else {
                                continue;
                            }
                        default:
                            g24.c();
                            return;
                    }
                } else {
                    continue;
                }
            }
            xh4Var = this;
            bool2 = bool;
        }
    }

    public final void d(float f) {
        float intBitsToFloat = Float.intBitsToFloat((int) (this.f >> 32)) * a(0.7f, 1.05f);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.f & 4294967295L)) * a(0.04f, 0.22f);
        float f2 = this.b;
        this.e.add(new ym3(intBitsToFloat, intBitsToFloat2, (-720.0f) * f2, 302.4f * f2, f2 * 2.4f, f + 0.9f, b80.d, f, 0.0f, 0.0f, xm3.s, 0, 6912));
    }
}
