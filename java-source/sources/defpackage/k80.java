package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class k80 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ k80(ym4 ym4Var, xe4 xe4Var, float f, xm4 xm4Var) {
        this.o = (byte) 4;
        this.q = ym4Var;
        this.r = xe4Var;
        this.p = f;
        this.s = xm4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        long floatToRawIntBits;
        byte b = this.o;
        int i = 0;
        float f = 2.0f;
        t45 t45Var = t45.a;
        char c = ' ';
        long j = 4294967295L;
        Object obj2 = this.s;
        float f2 = this.p;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                w83 w83Var = (w83) obj4;
                w83 w83Var2 = (w83) obj3;
                w83 w83Var3 = (w83) obj2;
                qc3 qc3Var = (qc3) obj;
                qc3 qc3Var2 = (qc3) w83Var.getValue();
                if (qc3Var2 != null) {
                    floatToRawIntBits = qc3Var2.a;
                } else {
                    float intBitsToFloat = Float.intBitsToFloat((int) (((rh4) w83Var2.getValue()).a >> 32)) / 2.0f;
                    floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (((rh4) w83Var2.getValue()).a & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
                }
                if (qc3.d(qc3.e(qc3Var.a, floatToRawIntBits)) <= f2 / 2.0f) {
                } else {
                    w83Var.setValue(qc3Var);
                }
                return t45Var;
            case 1:
                qv4 qv4Var = (qv4) obj4;
                o65 o65Var = (o65) obj3;
                jy jyVar = (jy) obj2;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float f3 = 30.0f * f2;
                long j2 = qv4Var.c;
                bj6.a(h01Var, qv4Var, (Float.floatToRawIntBits((76.0f * f2) - (((int) (j2 >> 32)) / 2)) << 32) | (Float.floatToRawIntBits(f3 - (((int) (j2 & 4294967295L)) / 2)) & 4294967295L), 0.0f, 250);
                float f4 = 3.2f * f2;
                for (int i2 = 4; i < i2; i2 = 4) {
                    int i3 = i + 1;
                    float f5 = i3 * 2.8f * f2;
                    float f6 = f4 / 2.0f;
                    h01.J(h01Var, b80.d, (Float.floatToRawIntBits((((1.8f * f2) + f4) * i) + (285.0f * f2)) << 32) | (Float.floatToRawIntBits(((5.6f * f2) + f3) - f5) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), (Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), null, 240);
                    i = i3;
                }
                float f7 = 307.0f * f2;
                float f8 = f3 - ((17.0f * f2) / 2.0f);
                ((m04) h01Var.L().o).s(f7, f8);
                try {
                    o65Var.c(h01Var, (Float.floatToRawIntBits(r2) << 32) | (Float.floatToRawIntBits(r2) & 4294967295L), 1.0f, jyVar);
                    ((m04) h01Var.L().o).s(-f7, -f8);
                    long floatToRawIntBits2 = (Float.floatToRawIntBits(27.0f * f2) << 32) | (Float.floatToRawIntBits(13.0f * f2) & 4294967295L);
                    float intBitsToFloat2 = f3 - (Float.intBitsToFloat((int) (floatToRawIntBits2 & 4294967295L)) / 2.0f);
                    long j3 = b80.d;
                    float f9 = 330.0f * f2;
                    float f10 = 4.2f * f2;
                    h01.J(h01Var, b80.b(0.4f, j3), (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), floatToRawIntBits2, (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L), null, 240);
                    long floatToRawIntBits3 = (Float.floatToRawIntBits(f9 + r5) << 32) | (Float.floatToRawIntBits(intBitsToFloat2 + r5) & 4294967295L);
                    int i4 = (int) (floatToRawIntBits2 >> 32);
                    float f11 = f2 * 2.0f * 2.0f;
                    long floatToRawIntBits4 = (Float.floatToRawIntBits((Float.intBitsToFloat(i4) - f11) * 0.8f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(r0) - f11) & 4294967295L);
                    float f12 = 2.1999998f * f2;
                    h01.J(h01Var, j3, floatToRawIntBits3, floatToRawIntBits4, (Float.floatToRawIntBits(f12) << 32) | (Float.floatToRawIntBits(f12) & 4294967295L), null, 240);
                    float f13 = 5.0f * f2;
                    h01.J(h01Var, b80.b(0.4f, j3), (Float.floatToRawIntBits((r5 / 2.0f) + (Float.intBitsToFloat(i4) + f9)) << 32) | (Float.floatToRawIntBits(f3 - (f13 / 2.0f)) & 4294967295L), (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L), (Float.floatToRawIntBits(r5) << 32) | (Float.floatToRawIntBits(r5) & 4294967295L), null, 240);
                    long floatToRawIntBits5 = (Float.floatToRawIntBits(138.0f * f2) << 32) | (Float.floatToRawIntBits(11.0f * f2) & 4294967295L);
                    long floatToRawIntBits6 = (Float.floatToRawIntBits(126.0f * f2) << 32) | (Float.floatToRawIntBits(37.0f * f2) & 4294967295L);
                    float f14 = f2 * 18.5f;
                    h01.J(h01Var, b80.b, floatToRawIntBits5, floatToRawIntBits6, (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f14) & 4294967295L), null, 240);
                    return t45Var;
                } catch (Throwable th) {
                    ((m04) h01Var.L().o).s(-f7, -f8);
                    throw th;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                tu0 tu0Var = (tu0) obj4;
                final gu0 gu0Var = (gu0) obj3;
                final fu0 fu0Var = (fu0) obj2;
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                long d = m20Var.o.d();
                m20Var.o.getLayoutDirection().getClass();
                nh0 l = ux5.l(m20Var.b() * 69.5f * f2, 0.6f, d);
                final n63 K = ux5.K(l.a, l.b, d);
                final float b2 = tu0Var.b() * 2.4f * f2;
                float f15 = b2 * 2.0f;
                long floatToRawIntBits7 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) - f15) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m20Var.o.d() & 4294967295L)) - f15) & 4294967295L);
                m20Var.o.getLayoutDirection().getClass();
                nh0 l2 = ux5.l(m20Var.b() * 67.1f * f2, 0.6f, floatToRawIntBits7);
                final n63 K2 = ux5.K(l2.a, l2.b, floatToRawIntBits7);
                final bs2 bs2Var = new bs2(ou0.h, null, 0L, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m20Var.o.d() >> 32))) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (m20Var.o.d() & 4294967295L))) & 4294967295L));
                final float b3 = tu0Var.b() * f2;
                return m20Var.a(new bg1() { // from class: ju0
                    @Override // defpackage.bg1
                    public final Object k(Object obj5) {
                        n63 n63Var = K2;
                        h01 h01Var2 = (h01) obj5;
                        h01Var2.getClass();
                        bg1 bg1Var = gu0.this.f;
                        float floatValue = bg1Var != null ? ((Number) bg1Var.k(Float.valueOf(fu0Var.a()))).floatValue() : 0.0f;
                        float f16 = b3;
                        float f17 = 1.8f * f16;
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var2.d() >> 32)) - f17;
                        float f18 = ((f16 * 2.0f) + f17) / 2.0f;
                        long floatToRawIntBits8 = (Float.floatToRawIntBits(f18) << 32) | (Float.floatToRawIntBits(f18) & 4294967295L);
                        long j4 = ou0.g;
                        float f19 = f16 * 64.0f;
                        h01.J(h01Var2, j4, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(f16 * 190.0f) & 4294967295L), (Float.floatToRawIntBits(r19) << 32) | (Float.floatToRawIntBits(f19) & 4294967295L), floatToRawIntBits8, null, 240);
                        h01.J(h01Var2, j4, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(f16 * 268.0f) & 4294967295L), (Float.floatToRawIntBits(r19) << 32) | (Float.floatToRawIntBits(f19) & 4294967295L), floatToRawIntBits8, null, 240);
                        h01.J(h01Var2, j4, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(360.0f * f16) & 4294967295L), (Float.floatToRawIntBits(92.0f * f16) & 4294967295L) | (Float.floatToRawIntBits(r19) << 32), floatToRawIntBits8, null, 240);
                        e44.x(h01Var2, K, bs2Var, 0.0f, null, 60);
                        m04 m04Var = (m04) h01Var2.L().o;
                        float f20 = b2;
                        m04Var.s(f20, f20);
                        try {
                            e44.y(h01Var2, n63Var, ou0.f);
                            float f21 = -f20;
                            ((m04) h01Var2.L().o).s(f21, f21);
                            if (floatValue != 0.0f) {
                                float f22 = f16 * 4.0f;
                                h01.J(h01Var2, b80.b(Math.abs(floatValue) * 0.9f, b80.d), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var2.d() >> 32)) - f22) << 32) | (Float.floatToRawIntBits(((floatValue <= 0.0f ? 268.0f : 190.0f) - 4.0f) * f16) & 4294967295L), (Float.floatToRawIntBits(2.0f * f22) << 32) | (Float.floatToRawIntBits(f16 * 72.0f) & 4294967295L), (Float.floatToRawIntBits(f22) << 32) | (Float.floatToRawIntBits(f22) & 4294967295L), null, 240);
                            }
                            return t45.a;
                        } catch (Throwable th2) {
                            m04 m04Var2 = (m04) h01Var2.L().o;
                            float f23 = -f20;
                            m04Var2.s(f23, f23);
                            throw th2;
                        }
                    }
                });
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ll1 ll1Var = (ll1) obj4;
                int[] iArr = (int[]) obj3;
                float[] fArr = (float[]) obj2;
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                float D = il2Var.D(f2);
                float f16 = ip1.a;
                float D2 = il2Var.D(16.0f);
                pk2 layoutDirection = il2Var.getLayoutDirection();
                d40 d40Var = il2Var.o;
                dm3 dm3Var = layoutDirection == pk2.p ? new dm3(Float.valueOf(D2), Float.valueOf(Float.intBitsToFloat((int) (d40Var.d() >> 32)) - D)) : new dm3(Float.valueOf(D), Float.valueOf(Float.intBitsToFloat((int) (d40Var.d() >> 32)) - D2));
                float floatValue = ((Number) dm3Var.o).floatValue();
                float floatValue2 = ((Number) dm3Var.p).floatValue();
                float D3 = il2Var.D(ll1Var.g);
                int i5 = iArr[0];
                if (i5 > 32) {
                    i5 = 32;
                }
                int i6 = 1;
                while (i6 < i5) {
                    float f17 = fArr[i6] - (D3 / f);
                    char c2 = c;
                    long j4 = j;
                    h01.H0(il2Var, ll1Var.d, (Float.floatToRawIntBits(floatValue) << c2) | (Float.floatToRawIntBits(f17) & j4), (Float.floatToRawIntBits(floatValue2) << c2) | (Float.floatToRawIntBits(f17) & j4), D3, 0, null, 496);
                    i6++;
                    t45Var = t45Var;
                    f = f;
                    c = c2;
                    j = j4;
                }
                return t45Var;
            default:
                ym4 ym4Var = (ym4) obj4;
                xm4 xm4Var = (xm4) obj2;
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                rm4 b4 = ym4Var.b((xe4) obj3, f2);
                float[] fArr2 = b4.l;
                while (i < 16) {
                    if (i != 4) {
                        fArr2[(i * 4) + 2] = 0.0f;
                    }
                    i++;
                }
                b4.e = 0.0f;
                ff4 ff4Var = (ff4) ym4Var.p.getValue();
                Bitmap bitmap = ff4Var != null ? ff4Var.b : null;
                ff4 ff4Var2 = (ff4) ym4Var.q.getValue();
                xm4Var.a(bitmap, ff4Var2 != null ? ff4Var2.b : null);
                xm4Var.a.setFloatUniform("size", Float.intBitsToFloat((int) (h01Var2.d() >> 32)), Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)));
                xm4Var.a.setFloatUniform("px", f2);
                xm4Var.a.setFloatUniform("reveal", b4.a);
                xm4Var.a.setFloatUniform("boost", b4.b);
                xm4Var.a.setFloatUniform("wave", b4.c);
                xm4Var.a.setFloatUniform("direction", b4.d);
                xm4Var.a.setFloatUniform("dim", b4.e);
                xm4Var.a.setFloatUniform("drop", b4.h, b4.i, b4.j);
                xm4Var.a.setFloatUniform("ripple", b4.k);
                xm4Var.a.setFloatUniform("ambient", b4.f, b4.g);
                xm4Var.a.setFloatUniform("panes", fArr2);
                xm4Var.a.setFloatUniform("looks", b4.m);
                p5.b(h01Var2.L().i()).drawRect(0.0f, 0.0f, Float.intBitsToFloat((int) (h01Var2.d() >> 32)), Float.intBitsToFloat((int) (h01Var2.d() & 4294967295L)), xm4Var.b);
                return t45Var;
        }
    }

    public /* synthetic */ k80(float f, Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = f;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
    }
}
