package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class hm0 {
    public static final long A0;
    public static final long B0;
    public static final long C0;
    public static final long D0;
    public static final List E0;
    public static final long e0;
    public static final float f0;
    public static final float g0;
    public static final float h0;
    public static final float i0;
    public static final long j0;
    public static final long k0;
    public static final long l0;
    public static final long m0;
    public static final long n0;
    public static final long o0;
    public static final long p0;
    public static final long q0;
    public static final long r0;
    public static final long s0;
    public static final long t0;
    public static final long u0;
    public static final long v0;
    public static final long w0;
    public static final long x0;
    public static final long y0;
    public static final long z0;
    public static final t11 a = new t11(new f5((byte) 20), (byte) 0);
    public static final float b = 1.0f;
    public static final float c = 12.0f;
    public static final float d = 6.0f;
    public static final float e = 8.0f;
    public static final float f = 14.0f;
    public static final float g = 24.0f;
    public static final float h = 12.0f;
    public static final float i = 30.0f;
    public static final float j = 34.0f;
    public static final float k = 72.0f;
    public static final float l = 6.0f;
    public static final float m = 8.0f;
    public static final float n = 36.0f;
    public static final float o = 26.0f;
    public static final float p = 10.0f;
    public static final float q = 140.0f;
    public static final float r = 24.0f;
    public static final float s = 10.0f;
    public static final float t = 6.0f;
    public static final float u = 4.0f;
    public static final float v = 18.0f;
    public static final float w = 4.0f;
    public static final float x = 54.0f;
    public static final float y = 18.0f;
    public static final float z = 26.0f;
    public static final float A = 46.0f;
    public static final float B = 30.0f;
    public static final List C = w70.R((d52) uf2.W.getValue(), uf2.p(), (d52) uf2.e.getValue(), uf2.a());
    public static final float D = 52.0f;
    public static final float E = 20.0f;
    public static final float F = 20.0f;
    public static final float G = 13.0f;
    public static final float H = 6.0f;
    public static final float I = 4.0f;
    public static final float J = 14.0f;
    public static final float K = 18.0f;
    public static final float L = 12.0f;
    public static final float M = 40.0f;
    public static final float N = 36.0f;
    public static final float O = 10.0f;
    public static final float P = 12.0f;
    public static final float Q = 7.0f;
    public static final float R = 34.0f;
    public static final float S = 20.0f;
    public static final float T = 2.0f;
    public static final float U = 12.0f;
    public static final float V = 2.0f;
    public static final float W = 100.0f;
    public static final float X = 26.0f;
    public static final float Y = 2.0f;
    public static final float Z = 48.0f;
    public static final float a0 = 44.0f;
    public static final float[] b0 = {0.3f, 0.62f, 0.45f};
    public static final float[] c0 = {0.4f, 0.55f, 0.35f};
    public static final List d0 = w70.R(new b80(x92.c(4294929306L)), new b80(x92.c(4284139770L)), new b80(x92.c(4294955366L)));

    static {
        long j2 = b80.d;
        e0 = b80.b(0.4f, j2);
        f0 = 60.0f;
        g0 = 2.0f;
        h0 = 48.0f;
        i0 = 26.0f;
        j0 = b80.b(0.3f, j2);
        k0 = b80.b(0.5f, j2);
        l0 = b80.b(0.35f, j2);
        m0 = b80.b(0.85f, j2);
        n0 = b80.b(0.18f, j2);
        o0 = b80.b(0.4f, j2);
        p0 = x92.c(4294111991L);
        q0 = x92.c(4280032286L);
        long j3 = b80.b;
        r0 = b80.b(0.35f, j3);
        s0 = b80.b(0.5f, j2);
        t0 = x92.c(4280692802L);
        u0 = x92.c(4290038015L);
        v0 = x92.c(4294916912L);
        w0 = x92.c(4294111991L);
        x0 = j3;
        y0 = j2;
        z0 = x92.c(4280032286L);
        A0 = j3;
        B0 = j2;
        C0 = x92.c(4293519850L);
        D0 = x92.c(4281940285L);
        E0 = w70.R(new b80(x92.c(4281648985L)), new b80(x92.c(4278225151L)), new b80(x92.c(4294939904L)), new b80(x92.c(4294913365L)), new b80(x92.c(4284569077L)), new b80(x92.c(4278240208L)));
    }

    public static final void a(final a00 a00Var, final ww4 ww4Var, final long j2, final long j3, ih1 ih1Var, final int i2) {
        int i3;
        int i4;
        ww4Var.getClass();
        ih1Var.e0(351049369);
        if ((i2 & 48) == 0) {
            i3 = (ih1Var.d(ww4Var.ordinal()) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.e(j2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.e(j3) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1169) != 1168)) {
            final hn4 s2 = s(0.0f, 4800, ih1Var);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (P2 == obj) {
                P2 = ka.a();
                ih1Var.m0(P2);
            }
            final ha haVar = (ha) P2;
            boolean f2 = ((i3 & 112) == 32) | ih1Var.f(s2) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ih1Var.h(haVar);
            Object P3 = ih1Var.P();
            if (f2 || P3 == obj) {
                i4 = 0;
                Object obj2 = new bg1() { // from class: gm0
                    @Override // defpackage.bg1
                    public final Object k(Object obj3) {
                        m20 m20Var = (m20) obj3;
                        m20Var.getClass();
                        final to4 to4Var = new to4(hm0.V * m20Var.b(), 0.0f, 1, 0, 26);
                        final hn4 hn4Var = hn4.this;
                        final ww4 ww4Var2 = ww4Var;
                        final long j4 = j2;
                        final long j5 = j3;
                        final ha haVar2 = haVar;
                        return m20Var.a(new bg1() { // from class: zl0
                            /* JADX WARN: Finally extract failed */
                            @Override // defpackage.bg1
                            public final Object k(Object obj4) {
                                float cos;
                                float f3;
                                h01 h01Var;
                                long j6;
                                sk skVar;
                                long j7;
                                h01 h01Var2 = (h01) obj4;
                                h01Var2.getClass();
                                float floatValue = ((Number) hn4.this.getValue()).floatValue();
                                float f4 = hm0.U;
                                float f5 = hm0.T;
                                long j8 = hm0.D0;
                                long j9 = hm0.C0;
                                float f6 = hm0.S;
                                float f7 = hm0.R;
                                int ordinal = ww4Var2.ordinal();
                                if (ordinal == 0) {
                                    cos = 0.5f - (((float) Math.cos(6.2831855f * floatValue)) * 0.5f);
                                } else if (ordinal == 1) {
                                    cos = 0.0f;
                                } else {
                                    if (ordinal != 2) {
                                        g24.c();
                                        return null;
                                    }
                                    cos = 1.0f;
                                }
                                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var2.d() >> 32)) * 0.5f;
                                float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L));
                                float f8 = hm0.J;
                                float D2 = intBitsToFloat2 - (h01Var2.D(f8) * 2.0f);
                                float intBitsToFloat3 = (Float.intBitsToFloat((int) (h01Var2.d() >> 32)) - intBitsToFloat) / 2.0f;
                                float D3 = h01Var2.D(f8);
                                long floatToRawIntBits = (Float.floatToRawIntBits(r9) & 4294967295L) | (Float.floatToRawIntBits(h01Var2.D(hm0.K)) << 32);
                                float f9 = f4;
                                float f10 = cos;
                                h01.J(h01Var2, x92.G(hm0.w0, hm0.x0, cos), (Float.floatToRawIntBits(D3) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32), (Float.floatToRawIntBits(D2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), floatToRawIntBits, null, 240);
                                float D4 = h01Var2.D(hm0.L);
                                float D5 = h01Var2.D(hm0.N);
                                float D6 = h01Var2.D(hm0.M) + D3;
                                float f11 = D4 * 2.0f;
                                long floatToRawIntBits2 = (Float.floatToRawIntBits(D5 * 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat - f11) << 32);
                                float f12 = intBitsToFloat3 + D4;
                                float f13 = 2.0f;
                                long floatToRawIntBits3 = (Float.floatToRawIntBits(r10) & 4294967295L) | (Float.floatToRawIntBits(h01Var2.D(hm0.O)) << 32);
                                float f14 = D6;
                                float f15 = D5;
                                h01.J(h01Var2, x92.G(hm0.y0, hm0.z0, f10), (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(D6) & 4294967295L), floatToRawIntBits2, floatToRawIntBits3, null, 240);
                                long G2 = x92.G(hm0.A0, hm0.B0, f10);
                                long G3 = x92.G(j4, j5, f10);
                                float D7 = h01Var2.D(hm0.P);
                                h01 h01Var3 = h01Var2;
                                long j10 = G2;
                                h01.J(h01Var3, j10, (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(D3 + D4) & 4294967295L), (Float.floatToRawIntBits(D7) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat * 0.5f) << 32), (Float.floatToRawIntBits(r6) & 4294967295L) | (Float.floatToRawIntBits(D7 / 2.0f) << 32), null, 240);
                                float D8 = h01Var3.D(hm0.Q);
                                pk2 layoutDirection = h01Var3.getLayoutDirection();
                                pk2 pk2Var = pk2.p;
                                ha haVar3 = haVar2;
                                to4 to4Var2 = to4Var;
                                if (layoutDirection == pk2Var) {
                                    long o02 = h01Var3.o0();
                                    sk L2 = h01Var3.L();
                                    long t2 = L2.t();
                                    L2.i().o();
                                    try {
                                        ((m04) L2.o).q(-1.0f, 1.0f, o02);
                                        int i5 = 0;
                                        int i6 = 2;
                                        while (i5 < i6) {
                                            try {
                                                float b2 = ru3.b(f15, D8, f13, (i5 * f15) + f14);
                                                long j11 = j10;
                                                ha haVar4 = haVar3;
                                                int i7 = i5;
                                                h01 h01Var4 = h01Var3;
                                                float f16 = D8 / 2.0f;
                                                skVar = L2;
                                                float f17 = D8;
                                                h01Var3 = h01Var4;
                                                j7 = t2;
                                                try {
                                                    h01.J(h01Var3, b80.b(0.7f, j11), (Float.floatToRawIntBits(b2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3 + f11) << 32), (Float.floatToRawIntBits(D8) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32)) * 0.45f) << 32), (Float.floatToRawIntBits(f16) << 32) | (Float.floatToRawIntBits(f16) & 4294967295L), null, 240);
                                                    i6 = 2;
                                                    i5 = i7 + 1;
                                                    L2 = skVar;
                                                    D8 = f17;
                                                    haVar3 = haVar4;
                                                    j10 = j11;
                                                    t2 = j7;
                                                    f13 = 2.0f;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j6 = j7;
                                                    ru3.w(skVar, j6);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                j7 = t2;
                                                skVar = L2;
                                                j6 = j7;
                                                ru3.w(skVar, j6);
                                                throw th;
                                            }
                                        }
                                        ha haVar5 = haVar3;
                                        j7 = t2;
                                        skVar = L2;
                                        float D9 = h01Var3.D(f7);
                                        float D10 = h01Var3.D(f6);
                                        long floatToRawIntBits4 = (Float.floatToRawIntBits(D9) << 32) | (Float.floatToRawIntBits(D10) & 4294967295L);
                                        int i8 = (int) (floatToRawIntBits4 >> 32);
                                        float intBitsToFloat4 = ((f12 + Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32))) - D4) - Float.intBitsToFloat(i8);
                                        int i9 = (int) (floatToRawIntBits4 & 4294967295L);
                                        float b3 = ru3.b(f15, Float.intBitsToFloat(i9), 2.0f, f14);
                                        float u2 = hm0.u(floatValue);
                                        h01Var = h01Var3;
                                        h01.J(h01Var, x92.G(x92.G(j9, j8, f10), G3, u2), (Float.floatToRawIntBits(b3) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat4) << 32), floatToRawIntBits4, (Float.floatToRawIntBits(r5) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat(i9) / 2.0f) << 32), null, 240);
                                        float intBitsToFloat5 = Float.intBitsToFloat(i9) - (h01Var.D(f5) * 2.0f);
                                        long j12 = b80.d;
                                        float f18 = intBitsToFloat5 / 2.0f;
                                        float intBitsToFloat6 = (((Float.intBitsToFloat(i8) - intBitsToFloat5) - (h01Var.D(f5) * 2.0f)) * u2) + intBitsToFloat4 + h01Var.D(f5) + f18;
                                        float intBitsToFloat7 = (Float.intBitsToFloat(i9) / 2.0f) + b3;
                                        h01.a0(h01Var, j12, f18, (Float.floatToRawIntBits(intBitsToFloat6) << 32) | (Float.floatToRawIntBits(intBitsToFloat7) & 4294967295L), 0.0f, null, 120);
                                        float D11 = h01Var.D(f9);
                                        haVar5.j();
                                        haVar5.h(0.0f, D11 * 0.55f);
                                        haVar5.g(D11 * 0.38f, D11);
                                        haVar5.g(D11, 0.0f);
                                        ((m04) h01Var.L().o).s((intBitsToFloat4 + Float.intBitsToFloat(i8)) - D11, ru3.b(f15, D11, 2.0f, f14 + f15));
                                        try {
                                            h01.E(h01Var, haVar5, G3, 0.0f, to4Var2, 52);
                                            ru3.w(skVar, j7);
                                        } catch (Throwable th3) {
                                            j6 = j7;
                                            try {
                                                throw th3;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                ru3.w(skVar, j6);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        j6 = t2;
                                        skVar = L2;
                                    }
                                } else {
                                    float f19 = f5;
                                    float f20 = D8;
                                    float f21 = f10;
                                    long j13 = j8;
                                    float f22 = f7;
                                    ha haVar6 = haVar3;
                                    long j14 = j9;
                                    int i10 = 0;
                                    while (true) {
                                        f3 = f9;
                                        if (i10 >= 2) {
                                            break;
                                        }
                                        float f23 = f20;
                                        float b4 = ru3.b(f15, f23, 2.0f, (i10 * f15) + f14);
                                        float f24 = f23 / 2.0f;
                                        h01Var3 = h01Var3;
                                        f9 = f3;
                                        h01.J(h01Var3, b80.b(0.7f, j10), (Float.floatToRawIntBits(intBitsToFloat3 + f11) << 32) | (Float.floatToRawIntBits(b4) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32)) * 0.45f) << 32) | (Float.floatToRawIntBits(f23) & 4294967295L), (Float.floatToRawIntBits(f24) << 32) | (Float.floatToRawIntBits(f24) & 4294967295L), null, 240);
                                        i10++;
                                        f21 = f21;
                                        j13 = j13;
                                        f22 = f22;
                                        f19 = f19;
                                        f15 = f15;
                                        f20 = f23;
                                        haVar6 = haVar6;
                                        j14 = j14;
                                        f14 = f14;
                                    }
                                    float f25 = f19;
                                    ha haVar7 = haVar6;
                                    float f26 = f14;
                                    float f27 = f15;
                                    long j15 = j13;
                                    float D12 = h01Var3.D(f22);
                                    float D13 = h01Var3.D(f6);
                                    long floatToRawIntBits5 = (Float.floatToRawIntBits(D12) << 32) | (Float.floatToRawIntBits(D13) & 4294967295L);
                                    int i11 = (int) (floatToRawIntBits5 >> 32);
                                    float intBitsToFloat8 = ((Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32)) + f12) - D4) - Float.intBitsToFloat(i11);
                                    int i12 = (int) (floatToRawIntBits5 & 4294967295L);
                                    float intBitsToFloat9 = ((f27 - Float.intBitsToFloat(i12)) / 2.0f) + f26;
                                    float u3 = hm0.u(floatValue);
                                    h01Var = h01Var3;
                                    h01.J(h01Var, x92.G(x92.G(j14, j15, f21), G3, u3), (Float.floatToRawIntBits(intBitsToFloat8) << 32) | (Float.floatToRawIntBits(intBitsToFloat9) & 4294967295L), floatToRawIntBits5, (Float.floatToRawIntBits(r0) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat(i12) / 2.0f) << 32), null, 240);
                                    float intBitsToFloat10 = Float.intBitsToFloat(i12) - (h01Var.D(f25) * 2.0f);
                                    long j16 = b80.d;
                                    float f28 = intBitsToFloat10 / 2.0f;
                                    float intBitsToFloat11 = (((Float.intBitsToFloat(i11) - intBitsToFloat10) - (h01Var.D(f25) * 2.0f)) * u3) + h01Var.D(f25) + intBitsToFloat8 + f28;
                                    float intBitsToFloat12 = (Float.intBitsToFloat(i12) / 2.0f) + intBitsToFloat9;
                                    h01.a0(h01Var, j16, f28, (Float.floatToRawIntBits(intBitsToFloat11) << 32) | (Float.floatToRawIntBits(intBitsToFloat12) & 4294967295L), 0.0f, null, 120);
                                    float D14 = h01Var.D(f3);
                                    haVar7.j();
                                    haVar7.h(0.0f, D14 * 0.55f);
                                    haVar7.g(D14 * 0.38f, D14);
                                    haVar7.g(D14, 0.0f);
                                    float intBitsToFloat13 = (Float.intBitsToFloat(i11) + intBitsToFloat8) - D14;
                                    float b5 = ru3.b(f27, D14, 2.0f, f26 + f27);
                                    ((m04) h01Var.L().o).s(intBitsToFloat13, b5);
                                    try {
                                        h01.E(h01Var, haVar7, G3, 0.0f, to4Var2, 52);
                                    } finally {
                                        ((m04) h01Var.L().o).s(-intBitsToFloat13, -b5);
                                    }
                                }
                                return t45.a;
                            }
                        });
                    }
                };
                ih1Var.m0(obj2);
                P3 = obj2;
            } else {
                i4 = 0;
            }
            j((bg1) P3, ih1Var, i4);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: sl0
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    hm0.a(a00.this, ww4Var, j2, j3, (ih1) obj3, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void b(final a00 a00Var, final qx0 qx0Var, final int i2, final boolean z2, final boolean z3, ih1 ih1Var, final int i3) {
        int i4;
        int i5;
        ih1 ih1Var2;
        qx0Var.getClass();
        ih1Var.e0(-501005441);
        if ((i3 & 48) == 0) {
            i4 = (ih1Var.d(qx0Var.ordinal()) ? 32 : 16) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 384) == 0) {
            i5 = i2;
            i4 |= ih1Var.d(i5) ? 256 : 128;
        } else {
            i5 = i2;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ih1Var.g(z2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= ih1Var.g(z3) ? 16384 : 8192;
        }
        if (ih1Var.U(i4 & 1, (i4 & 9361) != 9360)) {
            hn4 b2 = te.b(qx0Var.o, null, "dockSize", ih1Var, 3072, 22);
            hn4 b3 = te.b(z2 ? 1.0f : 0.0f, null, "dockGlass", ih1Var, 3072, 22);
            hn4 b4 = te.b(z3 ? 1.0f : 0.0f, null, "dockMagnify", ih1Var, 3072, 22);
            hn4 s2 = s(0.0f, 3200, ih1Var);
            boolean f2 = ih1Var.f(b2) | ih1Var.f(b3) | ih1Var.f(b4) | ih1Var.f(s2) | ((i4 & 896) == 256);
            Object P2 = ih1Var.P();
            if (f2 || P2 == yb0.a) {
                ih1Var2 = ih1Var;
                Object yl0Var = new yl0(b2, b3, b4, s2, i5);
                ih1Var2.m0(yl0Var);
                P2 = yl0Var;
            } else {
                ih1Var2 = ih1Var;
            }
            j((bg1) P2, ih1Var2, 0);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: cm0
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hm0.b(a00.this, qx0Var, i2, z2, z3, (ih1) obj, e44.Z(i3 | 1));
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(final a00 a00Var, final boolean z2, final boolean z3, ih1 ih1Var, final int i2) {
        int i3;
        Object obj;
        ih1Var.e0(102659253);
        if ((i2 & 48) == 0) {
            i3 = (ih1Var.g(z2) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.g(z3) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 145) != 144)) {
            Object s2 = s(0.0f, 4000, ih1Var);
            wv4 a2 = zi6.a(ih1Var);
            iw4 a3 = iw4.a(uo.l, b80.d, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777210);
            boolean f2 = ih1Var.f(a2) | ih1Var.f(a3);
            Object P2 = ih1Var.P();
            Object obj2 = yb0.a;
            if (f2 || P2 == obj2) {
                w82 w82Var = new w82(1, 3, 1);
                P2 = new ArrayList(w70.s(w82Var, 10));
                Iterator it = w82Var.iterator();
                while (true) {
                    v82 v82Var = (v82) it;
                    if (!v82Var.q) {
                        break;
                    }
                    ArrayList arrayList = P2;
                    arrayList.add(wv4.a(a2, String.valueOf(v82Var.nextInt()), a3, 0L, null, 1020));
                    P2 = arrayList;
                    obj2 = obj2;
                }
                obj = obj2;
                ih1Var.m0(P2);
            } else {
                obj = obj2;
            }
            Object obj3 = (List) P2;
            c81 c81Var = th4.c;
            boolean f3 = ((i3 & 112) == 32) | ih1Var.f(s2) | ih1Var.h(obj3) | ((i3 & 896) == 256);
            Object P3 = ih1Var.P();
            if (f3 || P3 == obj) {
                Object ykVar = new yk(s2, z2, obj3, z3, (byte) 1);
                ih1Var.m0(ykVar);
                P3 = ykVar;
            }
            n63.b(c81Var, (bg1) P3, ih1Var, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: dm0
                @Override // defpackage.pg1
                public final Object f(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int Z2 = e44.Z(i2 | 1);
                    hm0.c(a00.this, z2, z3, (ih1) obj4, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void d(a00 a00Var, t01 t01Var, boolean z2, boolean z3, ih1 ih1Var, int i2) {
        int i3;
        t01Var.getClass();
        ih1Var.e0(350813544);
        if ((i2 & 48) == 0) {
            i3 = (ih1Var.d(t01Var.ordinal()) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.g(z3) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1169) != 1168)) {
            hn4 s2 = s(0.5f, 3600, ih1Var);
            c81 c81Var = th4.c;
            boolean f2 = ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ih1Var.f(s2) | ((i3 & 896) == 256);
            Object P2 = ih1Var.P();
            if (f2 || P2 == yb0.a) {
                P2 = new yk(z3, t01Var, s2, z2);
                ih1Var.m0(P2);
            }
            n63.b(c81Var, (bg1) P2, ih1Var, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new a30(a00Var, t01Var, z2, z3, i2, (byte) 2);
        }
    }

    public static final void e(final a00 a00Var, final float f2, final boolean z2, final boolean z3, final boolean z4, ih1 ih1Var, final int i2) {
        int i3;
        ih1 ih1Var2;
        c81 c81Var;
        ih1Var.e0(686767917);
        if ((i2 & 48) == 0) {
            i3 = (ih1Var.c(f2) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.g(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.g(z4) ? 16384 : 8192;
        }
        if (ih1Var.U(i3 & 1, (i3 & 9361) != 9360)) {
            hn4 s2 = s(0.0f, 6000, ih1Var);
            hn4 b2 = te.b(z2 ? 1.0f : (0.4f * f2) + 0.1f, null, "glassTint", ih1Var, 3072, 22);
            ih1Var2 = ih1Var;
            c81 c81Var2 = th4.c;
            boolean f3 = ih1Var2.f(s2) | ih1Var2.f(b2) | ((i3 & 7168) == 2048) | ((57344 & i3) == 16384) | ((i3 & 896) == 256);
            Object P2 = ih1Var2.P();
            if (f3 || P2 == yb0.a) {
                c81Var = c81Var2;
                tl0 tl0Var = new tl0(s2, b2, z3, z4, z2);
                ih1Var2.m0(tl0Var);
                P2 = tl0Var;
            } else {
                c81Var = c81Var2;
            }
            wz.a(d7.q(c81Var, (bg1) P2), ih1Var2, 0);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: ul0
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hm0.e(a00.this, f2, z2, z3, z4, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void f(d52 d52Var, long j2, ih1 ih1Var, final int i2) {
        final d52 d52Var2;
        final long j3;
        ih1 ih1Var2;
        ih1Var.e0(1722976365);
        int i3 = (ih1Var.f(d52Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.e(j2) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            d52Var2 = d52Var;
            j3 = j2;
            ih1Var2 = ih1Var;
            r32.a(d52Var2, null, th4.k(d53.a, z), j3, ih1Var2, (i3 & 14) | 432 | ((i3 << 6) & 7168), 0);
        } else {
            d52Var2 = d52Var;
            j3 = j2;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: wl0
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z2 = e44.Z(i2 | 1);
                    hm0.f(d52.this, j3, (ih1) obj, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void g(a00 a00Var, xu1 xu1Var, boolean z2, ih1 ih1Var, int i2) {
        int i3;
        xu1Var.getClass();
        ih1Var.e0(-548983585);
        if ((i2 & 48) == 0) {
            i3 = (ih1Var.d(xu1Var.ordinal()) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.g(z2) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 145) != 144)) {
            hn4 s2 = s(0.0f, 1800, ih1Var);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (P2 == obj) {
                P2 = ka.a();
                ih1Var.m0(P2);
            }
            ha haVar = (ha) P2;
            boolean f2 = ((i3 & 112) == 32) | ih1Var.f(s2) | ((i3 & 896) == 256) | ih1Var.h(haVar);
            Object P3 = ih1Var.P();
            if (f2 || P3 == obj) {
                P3 = new lb(xu1Var, s2, z2, haVar);
                ih1Var.m0(P3);
            }
            j((bg1) P3, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new vl0(a00Var, xu1Var, z2, i2);
        }
    }

    public static final void h(final a00 a00Var, final cz1 cz1Var, final boolean z2, final boolean z3, final boolean z4, final boolean z5, ih1 ih1Var, final int i2) {
        int i3;
        boolean z6;
        ih1 ih1Var2;
        cz1Var.getClass();
        ih1Var.e0(1428338445);
        if ((i2 & 48) == 0) {
            i3 = (ih1Var.d(cz1Var.ordinal()) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            z6 = z2;
            i3 |= ih1Var.g(z6) ? 256 : 128;
        } else {
            z6 = z2;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.g(z3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.g(z4) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.g(z5) ? 131072 : 65536;
        }
        if (ih1Var.U(i3 & 1, (74897 & i3) != 74896)) {
            final hn4 b2 = te.b(z4 ? 1.0f : 0.0f, null, "homeBlur", ih1Var, 3072, 22);
            final hn4 s2 = s(0.0f, 5200, ih1Var);
            boolean f2 = ((i3 & 112) == 32) | ih1Var.f(b2) | ih1Var.f(s2) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | ((i3 & 458752) == 131072);
            Object P2 = ih1Var.P();
            if (f2 || P2 == yb0.a) {
                ih1Var2 = ih1Var;
                final boolean z7 = z6;
                Object obj = new bg1() { // from class: em0
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        m20 m20Var = (m20) obj2;
                        m20Var.getClass();
                        final to4 to4Var = new to4(hm0.b * m20Var.b(), 0.0f, 0, 0, 30);
                        final hn4 hn4Var = hn4.this;
                        final hn4 hn4Var2 = s2;
                        final cz1 cz1Var2 = cz1Var;
                        final boolean z8 = z7;
                        final boolean z9 = z3;
                        final boolean z10 = z5;
                        return m20Var.a(new bg1() { // from class: am0
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:69:0x024d  */
                            /* JADX WARN: Removed duplicated region for block: B:9:0x00d0  */
                            /* JADX WARN: Type inference failed for: r11v0 */
                            /* JADX WARN: Type inference failed for: r11v1 */
                            /* JADX WARN: Type inference failed for: r11v13 */
                            /* JADX WARN: Type inference failed for: r11v2, types: [float] */
                            /* JADX WARN: Type inference failed for: r11v6, types: [long] */
                            /* JADX WARN: Type inference failed for: r11v7 */
                            /* JADX WARN: Type inference failed for: r15v0, types: [float] */
                            /* JADX WARN: Type inference failed for: r15v1 */
                            /* JADX WARN: Type inference failed for: r15v2, types: [sk] */
                            /* JADX WARN: Type inference failed for: r15v3 */
                            /* JADX WARN: Type inference failed for: r15v5 */
                            /* JADX WARN: Type inference failed for: r1v12, types: [h01, tu0] */
                            /* JADX WARN: Type inference failed for: r1v2, types: [h01, tu0] */
                            /* JADX WARN: Type inference failed for: r1v23 */
                            /* JADX WARN: Type inference failed for: r1v24 */
                            /* JADX WARN: Type inference failed for: r1v25 */
                            /* JADX WARN: Type inference failed for: r1v26 */
                            @Override // defpackage.bg1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final java.lang.Object k(java.lang.Object r39) {
                                /*
                                    Method dump skipped, instructions count: 838
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: defpackage.am0.k(java.lang.Object):java.lang.Object");
                            }
                        });
                    }
                };
                ih1Var2.m0(obj);
                P2 = obj;
            } else {
                ih1Var2 = ih1Var;
            }
            j((bg1) P2, ih1Var2, 0);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: fm0
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    hm0.h(a00.this, cz1Var, z2, z3, z4, z5, (ih1) obj2, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void i(a00 a00Var, m42 m42Var, boolean z2, boolean z3, ih1 ih1Var, int i2) {
        int i3;
        Iterator it;
        hn4 hn4Var;
        pf4 pf4Var;
        g70 g70Var;
        float f2;
        long j2;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        hy hyVar = g70.t;
        m42Var.getClass();
        ih1Var.e0(-1321411749);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(a00Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.d(m42Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.g(z3) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            hn4 s2 = s(0.0f, 2400, ih1Var);
            boolean z4 = (i3 & 112) == 32;
            Object P2 = ih1Var.P();
            g70 g70Var2 = yb0.a;
            float f3 = x;
            if (z4 || P2 == g70Var2) {
                P2 = m42Var.a(f3);
                ih1Var.m0(P2);
            }
            pf4 pf4Var2 = (pf4) P2;
            d53 d53Var = d53.a;
            g53 a2 = a00Var.a(d53Var, hyVar);
            u44 a3 = t44.a(new np(y, true, new kp((byte) 0)), g70.y, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, a2);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z5 = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z5) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var4, ih1Var, a3);
            lo4.d(eb0Var3, ih1Var, l2);
            lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(eb0Var, ih1Var, U2);
            ih1Var.d0(-1437698994);
            List list = C;
            Iterator it2 = list.iterator();
            int i4 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    w70.g0();
                    throw null;
                }
                d52 d52Var = (d52) next;
                boolean f4 = ih1Var.f(s2) | ih1Var.d(i4);
                List list2 = list;
                Object P3 = ih1Var.P();
                if (f4 || P3 == g70Var2) {
                    it = it2;
                    P3 = new dz((Object) s2, i4, (byte) 1);
                    ih1Var.m0(P3);
                } else {
                    it = it2;
                }
                g53 C2 = n63.C(d53Var, (bg1) P3);
                boolean z6 = i4 == w70.G(list2);
                List list3 = E0;
                if (!z6 || z3) {
                    hn4Var = s2;
                    pf4Var = pf4Var2;
                    g70Var = g70Var2;
                    if (z6) {
                        ih1Var.d0(1630977945);
                        g53 p2 = b33.p(th4.k(C2, f3), b80.d, pf4Var);
                        i33 c2 = wz.c(hyVar, false);
                        int hashCode2 = Long.hashCode(ih1Var.T);
                        to3 l3 = ih1Var.l();
                        g53 U3 = w70.U(ih1Var, p2);
                        sb0.d.getClass();
                        ih1Var.g0();
                        if (ih1Var.S) {
                            ih1Var.k(sf2Var);
                        } else {
                            ih1Var.p0();
                        }
                        lo4.d(eb0Var4, ih1Var, c2);
                        lo4.d(eb0Var3, ih1Var, l3);
                        lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode2));
                        lo4.c(ih1Var);
                        lo4.d(eb0Var, ih1Var, U3);
                        wz.a(b33.p(th4.k(d53Var, B), ((b80) list3.get(i4)).a, q44.a), ih1Var, 0);
                        ih1Var.q(true);
                        ih1Var.q(false);
                    } else {
                        pf4Var2 = pf4Var;
                        ih1Var.d0(1630985309);
                        g53 k2 = th4.k(C2, f3);
                        if (z2) {
                            f2 = f3;
                            j2 = t0;
                        } else {
                            b80 b80Var = (b80) list3.get(i4);
                            f2 = f3;
                            j2 = b80Var.a;
                        }
                        g53 p3 = b33.p(k2, j2, pf4Var2);
                        i33 c3 = wz.c(hyVar, false);
                        int hashCode3 = Long.hashCode(ih1Var.T);
                        to3 l4 = ih1Var.l();
                        g53 U4 = w70.U(ih1Var, p3);
                        sb0.d.getClass();
                        ih1Var.g0();
                        if (ih1Var.S) {
                            ih1Var.k(sf2Var);
                        } else {
                            ih1Var.p0();
                        }
                        lo4.d(eb0Var4, ih1Var, c3);
                        lo4.d(eb0Var3, ih1Var, l4);
                        lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode3));
                        lo4.c(ih1Var);
                        lo4.d(eb0Var, ih1Var, U4);
                        f(d52Var, z2 ? u0 : b80.d, ih1Var, 0);
                        ih1Var.q(true);
                        ih1Var.q(false);
                        f3 = f2;
                        i4 = i5;
                        it2 = it;
                        list = list2;
                        s2 = hn4Var;
                        g70Var2 = g70Var;
                    }
                } else {
                    hn4Var = s2;
                    ih1Var.d0(1630970150);
                    g53 k3 = th4.k(C2, f3);
                    g70Var = g70Var2;
                    i33 c4 = wz.c(hyVar, false);
                    pf4Var = pf4Var2;
                    int hashCode4 = Long.hashCode(ih1Var.T);
                    to3 l5 = ih1Var.l();
                    g53 U5 = w70.U(ih1Var, k3);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var4, ih1Var, c4);
                    lo4.d(eb0Var3, ih1Var, l5);
                    lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode4));
                    lo4.c(ih1Var);
                    lo4.d(eb0Var, ih1Var, U5);
                    wz.a(b33.p(th4.k(d53Var, A), ((b80) list3.get(i4)).a, q44.a), ih1Var, 0);
                    f(d52Var, b80.d, ih1Var, 48);
                    ih1Var.q(true);
                    ih1Var.q(false);
                }
                f2 = f3;
                pf4Var2 = pf4Var;
                f3 = f2;
                i4 = i5;
                it2 = it;
                list = list2;
                s2 = hn4Var;
                g70Var2 = g70Var;
            }
            ih1Var.q(false);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new a30(a00Var, m42Var, z2, z3, i2, (byte) 1);
        }
    }

    public static final void j(bg1 bg1Var, ih1 ih1Var, int i2) {
        bg1Var.getClass();
        ih1Var.e0(-567615595);
        byte b2 = 2;
        int i3 = (ih1Var.h(bg1Var) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ik4.a(ih1Var, d7.q(th4.c, bg1Var));
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new l60(bg1Var, i2, b2);
        }
    }

    public static final void k(float f2, long j2, long j3, h01 h01Var) {
        h01Var.getClass();
        float f3 = 0.2237f * f2;
        h01.J(h01Var, j2, j3, (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), null, 240);
        float f4 = f2 / 2.0f;
        float intBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) + f4;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L)) + f4;
        h01.a0(h01Var, m0, f2 * 0.18f, (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), 0.0f, null, 120);
    }

    public static final void l(h01 h01Var, float f2, float f3, float f4, float f5, float f6, int i2, to4 to4Var) {
        List list;
        char c2;
        long j2;
        int i3 = i2;
        float f7 = 402.0f * f2;
        float f8 = 17.0f * f2;
        float f9 = 103.0f * f2 * f3;
        long j3 = 4294967295L;
        float intBitsToFloat = (Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - f8) - f9;
        float f10 = 2.0f;
        float f11 = f7 - (f8 * 2.0f);
        float f12 = f2 * 64.0f;
        float f13 = 16.0f * f2;
        float B2 = ru3.B(f13, 2.0f, f7, 4.0f);
        int i4 = 0;
        while (true) {
            list = E0;
            c2 = ' ';
            j2 = j3;
            if (i4 >= 4) {
                break;
            }
            k(f12, ((b80) list.get((i4 + 2) % list.size())).a, (Float.floatToRawIntBits(r7) << 32) | (Float.floatToRawIntBits(r8) & j2), h01Var);
            o(h01Var, (0.15f * f12) + ru3.b(B2, f12, f10, (i4 * B2) + f13), (7.0f * f2) + (12.0f * f2) + f12, f12, f2);
            i4++;
            B2 = B2;
            j3 = j2;
            f10 = f10;
            f7 = f7;
            f8 = f8;
        }
        float f14 = f7;
        float f15 = f8;
        float f16 = f10;
        float f17 = 92.0f * f2;
        long floatToRawIntBits = (Float.floatToRawIntBits((f14 - f17) / f16) << 32) | (Float.floatToRawIntBits((intBitsToFloat - (22.0f * f2)) - r3) & j2);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f17) << 32) | (Float.floatToRawIntBits(r3) & j2);
        float f18 = (29.0f * f2) / f16;
        long j4 = j0;
        h01.J(h01Var, j4, floatToRawIntBits, floatToRawIntBits2, (Float.floatToRawIntBits(f18) << 32) | (Float.floatToRawIntBits(f18) & j2), null, 240);
        if (f4 > 0.0f) {
            float min = Math.min(38.0f * f2, f9 / f16);
            long floatToRawIntBits3 = (Float.floatToRawIntBits(min) << 32) | (Float.floatToRawIntBits(min) & j2);
            h01.J(h01Var, b80.b(b80.c(j4) * f4, j4), (Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & j2), (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f9) & j2), floatToRawIntBits3, null, 240);
            long j5 = k0;
            h01.J(h01Var, b80.b(b80.c(j5) * f4, j5), (Float.floatToRawIntBits(f15) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & j2), (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f9) & j2), floatToRawIntBits3, to4Var, 224);
        }
        float max = f11 / Math.max(i3, 4);
        float min2 = Math.min(f12 * f3, 0.8f * max);
        float abs = ((((1.0f - Math.abs((((f6 + 0.25f) % 1.0f) * f16) - 1.0f)) * 0.76f) + 0.12f) * f11) + f15;
        float f19 = 56.0f * f2;
        float f20 = ((f11 - (i3 * max)) / f16) + f15;
        int i5 = 0;
        while (i5 < i3) {
            float f21 = ((((i5 + 0.5f) * max) + f20) - abs) / f19;
            char c3 = c2;
            k(ru3.z(0.5f * f5, (float) Math.exp((-f21) * f21), 1.0f, min2), ((b80) list.get(i5 % list.size())).a, (Float.floatToRawIntBits(r11 - (r24 / f16)) << c3) | (Float.floatToRawIntBits((((f9 + min2) / f16) + intBitsToFloat) - r24) & j2), h01Var);
            i5++;
            f20 = f20;
            f19 = f19;
            i3 = i2;
            c2 = c3;
        }
        long floatToRawIntBits4 = (Float.floatToRawIntBits(abs) << c2) | (Float.floatToRawIntBits((f9 / f16) + intBitsToFloat) & j2);
        float f22 = f2 * 14.0f;
        h01.a0(h01Var, l0, f22, floatToRawIntBits4, 0.0f, null, 120);
        h01.a0(h01Var, k0, f22, floatToRawIntBits4, 0.0f, to4Var, 104);
    }

    public static final void m(h01 h01Var, int i2, cz1 cz1Var, boolean z2, boolean z3, boolean z4, float f2, to4 to4Var) {
        int i3;
        int i4;
        float f3;
        int i5;
        byte b2 = cz1Var.o;
        float f4 = 64.0f * f2 * (b2 > 4 ? 0.875f : 1.0f) * (z2 ? 1.15f : 1.0f);
        float f5 = (370.0f * f2) / b2;
        float f6 = ((108.7f * f2) * 6.0f) / cz1Var.p;
        float f7 = 16.0f * f2;
        int i6 = 0;
        while (true) {
            float f8 = (i6 * f6) + f7;
            float f9 = 2.0f;
            int i7 = 2;
            if (f8 >= Float.intBitsToFloat((int) (h01Var.d() & 4294967295L))) {
                break;
            }
            int i8 = 0;
            while (i8 < b2) {
                if (i2 != 0 || i6 >= i7 || i8 < b2 - 2) {
                    float b3 = ru3.b(f5, f4, f9, (i8 * f5) + f7);
                    List list = E0;
                    i3 = i6;
                    i4 = i8;
                    f3 = 2.0f;
                    i5 = 2;
                    k(f4, ((b80) list.get(((i2 * 3) + ((i6 * b2) + i8)) % list.size())).a, (Float.floatToRawIntBits(b3) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), h01Var);
                    if (z3) {
                        o(h01Var, (0.15f * f4) + b3, (7.0f * f2) + f8 + f4, f4, f2);
                    }
                } else {
                    i4 = i8;
                    f3 = f9;
                    i3 = i6;
                    i5 = i7;
                }
                i8 = i4 + 1;
                f9 = f3;
                i7 = i5;
                i6 = i3;
            }
            i6++;
        }
        if (i2 == 0) {
            float b4 = ru3.b(f5, f4, 2.0f, ((b2 - 2) * f5) + f7);
            long floatToRawIntBits = (Float.floatToRawIntBits(f5 + f4) << 32) | (Float.floatToRawIntBits(f6 + f4) & 4294967295L);
            float f10 = 22.0f * f2;
            long floatToRawIntBits2 = (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
            h01.J(h01Var, z4 ? j0 : p0, (Float.floatToRawIntBits(b4) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), floatToRawIntBits, floatToRawIntBits2, null, 240);
            if (z4) {
                h01.J(h01Var, k0, (Float.floatToRawIntBits(b4) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L), floatToRawIntBits, floatToRawIntBits2, to4Var, 224);
            }
            long j2 = z4 ? b80.d : q0;
            float f11 = 9.0f * f2;
            int i9 = 0;
            while (i9 < 3) {
                float f12 = 0.7f;
                long b5 = b80.b(i9 == 0 ? 1.0f : 0.7f, j2);
                float f13 = 14.0f * f2;
                long floatToRawIntBits3 = (Float.floatToRawIntBits(b4 + f13) << 32) | (Float.floatToRawIntBits((i9 * f11 * 2.0f) + f13 + f7) & 4294967295L);
                float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
                if (i9 == 0) {
                    f12 = 0.5f;
                }
                long floatToRawIntBits4 = (Float.floatToRawIntBits(intBitsToFloat * f12) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L);
                float f14 = f11 / 2.0f;
                h01.J(h01Var, b5, floatToRawIntBits3, floatToRawIntBits4, (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f14) & 4294967295L), null, 240);
                i9++;
            }
        }
    }

    public static final void n(h01 h01Var, float f2) {
        h01 h01Var2 = h01Var;
        float D2 = h01Var2.D(v);
        float D3 = h01Var2.D(u);
        float D4 = h01Var2.D(t);
        float f3 = D4 * 2.0f;
        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)) - ((((D2 * 2.0f) + D3) + f3) * f2);
        h01.Q(h01Var2, r0, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var2.d() >> 32))) << 32) | (Float.floatToRawIntBits(r2) & 4294967295L), 0.0f, null, 0, 120);
        float B2 = ru3.B(D3, 9.0f, Float.intBitsToFloat((int) (h01Var2.d() >> 32)) - f3, 10.0f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = 0;
            while (i3 < 10) {
                float D5 = h01Var2.D(w);
                h01Var2 = h01Var;
                h01.J(h01Var2, s0, (Float.floatToRawIntBits(((B2 + D3) * i3) + D4) << 32) | (Float.floatToRawIntBits(((D2 + D3) * i2) + intBitsToFloat + D4) & 4294967295L), (Float.floatToRawIntBits(B2) << 32) | (Float.floatToRawIntBits(D2) & 4294967295L), (Float.floatToRawIntBits(D5) << 32) | (Float.floatToRawIntBits(D5) & 4294967295L), null, 240);
                i3++;
                i2 = i2;
            }
            i2++;
            h01Var2 = h01Var;
        }
    }

    public static final void o(h01 h01Var, float f2, float f3, float f4, float f5) {
        long b2 = b80.b(0.7f, b80.d);
        long floatToRawIntBits = (Float.floatToRawIntBits(f3) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f4 * 0.7f) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L);
        float f6 = (5.0f * f5) / 2.0f;
        h01.J(h01Var, b2, floatToRawIntBits, floatToRawIntBits2, (Float.floatToRawIntBits(f6) << 32) | (4294967295L & Float.floatToRawIntBits(f6)), null, 240);
    }

    public static final float p(float f2) {
        return ru3.C(f2, 2.0f, 3.0f, f2 * f2);
    }

    public static final float q(float f2) {
        if (f2 < 0.5f) {
            return 1.0f;
        }
        if (f2 < 0.6f) {
            return 1.0f - p((f2 - 0.5f) / 0.1f);
        }
        if (f2 < 0.9f) {
            return 0.0f;
        }
        return p((f2 - 0.9f) / 0.1f);
    }

    public static final float r(h01 h01Var, float f2) {
        return Math.min(Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 402.0f, Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / f2);
    }

    public static final hn4 s(float f2, int i2, ih1 ih1Var) {
        ih1Var.d0(854166923);
        w83 F2 = ux5.F(Float.valueOf(f2), ih1Var);
        boolean z2 = true;
        if (((Boolean) ih1Var.j(zy3.a)).booleanValue()) {
            ih1Var.d0(-1194296291);
        } else {
            ih1Var.d0(515663975);
            z2 = true ^ ((Boolean) ih1Var.j(a)).booleanValue();
        }
        ih1Var.q(false);
        if (z2) {
            ih1Var.q(false);
            return F2;
        }
        b72 a2 = x07.a(x07.b("preview", ih1Var), 0.0f, 1.0f, or4.D(or4.m0(i2, 0, d21.d, 2), null, 6), "phase", ih1Var, 29112);
        ih1Var.q(false);
        return a2;
    }

    public static final int t(xu1 xu1Var) {
        int ordinal = xu1Var.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        int i2 = 1;
        if (ordinal != 1) {
            i2 = 2;
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return 3;
                }
                g24.c();
                return 0;
            }
        }
        return i2;
    }

    public static final float u(float f2) {
        if (f2 < 0.45f) {
            return 1.0f;
        }
        if (f2 < 0.51f) {
            return 1.0f - p((f2 - 0.45f) / 0.06f);
        }
        if (f2 < 0.94f) {
            return 0.0f;
        }
        return p((f2 - 0.94f) / 0.06f);
    }
}
