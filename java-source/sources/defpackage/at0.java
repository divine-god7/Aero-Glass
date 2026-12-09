package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class at0 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ at0(byte b) {
        this.o = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        d53 d53Var = d53.a;
        byte b2 = 0;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() >> 32)) / 354.0f;
                while (b2 < 4) {
                    long j = b80.d;
                    mt0.p(h01Var, (b2 * 44.0f) + 168.0f, 98.0f, 26.0f, 8.0f, intBitsToFloat, b80.b(0.6f, j));
                    float f = intBitsToFloat;
                    h01.a0(h01Var, b80.b(b2 == 0 ? 1.0f : 0.6f, j), f * 6.0f, (Float.floatToRawIntBits((r24 + 13.0f) * f) << 32) | (Float.floatToRawIntBits(f * 128.0f) & 4294967295L), 0.0f, null, 120);
                    intBitsToFloat = f;
                    b2++;
                }
                return t45Var;
            case 1:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var2.d() >> 32)) / 151.0f;
                float f2 = intBitsToFloat2 * 11.0f;
                long floatToRawIntBits = (Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f2) & 4294967295L);
                float f3 = 52.0f * intBitsToFloat2;
                float f4 = intBitsToFloat2 * 12.0f;
                h01.J(h01Var2, et0.d, floatToRawIntBits, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), null, 240);
                long j2 = b80.d;
                mt0.p(h01Var2, 11.0f, 76.0f, 96.0f, 8.0f, intBitsToFloat2, j2);
                mt0.p(h01Var2, 11.0f, 91.0f, 70.0f, 8.0f, intBitsToFloat2, b80.b(0.6f, j2));
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                h01.a0(h01Var3, et0.c, 0.0f, 0L, 0.0f, null, 126);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                mt0.p(h01Var4, 72.0f, 30.0f, 52.0f, 8.0f, Float.intBitsToFloat((int) (h01Var4.d() & 4294967295L)) / 68.0f, b80.d);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj).getClass();
                return d53Var;
            case 5:
                ((Integer) obj).getClass();
                return Boolean.FALSE;
            case 6:
                h01 h01Var5 = (h01) obj;
                h01Var5.getClass();
                h01.a0(h01Var5, mt0.a, 0.0f, 0L, 0.0f, null, 126);
                float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var5.d() >> 32)) * 0.24f;
                h01.H0(h01Var5, b80.b, (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var5.d() >> 32)) / 2.0f) - intBitsToFloat3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) / 2.0f) & 4294967295L), (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var5.d() >> 32)) / 2.0f) + intBitsToFloat3) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) / 2.0f) & 4294967295L), Float.intBitsToFloat((int) (h01Var5.d() >> 32)) * 0.11f, 1, null, 480);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                h01 h01Var6 = (h01) obj;
                h01Var6.getClass();
                float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var6.d() & 4294967295L)) / 48.0f;
                h01.Q(h01Var6, ro.a, (Float.floatToRawIntBits(intBitsToFloat4 * 12.0f) & 4294967295L) | (Float.floatToRawIntBits(50.0f * intBitsToFloat4) << 32), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var6.d() & 4294967295L)) - (intBitsToFloat4 * 24.0f)) & 4294967295L) | (Float.floatToRawIntBits(2.5f * intBitsToFloat4) << 32), 0.0f, null, 0, 120);
                return t45Var;
            case 9:
                float floatValue = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue, 3300.0f, 3650.0f))) * nz5.d(nz5.i(floatValue, 1900.0f, 2300.0f)));
            case 10:
                h01 h01Var7 = (h01) obj;
                h01Var7.getClass();
                float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var7.d() >> 32)) / 156.5f;
                long j3 = b80.d;
                mt0.p(h01Var7, 18.0f, 123.0f, 90.0f, 9.0f, intBitsToFloat5, j3);
                mt0.p(h01Var7, 18.0f, 141.0f, 63.0f, 9.0f, intBitsToFloat5, b80.b(0.6f, j3));
                return t45Var;
            case 11:
                h01 h01Var8 = (h01) obj;
                h01Var8.getClass();
                h01.Q(h01Var8, ro.a, 0L, 0L, 0.0f, null, 0, 126);
                return t45Var;
            case w17.c /* 12 */:
                float floatValue2 = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue2, 3150.0f, 3550.0f))) * nz5.d(nz5.i(floatValue2, 1780.0f, 2250.0f)));
            case 13:
                float floatValue3 = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue3, 2800.0f, 3200.0f))) * nz5.d(nz5.i(floatValue3, 520.0f, 980.0f)));
            case 14:
                float floatValue4 = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue4, 3300.0f, 3650.0f))) * nz5.d(nz5.i(floatValue4, 950.0f, 1300.0f)));
            case ho4.e /* 15 */:
                h01 h01Var9 = (h01) obj;
                h01Var9.getClass();
                h01.Q(h01Var9, b80.b, 0L, 0L, 0.0f, null, 0, 126);
                return t45Var;
            case 16:
                m20 m20Var = (m20) obj;
                m20Var.getClass();
                float intBitsToFloat6 = Float.intBitsToFloat((int) (m20Var.o.d() >> 32)) / 402.0f;
                return m20Var.a(new wt0(intBitsToFloat6, new to4(intBitsToFloat6 * 2.0f, 0.0f, 0, 0, 30), b2));
            case 17:
                float floatValue5 = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue5, 2700.0f, 3050.0f))) * nz5.g(nz5.i(floatValue5, 760.0f, 1150.0f)));
            case 18:
                float floatValue6 = ((Float) obj).floatValue();
                return Float.valueOf(1.0f - ((1.0f - nz5.d(nz5.i(floatValue6, 3450.0f, 3750.0f))) * nz5.d(nz5.i(floatValue6, 2250.0f, 2600.0f))));
            case 19:
                h01 h01Var10 = (h01) obj;
                h01Var10.getClass();
                h01.a0(h01Var10, ro.e, 0.0f, 0L, 0.0f, null, 126);
                return t45Var;
            case 20:
                return Boolean.valueOf(((Integer) obj).intValue() == 5);
            case 21:
                h01 h01Var11 = (h01) obj;
                h01Var11.getClass();
                float intBitsToFloat7 = Float.intBitsToFloat((int) (h01Var11.d() >> 32)) / 402.0f;
                float intBitsToFloat8 = (Float.intBitsToFloat((int) (h01Var11.d() >> 32)) - (150.0f * intBitsToFloat7)) / 2.0f;
                float f5 = 18.5f * intBitsToFloat7;
                h01.J(h01Var11, b80.b, (Float.floatToRawIntBits(intBitsToFloat8) << 32) | (Float.floatToRawIntBits(intBitsToFloat7 * 11.0f) & 4294967295L), (Float.floatToRawIntBits(r2) << 32) | (Float.floatToRawIntBits(37.0f * intBitsToFloat7) & 4294967295L), (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L), null, 240);
                h01.a0(h01Var11, ro.e, 5.0f * intBitsToFloat7, (Float.floatToRawIntBits((20.0f * intBitsToFloat7) + intBitsToFloat8) << 32) | (Float.floatToRawIntBits(intBitsToFloat7 * 29.5f) & 4294967295L), 0.0f, null, 120);
                return t45Var;
            case 22:
                float floatValue7 = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue7, 2700.0f, 3150.0f))) * nz5.d(nz5.i(floatValue7, 560.0f, 1350.0f)));
            case 23:
                return Boolean.valueOf(((Integer) obj).intValue() < 8);
            case 24:
                return new qc3((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits((1.0f - nz5.h(((Float) obj).floatValue(), 300.0f, 1250.0f, 2800.0f, 3300.0f)) * 240.0f) & 4294967295L));
            case 25:
                m20 m20Var2 = (m20) obj;
                m20Var2.getClass();
                float intBitsToFloat9 = Float.intBitsToFloat((int) (m20Var2.o.d() >> 32)) / 402.0f;
                ha a = ka.a();
                ha a2 = ka.a();
                float[] fArr = eu0.F;
                a.h(0.0f, fArr[1] * intBitsToFloat9);
                a2.h(0.0f, fArr[1] * intBitsToFloat9);
                for (int i = 2; i < fArr.length; i += 2) {
                    int i2 = i + 1;
                    a.g(fArr[i] * intBitsToFloat9, fArr[i2] * intBitsToFloat9);
                    a2.g(fArr[i] * intBitsToFloat9, fArr[i2] * intBitsToFloat9);
                }
                a2.g(Float.intBitsToFloat((int) (m20Var2.o.d() >> 32)), Float.intBitsToFloat((int) (m20Var2.o.d() & 4294967295L)));
                a2.g(0.0f, Float.intBitsToFloat((int) (m20Var2.o.d() & 4294967295L)));
                a2.d();
                return m20Var2.a(new ne(a2, o63.u(eu0.G, 128.0f * intBitsToFloat9, Float.intBitsToFloat((int) (m20Var2.o.d() & 4294967295L)) * 0.7f, 8), a, new to4(intBitsToFloat9 * 3.0f, 0.0f, 1, 1, 18), (byte) 6));
            case 26:
                h01 h01Var12 = (h01) obj;
                h01Var12.getClass();
                h01.Q(h01Var12, b80.b(0.35f, b80.b), 0L, 0L, 0.0f, null, 0, 126);
                return t45Var;
            case 27:
                float floatValue8 = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue8, 2900.0f, 3300.0f))) * nz5.d(nz5.i(floatValue8, 850.0f, 1550.0f)));
            case 28:
                float floatValue9 = ((Float) obj).floatValue();
                return Float.valueOf((1.0f - nz5.d(nz5.i(floatValue9, 3300.0f, 3700.0f))) * nz5.d(nz5.i(floatValue9, 1900.0f, 2350.0f)));
            default:
                h01 h01Var13 = (h01) obj;
                h01Var13.getClass();
                h01.Q(h01Var13, b80.b, 0L, 0L, 0.0f, null, 0, 126);
                return t45Var;
        }
    }
}
