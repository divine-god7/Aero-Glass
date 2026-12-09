package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tl0 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ tl0(hn4 hn4Var, hn4 hn4Var2, boolean z, boolean z2, boolean z3) {
        this.s = hn4Var;
        this.t = hn4Var2;
        this.p = z;
        this.q = z2;
        this.r = z3;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float x;
        byte b = this.o;
        Object obj2 = this.t;
        Object obj3 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                final hn4 hn4Var = (hn4) obj3;
                final hn4 hn4Var2 = (hn4) obj2;
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) * 0.62f;
                float b2 = m20Var.b() * hm0.W;
                final long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(b2) & 4294967295L);
                int i = (int) (floatToRawIntBits >> 32);
                float intBitsToFloat2 = (Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) - Float.intBitsToFloat(i)) / 2.0f;
                int i2 = (int) (floatToRawIntBits & 4294967295L);
                float intBitsToFloat3 = (Float.intBitsToFloat((int) (m20Var.o.d() & 4294967295L)) - Float.intBitsToFloat(i2)) / 2.0f;
                final long floatToRawIntBits2 = (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32);
                float b3 = m20Var.b() * hm0.X;
                final long floatToRawIntBits3 = (Float.floatToRawIntBits(b3) << 32) | (Float.floatToRawIntBits(b3) & 4294967295L);
                long j = b80.d;
                List R = w70.R(new b80(b80.b(0.95f, j)), new b80(b80.b(0.2f, j)));
                float intBitsToFloat4 = Float.intBitsToFloat(i) + Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32));
                float intBitsToFloat5 = Float.intBitsToFloat(i2) + Float.intBitsToFloat((int) (floatToRawIntBits2 & 4294967295L));
                final bs2 p = o63.p(R, floatToRawIntBits2, (Float.floatToRawIntBits(intBitsToFloat4) << 32) | (Float.floatToRawIntBits(intBitsToFloat5) & 4294967295L));
                final float b4 = m20Var.b() * hm0.Z;
                final to4 to4Var = new to4(m20Var.b() * hm0.Y, 0.0f, 0, 0, 30);
                final to4 to4Var2 = new to4(m20Var.b() * hm0.b, 0.0f, 0, 0, 30);
                final rx3 q = o63.q(w70.R(new b80(b80.b(0.55f, j)), new b80(b80.k)), 0L, b4);
                final boolean z = this.p;
                final boolean z2 = this.q;
                final boolean z3 = this.r;
                return m20Var.a(new bg1() { // from class: xl0
                    @Override // defpackage.bg1
                    public final Object k(Object obj4) {
                        rx3 rx3Var = q;
                        float f = b4;
                        h01 h01Var = (h01) obj4;
                        h01Var.getClass();
                        hn4 hn4Var3 = hn4.this;
                        float floatValue = ((Number) hn4Var3.getValue()).floatValue() * 6.2831855f;
                        List list = hm0.d0;
                        int size = list.size();
                        int i3 = 0;
                        while (i3 < size) {
                            long j2 = ((b80) list.get(i3)).a;
                            float D = h01Var.D(hm0.a0);
                            hn4 hn4Var4 = hn4Var3;
                            rx3 rx3Var2 = rx3Var;
                            double d = (i3 * 2.1f) + floatValue;
                            float z4 = ru3.z((float) Math.sin(d), 0.12f, hm0.b0[i3], Float.intBitsToFloat((int) (h01Var.d() >> 32)));
                            float z5 = ru3.z((float) Math.cos(d), 0.12f, hm0.c0[i3], Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)));
                            h01.a0(h01Var, j2, D, (Float.floatToRawIntBits(z5) & 4294967295L) | (Float.floatToRawIntBits(z4) << 32), 0.0f, null, 120);
                            i3++;
                            hn4Var3 = hn4Var4;
                            rx3Var = rx3Var2;
                        }
                        hn4 hn4Var5 = hn4Var3;
                        rx3 rx3Var3 = rx3Var;
                        long b5 = b80.b(((Number) hn4Var2.getValue()).floatValue(), b80.d);
                        long j3 = floatToRawIntBits2;
                        long j4 = floatToRawIntBits;
                        long j5 = floatToRawIntBits3;
                        h01.J(h01Var, b5, j3, j4, j5, null, 240);
                        if (z) {
                            h01.y(h01Var, p, j3, j4, j5, to4Var, 208);
                            j4 = j4;
                            j3 = j3;
                        } else {
                            h01.J(h01Var, hm0.e0, j3, j4, j5, to4Var2, 224);
                        }
                        if (z2 && !z3) {
                            int i4 = (int) (j3 >> 32);
                            int i5 = (int) (j4 >> 32);
                            float abs = ((((1.0f - Math.abs((((Number) hn4Var5.getValue()).floatValue() * 2.0f) - 1.0f)) * 0.8f) + 0.1f) * Float.intBitsToFloat(i5)) + Float.intBitsToFloat(i4);
                            float intBitsToFloat6 = Float.intBitsToFloat(i4);
                            int i6 = (int) (j3 & 4294967295L);
                            float intBitsToFloat7 = Float.intBitsToFloat(i6);
                            float intBitsToFloat8 = Float.intBitsToFloat(i5) + Float.intBitsToFloat(i4);
                            float intBitsToFloat9 = Float.intBitsToFloat((int) (j4 & 4294967295L)) + Float.intBitsToFloat(i6);
                            sk L = h01Var.L();
                            long t = L.t();
                            L.i().o();
                            try {
                                ((m04) L.o).e(intBitsToFloat6, intBitsToFloat7, intBitsToFloat8, intBitsToFloat9, 1);
                                float intBitsToFloat10 = Float.intBitsToFloat(i6);
                                ((m04) h01Var.L().o).s(abs, intBitsToFloat10);
                                try {
                                    h01.s0(h01Var, rx3Var3, f, 0L, 0.0f, 120);
                                } finally {
                                    ((m04) h01Var.L().o).s(-abs, -intBitsToFloat10);
                                }
                            } finally {
                                ru3.w(L, t);
                            }
                        }
                        return t45.a;
                    }
                });
            default:
                zf1 zf1Var = (zf1) obj3;
                zf1 zf1Var2 = (zf1) obj2;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                if (this.p) {
                    x = ((Number) zf1Var.a()).floatValue();
                } else if (this.q) {
                    if (((Boolean) zf1Var2.a()).booleanValue()) {
                        x = ((Number) zf1Var.a()).floatValue();
                    }
                    x = 1.0f;
                } else {
                    if (this.r) {
                        x = b33.x(((Number) zf1Var.a()).floatValue() / 0.15f, 0.0f, 1.0f);
                    }
                    x = 1.0f;
                }
                t24Var.c(x);
                return t45.a;
        }
    }

    public /* synthetic */ tl0(boolean z, zf1 zf1Var, boolean z2, zf1 zf1Var2, boolean z3) {
        this.p = z;
        this.s = zf1Var;
        this.q = z2;
        this.t = zf1Var2;
        this.r = z3;
    }
}
