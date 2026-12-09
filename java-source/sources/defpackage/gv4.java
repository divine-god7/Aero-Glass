package defpackage;

import android.os.Handler;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gv4 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ gv4(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        vv4 a;
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                break;
            case 1:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                qg qgVar = (qg) obj;
                Object obj2 = qgVar.a;
                if ((obj2 instanceof hs2) && (a = ((hs2) obj2).a()) != null && (a.a != null || a.b != null || a.c != null || a.d != null)) {
                    Object obj3 = qgVar.a;
                    obj3.getClass();
                    vv4 a2 = ((hs2) obj3).a();
                    if (a2 == null || (r2 = a2.a) == null) {
                        kk4 kk4Var = new kk4(0L, 0L, (qe1) null, (me1) null, (ne1) null, (pd1) null, (String) null, 0L, (jx) null, (dv4) null, (du2) null, 0L, (yt4) null, (mf4) null, 65535);
                    }
                    break;
                } else {
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((hb4) obj).b(db4.z, t45Var);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                break;
            case 5:
                ((hb4) obj).getClass();
                break;
            case 6:
                ((hb4) obj).getClass();
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.b(hb4Var);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                vy4 vy4Var = (vy4) obj;
                vy4Var.getClass();
                break;
            case 9:
                List list = (List) obj;
                list.getClass();
                break;
            case 10:
                ((gf) obj).getClass();
                break;
            case 11:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.b(hb4Var2);
                break;
            case w17.c /* 12 */:
                ((p12) obj).getClass();
                break;
            case 13:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.i(1);
                break;
            case 14:
                ((Long) obj).getClass();
                break;
            case ho4.e /* 15 */:
                af1 af1Var = (af1) obj;
                af1Var.getClass();
                break;
            case 16:
                ze1 ze1Var = (ze1) obj;
                ze1Var.getClass();
                break;
            case 17:
                xd4 xd4Var = (xd4) obj;
                xd4Var.getClass();
                break;
            case 18:
                dm3 dm3Var = (dm3) obj;
                dm3Var.getClass();
                break;
            case 19:
                bk bkVar = (bk) obj;
                bkVar.getClass();
                break;
            case 20:
                dm3 dm3Var2 = (dm3) obj;
                dm3Var2.getClass();
                break;
            case 21:
                Runnable runnable = (Runnable) obj;
                runnable.getClass();
                ((Handler) t85.b.getValue()).post(runnable);
                break;
            case 22:
                hb4 hb4Var3 = (hb4) obj;
                hb4Var3.getClass();
                ad2[] ad2VarArr = eb4.a;
                hb4Var3.b(db4.p, t45Var);
                break;
            case 23:
                ((hb4) obj).getClass();
                break;
            case 24:
                Byte b3 = (Byte) obj;
                b3.byteValue();
                break;
            case 25:
                bg1 bg1Var = (bg1) obj;
                bg1Var.getClass();
                float intValue = (((Number) bg1Var.k(-1452289)).intValue() - ((Number) bg1Var.k(-14932905)).intValue()) / 255.0f;
                break;
            case 26:
                pb5 pb5Var = (pb5) obj;
                pb5Var.getClass();
                String obj4 = ko4.S(so4.p(so4.p(pb5Var.a, "|", " "), "\n", " ")).toString();
                String str = pb5Var.b;
                if (str == null) {
                    str = "";
                }
                break;
            case 27:
                hb4 hb4Var4 = (hb4) obj;
                hb4Var4.getClass();
                eb4.b(hb4Var4);
                break;
            case 28:
                ((zq3) obj).getClass();
                break;
            default:
                ((hb4) obj).getClass();
                break;
        }
        return t45Var;
    }
}
