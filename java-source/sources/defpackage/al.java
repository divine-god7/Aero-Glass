package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class al implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;

    public /* synthetic */ al(zf1 zf1Var, byte b) {
        this.o = b;
        this.p = zf1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        zf1 zf1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(1.0f - b33.x(((Number) zf1Var.a()).floatValue(), 0.0f, 1.0f));
                break;
            case 1:
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.c(1.0f - b33.x(((Number) zf1Var.a()).floatValue(), 0.0f, 1.0f));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zf1Var.a();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                t24Var3.c(((Number) zf1Var.a()).floatValue());
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t24 t24Var4 = (t24) obj;
                t24Var4.getClass();
                t24Var4.c(((Number) zf1Var.a()).floatValue());
                break;
            case 5:
                t24 t24Var5 = (t24) obj;
                t24Var5.getClass();
                t24Var5.c(((Number) zf1Var.a()).floatValue());
                break;
            case 6:
                zf1Var.a();
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                zf1Var.a();
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                t24 t24Var6 = (t24) obj;
                t24Var6.getClass();
                t24Var6.c(0.94f);
                if (zf1Var != null) {
                    t24Var6.i(1);
                    break;
                }
                break;
            case 9:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                if (zf1Var != null) {
                    h01.Q(il2Var, ((b80) zf1Var.a()).a, 0L, 0L, 0.0f, null, 5, 62);
                    break;
                }
                break;
            case 10:
                t24 t24Var7 = (t24) obj;
                t24Var7.getClass();
                float floatValue = ((Number) zf1Var.a()).floatValue();
                t24Var7.p(floatValue);
                t24Var7.q(floatValue);
                t24Var7.c(b33.x(floatValue, 0.0f, 1.0f));
                break;
            case 11:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 26.0f;
                float floatValue2 = ((Number) zf1Var.a()).floatValue();
                for (int i = 0; i < 2; i++) {
                    float f = i;
                    float x = (b33.x(1.0f - Math.abs(f - floatValue2), 0.0f, 1.0f) * 0.6f) + 0.4f;
                    float z = ru3.z(f, 15.0f, 14.5f, intBitsToFloat);
                    float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) / 2.0f;
                    h01.a0(h01Var, b80.b(x, b80.d), 3.5f * intBitsToFloat, (Float.floatToRawIntBits(z) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L), 0.0f, null, 120);
                }
                break;
            case w17.c /* 12 */:
                zf1Var.a();
                break;
            case 13:
                zf1Var.a();
                break;
            case 14:
                zf1Var.a();
                break;
            case ho4.e /* 15 */:
                zf1Var.a();
                break;
            case 16:
                zf1Var.a();
                break;
            case 17:
                ((ld2) obj).getClass();
                zf1Var.a();
                break;
            case 18:
                zf1Var.a();
                break;
            case 19:
                t24 t24Var8 = (t24) obj;
                t24Var8.getClass();
                float b2 = t24Var8.H.b() * 30.0f * (((float) Math.ceil(b33.x(((Number) zf1Var.a()).floatValue(), 0.0f, 1.0f) * 6.0f)) / 6.0f);
                if (Build.VERSION.SDK_INT >= 31 && b2 > 0.0f) {
                    t24Var8.j(new qy(b2, b2, 0));
                    break;
                }
                break;
            case 20:
                zf1Var.a();
                break;
            case 21:
                zf1Var.a();
                break;
            case 22:
                zf1Var.a();
                break;
            case 23:
                zf1Var.a();
                break;
            case 24:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new em(zf1Var, (byte) 8));
                break;
            case 25:
                zf1Var.a();
                break;
            case 26:
                zf1Var.a();
                break;
            case 27:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.j(hb4Var2, 0);
                eb4.c(hb4Var2, null, new em(zf1Var, (byte) 9));
                break;
            case 28:
                zf1Var.a();
                break;
            default:
                t24 t24Var9 = (t24) obj;
                t24Var9.getClass();
                float floatValue3 = ((Number) zf1Var.a()).floatValue();
                t24Var9.c(1.0f - floatValue3);
                float f2 = (floatValue3 * 0.25f) + 1.0f;
                t24Var9.p(f2);
                t24Var9.q(f2);
                break;
        }
        return t45Var;
    }
}
