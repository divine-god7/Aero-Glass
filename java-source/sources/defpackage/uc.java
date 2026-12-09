package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class uc implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ uc(w83 w83Var, byte b) {
        this.o = b;
        this.p = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        String localDate;
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                w83Var.setValue((ok2) obj);
                return t45Var;
            case 1:
                String str = (String) obj;
                str.getClass();
                w83Var.setValue(str);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ok2 ok2Var = (ok2) obj;
                ge.p(ok2Var, ok2Var, true, w83Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ok2 ok2Var2 = (ok2) obj;
                ge.p(ok2Var2, ok2Var2, true, w83Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ok2 ok2Var3 = (ok2) obj;
                ge.p(ok2Var3, ok2Var3, true, w83Var);
                return t45Var;
            case 5:
                ok2 ok2Var4 = (ok2) obj;
                ge.p(ok2Var4, ok2Var4, true, w83Var);
                return t45Var;
            case 6:
                ok2 ok2Var5 = (ok2) obj;
                ge.p(ok2Var5, ok2Var5, true, w83Var);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ok2 ok2Var6 = (ok2) obj;
                ge.p(ok2Var6, ok2Var6, true, w83Var);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                w83Var.setValue((ok2) obj);
                return t45Var;
            case 9:
                at4 at4Var = (at4) obj;
                w83Var.setValue(at4Var.c ? at4Var.b : at4Var.a);
                return t45Var;
            case 10:
                List list = (List) obj;
                if (w83Var != null) {
                    w83Var.setValue(list);
                }
                return t45Var;
            case 11:
                String str2 = (String) obj;
                str2.getClass();
                w83Var.setValue(str2);
                return t45Var;
            case w17.c /* 12 */:
                ((bg1) w83Var.getValue()).k(Float.valueOf(b33.x(((Float) obj).floatValue(), 0.0f, 1.0f)));
                break;
            case 13:
                ok2 ok2Var7 = (ok2) obj;
                ok2Var7.getClass();
                w83Var.setValue(ok2Var7);
                return t45Var;
            case 14:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                w83Var.setValue(bool);
                return t45Var;
            case ho4.e /* 15 */:
                String str3 = (String) obj;
                str3.getClass();
                w83Var.setValue(str3);
                return t45Var;
            case 16:
                ok2 ok2Var8 = (ok2) obj;
                ge.p(ok2Var8, ok2Var8, true, w83Var);
                return t45Var;
            case 17:
                ok2 ok2Var9 = (ok2) obj;
                ok2Var9.getClass();
                w83Var.setValue(new qc3(ok2Var9.j(0L)));
                return t45Var;
            case 18:
                ((bg1) w83Var.getValue()).k(Float.valueOf(b33.x(((Float) obj).floatValue(), 0.0f, 1.0f)));
                break;
            case 19:
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                w83Var.setValue(bool2);
                return t45Var;
            case 20:
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                w83Var.setValue(bool3);
                return t45Var;
            case 21:
                ((bg1) w83Var.getValue()).k(w85.p);
                return t45Var;
            case 22:
                c04 c04Var = (c04) obj;
                c04Var.getClass();
                w83Var.setValue(v70.A0(c04Var.a, "\n", null, null, new zd3((byte) 21), 30));
                return t45Var;
            case 23:
                jd5 jd5Var = (jd5) obj;
                jd5Var.getClass();
                w83Var.setValue(v70.A0(jd5Var.a, "\n", null, null, new hc5((byte) 5), 30));
                return t45Var;
            case 24:
                String str4 = (String) obj;
                str4.getClass();
                w83Var.setValue(str4);
                return t45Var;
            case 25:
                String str5 = (String) obj;
                str5.getClass();
                w83Var.setValue(str5);
                return t45Var;
            case 26:
                hi0 hi0Var = (hi0) obj;
                hi0Var.getClass();
                LocalTime localTime = hi0Var.c;
                LocalDate localDate2 = hi0Var.a;
                if (localTime != null) {
                    localDate = localDate2 + "T" + localTime;
                } else {
                    localDate = localDate2.toString();
                    localDate.getClass();
                }
                w83Var.setValue(localDate + "|" + hi0Var.b);
                return t45Var;
            case 27:
                ob5 ob5Var = (ob5) obj;
                ob5Var.getClass();
                w83Var.setValue(v70.A0(ob5Var.a, "\n", null, null, new gv4((byte) 26), 30));
                return t45Var;
            case 28:
                ok2 ok2Var10 = (ok2) obj;
                ge.p(ok2Var10, ok2Var10, true, w83Var);
                return t45Var;
            default:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                w83Var.setValue(bool4);
                return t45Var;
        }
        return Boolean.TRUE;
    }
}
