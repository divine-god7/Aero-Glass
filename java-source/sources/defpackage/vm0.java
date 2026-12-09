package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vm0 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ vm0(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                break;
            case 1:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                break;
            case 5:
                float floatValue = ((Float) obj).floatValue();
                break;
            case 6:
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                int intValue = ((Integer) obj).intValue();
                if (intValue != 0 && intValue != 5) {
                    r6 = false;
                }
                break;
            case 9:
                int intValue2 = ((Integer) obj).intValue();
                if (intValue2 != 0 && intValue2 != 1 && intValue2 != 4 && intValue2 != 5) {
                    r6 = false;
                }
                break;
            case 10:
                float floatValue2 = ((Float) obj).floatValue();
                break;
            case 11:
                break;
            case w17.c /* 12 */:
                break;
            case 13:
                break;
            case 14:
                break;
            case ho4.e /* 15 */:
                break;
            case 16:
                break;
            case 17:
                float floatValue3 = ((Float) obj).floatValue();
                break;
            case 18:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                h01.Q(h01Var, b80.b, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 19:
                float floatValue4 = ((Float) obj).floatValue();
                break;
            case 20:
                ((Float) obj).getClass();
                break;
            case 21:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                h01.G(h01Var2, o63.t(new dm3[]{new dm3(Float.valueOf(0.0f), new b80(ns0.x)), new dm3(Float.valueOf(1.0f), new b80(b80.k))}, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var2.d() >> 32)) / 2.0f) << 32) | (4294967295L & Float.floatToRawIntBits(0.0f)), Float.intBitsToFloat((int) (h01Var2.d() >> 32)), 8), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 22:
                float floatValue5 = ((Float) obj).floatValue();
                break;
            case 23:
                break;
            case 24:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                h01.Q(h01Var3, ns0.v, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 25:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var4.d() >> 32)) / 341.5f;
                for (int i = 0; i < 2; i++) {
                    float f = i;
                    float f2 = (52.0f * f) + 30.0f;
                    mt0.p(h01Var4, 150.0f, f2, 4.0f, 34.0f, intBitsToFloat, ((b80) ns0.u.get(i)).a);
                    long j = b80.d;
                    mt0.p(h01Var4, 162.0f, f2 + 2.0f, 140.0f - (f * 30.0f), 9.0f, intBitsToFloat, j);
                    mt0.p(h01Var4, 162.0f, ((f2 + 34.0f) - 9.0f) + 2.0f, 77.0f, 7.0f, intBitsToFloat, b80.b(0.6f, j));
                }
                break;
            case 26:
                h01 h01Var5 = (h01) obj;
                h01Var5.getClass();
                float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var5.d() >> 32)) / 341.5f;
                int i2 = 0;
                while (i2 < 4) {
                    mt0.p(h01Var5, (i2 * 44.0f) + 160.0f, 102.0f, 26.0f, 9.0f, intBitsToFloat2, ns0.w);
                    h01.a0(h01Var5, i2 == 0 ? b80.d : b80.b(0.6f, b80.d), intBitsToFloat2 * 6.0f, (Float.floatToRawIntBits((r11 + 13.0f) * intBitsToFloat2) << 32) | (Float.floatToRawIntBits(132.0f * intBitsToFloat2) & 4294967295L), 0.0f, null, 120);
                    i2++;
                }
                break;
            case 27:
                h01 h01Var6 = (h01) obj;
                h01Var6.getClass();
                float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var6.d() >> 32)) / 402.0f;
                for (int i3 = 0; i3 < 3; i3++) {
                    int i4 = et0.a[i3];
                    float f3 = (402.0f - (((i4 - 1) * 6.0f) + (i4 * 34.0f))) / 2.0f;
                    for (int i5 = 0; i5 < i4; i5++) {
                        float f4 = intBitsToFloat3 * 6.0f;
                        h01.J(h01Var6, et0.e, (Float.floatToRawIntBits(ru3.z(i5, 40.0f, f3, intBitsToFloat3)) << 32) | (Float.floatToRawIntBits(ru3.z(i3, 54.0f, 10.0f, intBitsToFloat3)) & 4294967295L), (Float.floatToRawIntBits(34.0f * intBitsToFloat3) << 32) | (Float.floatToRawIntBits(intBitsToFloat3 * 44.0f) & 4294967295L), (Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L), null, 240);
                    }
                }
                long j2 = et0.f;
                float f5 = 4.0f * intBitsToFloat3;
                float f6 = 118.0f * intBitsToFloat3;
                float f7 = 45.9f * intBitsToFloat3;
                float f8 = 44.0f * intBitsToFloat3;
                float f9 = 6.0f * intBitsToFloat3;
                h01.J(h01Var6, j2, (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L), null, 240);
                h01.J(h01Var6, j2, (Float.floatToRawIntBits(352.1f * intBitsToFloat3) << 32) | (Float.floatToRawIntBits(f6) & 4294967295L), (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L), null, 240);
                float f10 = 172.0f * intBitsToFloat3;
                long floatToRawIntBits = (Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
                float f11 = 74.0f * intBitsToFloat3;
                h01.J(h01Var6, j2, floatToRawIntBits, (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L), null, 240);
                h01.J(h01Var6, et0.e, (Float.floatToRawIntBits(84.0f * intBitsToFloat3) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L), (Float.floatToRawIntBits(234.0f * intBitsToFloat3) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L), null, 240);
                h01.J(h01Var6, j2, (Float.floatToRawIntBits(324.0f * intBitsToFloat3) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L), (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L), (Float.floatToRawIntBits(f9) << 32) | (Float.floatToRawIntBits(f9) & 4294967295L), null, 240);
                break;
            case 28:
                h01 h01Var7 = (h01) obj;
                h01Var7.getClass();
                float intBitsToFloat4 = Float.intBitsToFloat((int) (h01Var7.d() >> 32)) / 166.0f;
                int i6 = 0;
                while (i6 < 2) {
                    float f12 = (i6 * 22.0f) + 98.0f;
                    mt0.p(h01Var7, 18.0f, f12, 4.0f, 9.0f, intBitsToFloat4, i6 == 0 ? ro.k : ro.a);
                    mt0.p(h01Var7, 26.0f, f12, 96.0f, 9.0f, intBitsToFloat4, b80.d);
                    i6++;
                }
                break;
            default:
                h01 h01Var8 = (h01) obj;
                h01Var8.getClass();
                float intBitsToFloat5 = Float.intBitsToFloat((int) (h01Var8.d() >> 32)) / 166.0f;
                to4 to4Var = new to4(intBitsToFloat5 * 12.0f, 0.0f, 1, 0, 26);
                float f13 = 59.0f * intBitsToFloat5;
                h01.a0(h01Var8, b80.b(0.25f, b80.d), f13, h01Var8.o0(), 0.0f, to4Var, 104);
                long j3 = ro.c;
                float intBitsToFloat6 = Float.intBitsToFloat((int) (h01Var8.o0() >> 32)) - f13;
                float f14 = f13 * 2.0f;
                h01.u(h01Var8, j3, -90.0f, 273.6f, false, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var8.o0() & 4294967295L)) - f13) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat6) << 32), (Float.floatToRawIntBits(f14) << 32) | (Float.floatToRawIntBits(f14) & 4294967295L), to4Var, 832);
                break;
        }
        return t45Var;
    }
}
