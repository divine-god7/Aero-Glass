package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ss2 {
    public static final lm4 a = or4.c0(0.78f, 1100.0f, null, 4);
    public static final lm4 b = or4.c0(0.74f, 330.0f, null, 4);
    public static final lm4 c = or4.c0(1.0f, 1500.0f, null, 4);
    public static final float d = 0.75f;
    public static final float e = 2.0f;

    /* JADX WARN: Finally extract failed */
    public static final void a(h01 h01Var, ts2 ts2Var, long j, long j2, boolean z, rg1 rg1Var, bg1 bg1Var) {
        long j3;
        int i;
        int i2;
        float f;
        Float f2;
        long j4;
        long b2;
        Float valueOf = Float.valueOf(0.0f);
        float floatValue = ((Number) ts2Var.b.d()).floatValue();
        float floatValue2 = ((Number) ts2Var.c.d()).floatValue();
        float f3 = (0.54999995f * floatValue) + 1.0f;
        float z2 = (floatValue2 + 1.0f) * ru3.z(floatValue, 0.51f, 1.0f, Float.intBitsToFloat((int) (j2 >> 32)));
        float C = ru3.C(floatValue2, 0.4f, 1.0f, ru3.z(floatValue, 0.6f, 1.0f, Float.intBitsToFloat((int) (j2 & 4294967295L))));
        if (z2 < 1.0f) {
            z2 = 1.0f;
        }
        if (C < 1.0f) {
            C = 1.0f;
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(z2) << 32) | (Float.floatToRawIntBits(C) & 4294967295L);
        int i3 = (int) (floatToRawIntBits >> 32);
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - (Float.intBitsToFloat(i3) / 2.0f);
        int i4 = (int) (floatToRawIntBits & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - (Float.intBitsToFloat(i4) / 2.0f);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        float intBitsToFloat3 = Float.intBitsToFloat(i4) / 2.0f;
        long floatToRawIntBits3 = (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L);
        float x = b33.x(floatValue, 0.0f, 1.0f);
        ha a2 = ka.a();
        int i5 = (int) (floatToRawIntBits2 >> 32);
        int i6 = (int) (floatToRawIntBits2 & 4294967295L);
        ha.c(a2, b33.l(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5), Float.intBitsToFloat(i4) + Float.intBitsToFloat(i6), floatToRawIntBits3));
        sk L = h01Var.L();
        long t = L.t();
        L.i().o();
        try {
            ((sk) ((m04) L.o).p).i().e(a2, 0);
            h01 h01Var2 = h01Var;
            try {
                b(h01Var2, floatToRawIntBits2, floatToRawIntBits, floatToRawIntBits3, x, f3);
                long j5 = floatToRawIntBits;
                long j6 = floatToRawIntBits2;
                L.i().l();
                L.D(t);
                sk L2 = h01Var2.L();
                long t2 = L2.t();
                L2.i().o();
                try {
                    ((sk) ((m04) L2.o).p).i().e(a2, 1);
                    int i7 = (x > 0.0f ? 1 : (x == 0.0f ? 0 : -1));
                    try {
                        if (i7 > 0) {
                            sk L3 = h01Var2.L();
                            long t3 = L3.t();
                            L3.i().o();
                            try {
                                f = 2.0f;
                                ((m04) L3.o).q(1.06f, 1.18f, j);
                                bg1Var.k(h01Var2);
                                L3.i().l();
                                L3.D(t3);
                                long j7 = b80.d;
                                i = i7;
                                i2 = i5;
                                j4 = t2;
                                h01.Q(h01Var2, b80.b(0.08f * x, j7), j6, j5, 0.0f, null, 0, 120);
                                j6 = j6;
                                j5 = j5;
                                f2 = valueOf;
                                bs2 v = o63.v(new dm3[]{new dm3(f2, new b80(b80.b(x * 0.55f, j7))), new dm3(Float.valueOf(0.42f), new b80(b80.b(0.0f, j7)))}, Float.intBitsToFloat(i6), Float.intBitsToFloat(i6) + Float.intBitsToFloat(i4), 8);
                                h01Var2 = h01Var;
                                h01.G(h01Var2, v, j6, j5, 0.0f, null, 0, 120);
                            } catch (Throwable th) {
                                L3.i().l();
                                L3.D(t3);
                                throw th;
                            }
                        } else {
                            i = i7;
                            i2 = i5;
                            f = 2.0f;
                            f2 = valueOf;
                            j4 = t2;
                        }
                        if (x < 1.0f) {
                            rg1Var.n(h01Var2, new qc3(j6), new rh4(j5), Float.valueOf(1.0f - x));
                        }
                        ru3.w(L2, j4);
                        if (i > 0) {
                            if (z) {
                                b2 = b80.b(0.38f * x, b80.d);
                            } else {
                                b2 = b80.b(0.22f * x, b80.b);
                            }
                            float f4 = d;
                            long j8 = j5;
                            long j9 = j6;
                            long j10 = b2;
                            h01.J(h01Var2, j10, j9, j8, floatToRawIntBits3, new to4(h01Var2.D(f4), 0.0f, 0, 0, 30), 224);
                            dm3 dm3Var = new dm3(f2, new b80(j10));
                            Float valueOf2 = Float.valueOf(0.12f);
                            long j11 = b80.k;
                            h01.y(h01Var2, o63.n(new dm3[]{dm3Var, new dm3(valueOf2, new b80(j11)), new dm3(Float.valueOf(0.88f), new b80(j11)), new dm3(Float.valueOf(1.0f), new b80(j10))}, Float.intBitsToFloat(i2), Float.intBitsToFloat(i3) + Float.intBitsToFloat(i2)), j9, j8, floatToRawIntBits3, new to4(h01Var2.D(f4) * f, 0.0f, 0, 0, 30), 208);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j3 = i7;
                        ru3.w(L2, j3);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j3 = t2;
                }
            } catch (Throwable th4) {
                th = th4;
                L = L;
                ru3.w(L, t);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public static final void b(h01 h01Var, long j, long j2, long j3, float f, float f2) {
        h01 h01Var2 = h01Var;
        float D = h01Var2.D((5.0f * f) + 1.5f) * f2;
        for (int i = 0; i < 6; i++) {
            float f3 = (i + 1.0f) / 6.0f;
            long b2 = b80.b(ru3.B(f, 0.06f, 0.16f, 6.0f), b80.b);
            float D2 = ((0.6f + f) * h01Var2.D(e)) + ((-D) * f3);
            long f4 = qc3.f(j, (Float.floatToRawIntBits(r4) << 32) | (Float.floatToRawIntBits(D2) & 4294967295L));
            float f5 = f3 * D;
            float f6 = 2.0f * f5;
            float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) + f6;
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) + f6;
            h01Var2 = h01Var;
            h01.J(h01Var2, b2, f4, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), (Float.floatToRawIntBits(r8) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 >> 32)) + f5) << 32), null, 240);
        }
    }

    public static final ts2 c(ih1 ih1Var) {
        boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
        boolean g = ih1Var.g(booleanValue);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (g || P == obj) {
            P = new ts2(booleanValue);
            ih1Var.m0(P);
        }
        ts2 ts2Var = (ts2) P;
        Boolean valueOf = Boolean.valueOf(ts2Var.a());
        boolean f = ih1Var.f(ts2Var) | ih1Var.g(booleanValue);
        Object P2 = ih1Var.P();
        ne0 ne0Var = null;
        if (f || P2 == obj) {
            P2 = new rs2(ts2Var, booleanValue, ne0Var, (byte) 0);
            ih1Var.m0(P2);
        }
        kp0.o(ts2Var, valueOf, (pg1) P2, ih1Var);
        Integer valueOf2 = Integer.valueOf(ts2Var.i.h());
        Boolean valueOf3 = Boolean.valueOf(ts2Var.a());
        boolean f2 = ih1Var.f(ts2Var);
        Object P3 = ih1Var.P();
        if (f2 || P3 == obj) {
            P3 = new m70(ts2Var, null, (byte) 4);
            ih1Var.m0(P3);
        }
        kp0.p(ts2Var, valueOf2, valueOf3, (pg1) P3, ih1Var);
        return ts2Var;
    }
}
