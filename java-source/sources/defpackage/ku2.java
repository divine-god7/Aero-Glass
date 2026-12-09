package defpackage;

import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ku2 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ ku2(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((Float) obj).getClass();
                break;
            case 1:
                ((sz2) obj).getClass();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Boolean) obj).getClass();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((sz2) obj).getClass();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                jn1.b(h01Var, (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var.d() >> 32)) - h01Var.D(17.0f)) - r1) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var.d() & 4294967295L)) - h01Var.D(17.0f)) - r1) & 4294967295L), h01Var.D(1.0f) + h01Var.D(16.0f), h01Var.D(12.0f));
                break;
            case 5:
                h01 h01Var2 = (h01) obj;
                h01Var2.getClass();
                h01.a0(h01Var2, ou2.a, 0.0f, 0L, 0.0f, null, 126);
                break;
            case 6:
                h01 h01Var3 = (h01) obj;
                h01Var3.getClass();
                float D = h01Var3.D(3.0f);
                h01.a0(h01Var3, b80.b(0.25f, b80.d), (h01Var3.D(10.0f) + (rh4.b(h01Var3.d()) / 2.0f)) - (D / 2.0f), 0L, 0.0f, new to4(D, 0.0f, 0, 0, 30), 108);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                h01 h01Var4 = (h01) obj;
                h01Var4.getClass();
                h01.Q(h01Var4, b80.d, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((ju2) obj).getClass();
                break;
            case 9:
                ((cv2) obj).getClass();
                break;
            case 10:
                ((cv2) obj).getClass();
                break;
            case 11:
                ((Long) obj).getClass();
                break;
            case w17.c /* 12 */:
                sz2 sz2Var = (sz2) obj;
                sz2Var.getClass();
                String lowerCase = sz2Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                break;
            case 13:
                h01 h01Var5 = (h01) obj;
                h01Var5.getClass();
                h01.Q(h01Var5, b80.b, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 14:
                h01 h01Var6 = (h01) obj;
                h01Var6.getClass();
                h01.Q(h01Var6, b80.b(0.18f, b80.d), 0L, 0L, 0.0f, null, 0, 126);
                break;
            case ho4.e /* 15 */:
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                h01.a0(il2Var, b80.d, 0.0f, 0L, 0.0f, null, 126);
                break;
            case 16:
                h01 h01Var7 = (h01) obj;
                h01Var7.getClass();
                h01.Q(h01Var7, b80.b, 0L, 0L, 0.0f, null, 0, 126);
                break;
            case 17:
                sz2 sz2Var2 = (sz2) obj;
                sz2Var2.getClass();
                break;
            case 18:
                sz2 sz2Var3 = (sz2) obj;
                sz2Var3.getClass();
                break;
            case 19:
                dm3 dm3Var = (dm3) obj;
                dm3Var.getClass();
                break;
            case 20:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.i(1);
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                break;
            case 24:
                ((Long) obj).getClass();
                break;
            case 25:
                hm3 hm3Var = (hm3) obj;
                break;
            case 26:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                Object value = entry2.getValue();
                break;
            case 27:
                ((Long) obj).getClass();
                break;
            case 28:
                ((hb4) obj).getClass();
                break;
            default:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.b(hb4Var);
                break;
        }
        return t45Var;
    }
}
