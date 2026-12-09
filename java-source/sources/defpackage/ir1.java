package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ir1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;

    public /* synthetic */ ir1(String str, byte b) {
        this.o = b;
        this.p = str;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        String str = this.p;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    List K = ko4.K(str, new char[]{':'}, 6);
                    String str2 = (String) v70.v0(K);
                    String str3 = (String) v70.C0(K);
                    c81 c81Var = th4.c;
                    y80 a = w80.a(new np(-6.0f, false, new jp(false)), g70.C, ih1Var, 48);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, c81Var);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(gl2.g0);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    ih1Var.d0(-1357390322);
                    for (String str4 : w70.R(str2, str3)) {
                        iw4 iw4Var = uo.a;
                        qe1 qe1Var = qe1.v;
                        long j = ps1.z;
                        nv4.b(str4, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(iw4Var, 0L, j, qe1Var, null, 0L, null, j, null, 0, 16646137), ih1Var, 0, 0, 131070);
                    }
                    ih1Var.q(false);
                    ih1Var.q(true);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    vl1.c(ho4.d(2131755540, ih1Var2), null, ho4.d(2131755539, ih1Var2), null, false, null, 0L, null, null, ih1Var2, 0, 506);
                    String str5 = this.p;
                    if (str5 == null) {
                        ih1Var2.d0(-1160752227);
                        ih1Var2.q(false);
                        break;
                    } else {
                        ih1Var2.d0(-1160752226);
                        vl1.c(ho4.d(2131755541, ih1Var2), kp0.V(d53.a, "aboutVersion"), str5, null, false, null, 0L, null, null, ih1Var2, 48, 504);
                        ih1Var2.q(false);
                        break;
                    }
                } else {
                    ih1Var2.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                ej6.a(str, (ih1) obj, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                mj.f(str, (ih1) obj, e44.Z(1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                nm3.b(str, (ih1) obj, e44.Z(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                q07.b(str, (ih1) obj, e44.Z(1));
                break;
            case 6:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    if (str == null) {
                        ih1Var3.d0(-1205698473);
                        o26.c(0, ih1Var3);
                    } else {
                        ih1Var3.d0(1278058769);
                    }
                    ih1Var3.q(false);
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                xf6.i(str, (ih1) obj, e44.Z(1));
                break;
            default:
                ((Integer) obj2).getClass();
                xc5.e(str, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ir1(String str, int i, byte b) {
        this.o = b;
        this.p = str;
    }
}
