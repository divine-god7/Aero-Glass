package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class bs0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;

    public /* synthetic */ bs0(fu0 fu0Var, byte b) {
        this.o = b;
        this.p = fu0Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        final byte b2 = 1;
        final fu0 fu0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((Integer) obj).intValue() == 6 ? fu0Var.b(new se0((byte) 12)) : d53.a;
            case 1:
                return fu0Var.b(new q50(((Integer) obj).intValue(), (byte) 1));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                final float intBitsToFloat = Float.intBitsToFloat((int) (m20Var.o.d() & 4294967295L)) / 62.0f;
                final to4 to4Var = new to4(2.0f * intBitsToFloat, 0.0f, 0, 0, 30);
                final byte b3 = 0;
                return m20Var.a(new bg1() { // from class: yt0
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        byte b4 = b3;
                        t45 t45Var = t45.a;
                        float f = intBitsToFloat;
                        fu0 fu0Var2 = fu0Var;
                        switch (b4) {
                            case u42.s /* 0 */:
                                h01 h01Var = (h01) obj2;
                                List list = eu0.m;
                                h01Var.getClass();
                                float a = fu0Var2.a();
                                int i = a >= eu0.l.c ? 3 : a >= eu0.k.c ? 2 : 0;
                                int size = list.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    long floatToRawIntBits = (Float.floatToRawIntBits(ru3.z(i2, 54.0f, 33.0f, f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 2.0f) & 4294967295L);
                                    h01.a0(h01Var, ((b80) list.get(i2)).a, f * 17.0f, floatToRawIntBits, 0.0f, null, 120);
                                    if (i2 == i) {
                                        h01.a0(h01Var, b80.d, f * 21.0f, floatToRawIntBits, 0.0f, to4Var, 104);
                                    }
                                }
                                break;
                            default:
                                h01 h01Var2 = (h01) obj2;
                                h01Var2.getClass();
                                float a2 = fu0Var2.a();
                                long g = qc3.g(f, a43.c(eu0.I(0), eu0.I(1), (1.0f - nz5.d(nz5.i(a2, 3000.0f, 3450.0f))) * nz5.d(nz5.i(a2, eu0.v.c, 760.0f))));
                                float f2 = 22.25f * f;
                                h01.J(h01Var2, b80.d, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g >> 32)) - (54.583332f * f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g & 4294967295L)) - (63.25f * f)) & 4294967295L), (Float.floatToRawIntBits(109.166664f * f) << 32) | (Float.floatToRawIntBits(126.5f * f) & 4294967295L), (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), to4Var, 224);
                                break;
                        }
                        return t45Var;
                    }
                });
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return fu0Var.b(new q50(((Integer) obj).intValue(), (byte) 2));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                int intValue = ((Integer) obj).intValue();
                return intValue == 3 ? fu0Var.b(new au0(fu0Var, intValue, (byte) 12)) : fu0Var.b(new q50(intValue, (byte) 3));
            default:
                m20 m20Var2 = (m20) obj;
                m20Var2.getClass();
                final float intBitsToFloat2 = Float.intBitsToFloat((int) (m20Var2.o.d() >> 32)) / 402.0f;
                final to4 to4Var2 = new to4(intBitsToFloat2 * 2.5f, 0.0f, 0, 0, 30);
                return m20Var2.a(new bg1() { // from class: yt0
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        byte b4 = b2;
                        t45 t45Var = t45.a;
                        float f = intBitsToFloat2;
                        fu0 fu0Var2 = fu0Var;
                        switch (b4) {
                            case u42.s /* 0 */:
                                h01 h01Var = (h01) obj2;
                                List list = eu0.m;
                                h01Var.getClass();
                                float a = fu0Var2.a();
                                int i = a >= eu0.l.c ? 3 : a >= eu0.k.c ? 2 : 0;
                                int size = list.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    long floatToRawIntBits = (Float.floatToRawIntBits(ru3.z(i2, 54.0f, 33.0f, f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 2.0f) & 4294967295L);
                                    h01.a0(h01Var, ((b80) list.get(i2)).a, f * 17.0f, floatToRawIntBits, 0.0f, null, 120);
                                    if (i2 == i) {
                                        h01.a0(h01Var, b80.d, f * 21.0f, floatToRawIntBits, 0.0f, to4Var2, 104);
                                    }
                                }
                                break;
                            default:
                                h01 h01Var2 = (h01) obj2;
                                h01Var2.getClass();
                                float a2 = fu0Var2.a();
                                long g = qc3.g(f, a43.c(eu0.I(0), eu0.I(1), (1.0f - nz5.d(nz5.i(a2, 3000.0f, 3450.0f))) * nz5.d(nz5.i(a2, eu0.v.c, 760.0f))));
                                float f2 = 22.25f * f;
                                h01.J(h01Var2, b80.d, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g >> 32)) - (54.583332f * f)) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (g & 4294967295L)) - (63.25f * f)) & 4294967295L), (Float.floatToRawIntBits(109.166664f * f) << 32) | (Float.floatToRawIntBits(126.5f * f) & 4294967295L), (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L), to4Var2, 224);
                                break;
                        }
                        return t45Var;
                    }
                });
        }
    }
}
