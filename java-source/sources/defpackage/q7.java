package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class q7 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;

    public /* synthetic */ q7(long j, byte b) {
        this.o = b;
        this.p = j;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        x30 x30Var;
        Object k24Var;
        byte b = this.o;
        long j = this.p;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                m20 m20Var = (m20) obj;
                float intBitsToFloat = Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) / 2.0f;
                return m20Var.c(new r7(intBitsToFloat, (Object) jm6.e(m20Var, intBitsToFloat), (Object) new jy(5, j), (byte) 0));
            case 1:
                v00 v00Var = (v00) obj;
                bg1 bg1Var = v00Var.b;
                if (bg1Var != null && (x30Var = v00Var.a) != null) {
                    try {
                        k24Var = bg1Var.k(Long.valueOf(j));
                    } catch (Throwable th) {
                        k24Var = new k24(th);
                    }
                    x30Var.h(k24Var);
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((hb4) obj).b(oa4.a, new na4(lu1.o, this.p, ma4.p, true));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                to4 to4Var = new to4(h01Var.D(1.0f) * 0.6f, 0.0f, 0, 0, 30);
                float b2 = rh4.b(h01Var.d());
                long o0 = h01Var.o0();
                Iterator it = w70.R(Float.valueOf(0.12f), Float.valueOf(0.26f), Float.valueOf(0.4f)).iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    long j2 = this.p;
                    if (!hasNext) {
                        h01.H0(h01Var, j2, 0L, (Float.floatToRawIntBits(b2) << 32) | (Float.floatToRawIntBits(b2) & 4294967295L), to4Var.k, 0, null, 496);
                        h01.H0(h01Var, j2, (Float.floatToRawIntBits(b2) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(b2) & 4294967295L), to4Var.k, 0, null, 496);
                        int i = (int) (o0 >> 32);
                        h01.H0(h01Var, j2, (Float.floatToRawIntBits(Float.intBitsToFloat(i)) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat(i)) << 32) | (Float.floatToRawIntBits(b2) & 4294967295L), to4Var.k, 0, null, 496);
                        int i2 = (int) (o0 & 4294967295L);
                        h01.H0(h01Var, j2, (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i2)) & 4294967295L), (Float.floatToRawIntBits(b2) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat(i2)) & 4294967295L), to4Var.k, 0, null, 496);
                        float f = b2 - (2.0f * (0.1f * b2));
                        h01.Q(h01Var, j2, (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L), 0.0f, to4Var, 0, 104);
                        return t45Var;
                    }
                    h01.a0(h01Var, j2, ((Number) it.next()).floatValue() * b2, o0, 0.0f, to4Var, 104);
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var2.d() >> 32)) * 0.2237f;
                h01.J(h01Var2, this.p, 0L, 0L, (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), null, 246);
                return t45Var;
            case 5:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var3.d() & 4294967295L)) / 2.0f;
                h01.J(h01Var3, this.p, 0L, 0L, (Float.floatToRawIntBits(intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L), null, 246);
                return t45Var;
            case 6:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var4.d() >> 32)) * 0.2237f;
                h01.J(h01Var4, this.p, 0L, 0L, (Float.floatToRawIntBits(intBitsToFloat4) << 32) | (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L), null, 246);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((m83) obj).e(dv1.b, Long.valueOf(j));
                return null;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                gz1 gz1Var = (gz1) obj;
                gz1Var.getClass();
                return j07.d(gz1Var, j);
            default:
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                i54 E = b54Var.E("DELETE FROM launches WHERE time < ?");
                try {
                    E.c(1, j);
                    E.A();
                    return t45Var;
                } finally {
                    E.close();
                }
        }
    }
}
