package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class he4 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ he4(w83 w83Var, byte b) {
        this.o = b;
        this.p = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        vy3 vy3Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                wd4 wd4Var = (wd4) obj;
                wd4Var.getClass();
                w83Var.setValue(v70.G0((List) w83Var.getValue(), wd4Var));
                return t45Var;
            case 1:
                ok2 ok2Var = (ok2) obj;
                ge.p(ok2Var, ok2Var, true, w83Var);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ok2 ok2Var2 = (ok2) obj;
                ge.p(ok2Var2, ok2Var2, true, w83Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ok2 ok2Var3 = (ok2) obj;
                ge.p(ok2Var3, ok2Var3, true, w83Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ok2 ok2Var4 = (ok2) obj;
                ge.p(ok2Var4, ok2Var4, true, w83Var);
                return t45Var;
            case 5:
                ok2 ok2Var5 = (ok2) obj;
                ge.p(ok2Var5, ok2Var5, true, w83Var);
                return t45Var;
            case 6:
                ok2 ok2Var6 = (ok2) obj;
                ge.p(ok2Var6, ok2Var6, true, w83Var);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new iu4(w83Var, (byte) 0);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((bg1) w83Var.getValue()).k((qc3) obj);
                return t45Var;
            case 9:
                vy3 vy3Var2 = (vy3) obj;
                vy3Var2.getClass();
                w83Var.setValue(vy3Var2);
                return t45Var;
            case 10:
                vy3 vy3Var3 = (vy3) obj;
                vy3Var3.getClass();
                w83Var.setValue(vy3Var3);
                return t45Var;
            case 11:
                vy3 vy3Var4 = (vy3) obj;
                vy3Var4.getClass();
                w83Var.setValue(vy3Var4);
                return t45Var;
            case w17.c /* 12 */:
                ok2 ok2Var7 = (ok2) obj;
                ok2Var7.getClass();
                w83Var.setValue(new qc3(ok2Var7.j(0L)));
                return t45Var;
            case 13:
                lm4 lm4Var = s05.a;
                ((zf1) w83Var.getValue()).a();
                return t45Var;
            case 14:
                ok2 ok2Var8 = (ok2) obj;
                ge.p(ok2Var8, ok2Var8, true, w83Var);
                return t45Var;
            case ho4.e /* 15 */:
                ok2 ok2Var9 = (ok2) obj;
                ok2Var9.getClass();
                w83Var.setValue(new qc3(ok2Var9.j(0L)));
                return t45Var;
            case 16:
                ok2 ok2Var10 = (ok2) obj;
                ge.p(ok2Var10, ok2Var10, true, w83Var);
                return t45Var;
            case 17:
                ok2 ok2Var11 = (ok2) obj;
                ok2Var11.getClass();
                w83Var.setValue(new qc3(ok2Var11.j(0L)));
                return t45Var;
            case 18:
                ((bg1) w83Var.getValue()).k((qc3) obj);
                return t45Var;
            case 19:
                ok2 ok2Var12 = (ok2) obj;
                ge.p(ok2Var12, ok2Var12, true, w83Var);
                return t45Var;
            case 20:
                w83Var.setValue((vy3) obj);
                return t45Var;
            case 21:
                i21 i21Var = (i21) obj;
                i21Var.getClass();
                w83Var.setValue(i21Var);
                return t45Var;
            case 22:
                zf1 zf1Var = (zf1) obj;
                zf1Var.getClass();
                w83Var.setValue(zf1Var);
                return t45Var;
            case 23:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(((Boolean) w83Var.getValue()).booleanValue() ? 0.0f : 1.0f);
                return t45Var;
            case 24:
                k61 k61Var = (k61) obj;
                k61Var.getClass();
                vy3 vy3Var5 = k61Var.b;
                return (!k61Var.c || (vy3Var = (vy3) w83Var.getValue()) == null) ? vy3Var5 : vy3Var;
            default:
                vy3 vy3Var6 = (vy3) obj;
                vy3Var6.getClass();
                w83Var.setValue(vy3Var6);
                return t45Var;
        }
    }
}
