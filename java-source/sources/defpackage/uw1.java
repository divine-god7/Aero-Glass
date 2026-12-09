package defpackage;

import android.content.Intent;
import android.net.Uri;
import java.util.Set;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class uw1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ uw1(w83 w83Var, byte b) {
        this.o = b;
        this.p = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        boolean z = true;
        t45 t45Var = t45.a;
        w83 w83Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                w83Var.setValue(bool);
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                w83Var.setValue(bool2);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                d20 d20Var = (d20) obj;
                d20Var.getClass();
                w83Var.setValue(new no3(d20Var));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    w83Var.setValue(uri);
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                kf2 kf2Var = (kf2) obj;
                kf2Var.getClass();
                u61 u61Var = (u61) w83Var.getValue();
                w83Var.setValue(new u61((u61Var != null ? u61Var.b : 0L) + 1, kf2Var));
                break;
            case 5:
                w83Var.setValue((pg1) obj);
                break;
            case 6:
                Intent intent = (Intent) obj;
                WeakHashMap weakHashMap = nb2.a;
                intent.getClass();
                int intExtra = intent.getIntExtra("level", -1);
                int i = 100;
                int intExtra2 = intent.getIntExtra("scale", 100);
                int intExtra3 = intent.getIntExtra("status", 1);
                if (intExtra >= 0 && intExtra2 > 0) {
                    i = b33.y((intExtra * 100) / intExtra2, 0, 100);
                }
                if (intExtra3 != 2 && intExtra3 != 5) {
                    z = false;
                }
                w83Var.setValue(new cy(i, z));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                w83Var.setValue(cz2.a((cz2) w83Var.getValue(), null, 0.0f, null, 0.0f, false, b33.x(((Float) obj).floatValue(), 1.0f, 4.1f), null, null, null, null, 991));
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                sz2 sz2Var = (sz2) obj;
                sz2Var.getClass();
                w83Var.setValue(cz2.a((cz2) w83Var.getValue(), null, 0.0f, null, 0.0f, false, 0.0f, v70.E0(((cz2) w83Var.getValue()).g, sz2Var), null, null, ld4.N(sz2Var, ((cz2) w83Var.getValue()).j), 1471));
                break;
            case 9:
                vy3 vy3Var = (vy3) obj;
                vy3Var.getClass();
                w83Var.setValue(vy3Var);
                break;
            case 10:
                cz2 cz2Var = (cz2) obj;
                cz2Var.getClass();
                w83Var.setValue(cz2Var);
                break;
            case 11:
                cz2 cz2Var2 = (cz2) obj;
                cz2Var2.getClass();
                w83Var.setValue(cz2Var2);
                break;
            case w17.c /* 12 */:
                ok2 ok2Var = (ok2) obj;
                ge.p(ok2Var, ok2Var, true, w83Var);
                break;
            case 13:
                w83Var.setValue(new l21(((Boolean) obj).booleanValue()));
                break;
            case 14:
                sz2 sz2Var2 = (sz2) obj;
                sz2Var2.getClass();
                cz2 cz2Var3 = (cz2) w83Var.getValue();
                Set set = cz2Var3.j;
                if (cz2Var3.g.contains(sz2Var2)) {
                    if (set.contains(sz2Var2)) {
                        cz2Var3 = cz2.a(cz2Var3, null, 0.0f, null, 0.0f, false, 0.0f, null, null, null, ld4.N(sz2Var2, set), 1535);
                    } else if (cz2Var3.c() < 4) {
                        cz2Var3 = cz2.a(cz2Var3, null, 0.0f, null, 0.0f, false, 0.0f, null, null, null, ld4.P(sz2Var2, set), 1535);
                    }
                }
                w83Var.setValue(cz2Var3);
                break;
            case ho4.e /* 15 */:
                lm4 lm4Var = sx2.a;
                ((zf1) w83Var.getValue()).a();
                break;
            case 16:
                lm4 lm4Var2 = sx2.a;
                w83Var.setValue(null);
                break;
            case 17:
                iw4 iw4Var = bz2.a;
                ((zf1) w83Var.getValue()).a();
                break;
            case 18:
                iw4 iw4Var2 = bz2.a;
                ((zf1) w83Var.getValue()).a();
                break;
            case 19:
                iw4 iw4Var3 = bz2.a;
                ((zf1) w83Var.getValue()).a();
                break;
            case 20:
                ok2 ok2Var2 = (ok2) obj;
                ok2Var2.getClass();
                w83Var.setValue(new qc3(ok2Var2.j(0L)));
                break;
            case 21:
                bv4 bv4Var = (bv4) obj;
                bv4Var.getClass();
                w83Var.setValue(bv4Var);
                break;
            case 22:
                w83Var.setValue((ok2) obj);
                break;
            case 23:
                Float f = (Float) obj;
                f.getClass();
                break;
            case 24:
                ok2 ok2Var3 = (ok2) obj;
                ge.p(ok2Var3, ok2Var3, true, w83Var);
                break;
            case 25:
                i60 i60Var = (i60) obj;
                i60Var.getClass();
                w83Var.setValue(i60Var);
                break;
            case 26:
                i60 i60Var2 = (i60) obj;
                i60Var2.getClass();
                w83Var.setValue(i60Var2);
                break;
            case 27:
                i60 i60Var3 = (i60) obj;
                i60Var3.getClass();
                w83Var.setValue(i60Var3);
                break;
            case 28:
                i60 i60Var4 = (i60) obj;
                i60Var4.getClass();
                w83Var.setValue(i60Var4);
                break;
            default:
                Integer num = (Integer) obj;
                num.getClass();
                w83Var.setValue(num);
                break;
        }
        return t45Var;
    }
}
