package defpackage;

import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zv1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ g53 q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ zf1 t;

    public /* synthetic */ zv1(d20 d20Var, boolean z, boolean z2, zf1 zf1Var, g53 g53Var, int i) {
        this.o = (byte) 4;
        this.p = d20Var;
        this.r = z;
        this.s = z2;
        this.t = zf1Var;
        this.q = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        byte b2 = 2;
        byte b3 = 1;
        t45 t45Var = t45.a;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                HomeActivity homeActivity = (HomeActivity) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i = HomeActivity.J0;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    g53 f = this.q.f(th4.c);
                    boolean h = ih1Var.h(homeActivity);
                    Object P = ih1Var.P();
                    g70 g70Var = yb0.a;
                    if (h || P == g70Var) {
                        je jeVar = new je(0, homeActivity, HomeActivity.class, "askToBeHome", "askToBeHome()V", 0, (byte) 20);
                        ih1Var.m0(jeVar);
                        P = jeVar;
                    }
                    tc2 tc2Var = (ah1) P;
                    boolean h2 = ih1Var.h(homeActivity);
                    Object P2 = ih1Var.P();
                    if (h2 || P2 == g70Var) {
                        P2 = new xv1(homeActivity, (byte) 6);
                        ih1Var.m0(P2);
                    }
                    zf1 zf1Var = (zf1) P2;
                    zf1 zf1Var2 = (zf1) tc2Var;
                    boolean h3 = ih1Var.h(homeActivity);
                    Object P3 = ih1Var.P();
                    if (h3 || P3 == g70Var) {
                        P3 = new aw1(homeActivity, b2);
                        ih1Var.m0(P3);
                    }
                    xf3.a(zf1Var, f, this.t, zf1Var2, (bg1) P3, zx5.c, d7.I(1851400722, new qi1(homeActivity, b3), ih1Var), zx5.d, this.r, this.s, null, ih1Var, 14352384);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                int i2 = HomeActivity.J0;
                ((HomeActivity) obj3).o(this.q, this.r, this.s, this.t, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                HomeActivity homeActivity2 = (HomeActivity) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                int i3 = HomeActivity.J0;
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    b33.a(g5.a.a(homeActivity2.u()), d7.I(-813731250, new zv1(this.q, homeActivity2, this.t, this.r, this.s), ih1Var2), ih1Var2, 48);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                int i4 = HomeActivity.J0;
                ((HomeActivity) obj3).o(this.q, this.r, this.s, this.t, (ih1) obj, e44.Z(1));
                break;
            default:
                ((Integer) obj2).getClass();
                da5.c((d20) obj3, this.r, this.s, this.t, this.q, (ih1) obj, e44.Z(24577));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ zv1(g53 g53Var, HomeActivity homeActivity, zf1 zf1Var, boolean z, boolean z2) {
        this.o = (byte) 0;
        this.q = g53Var;
        this.p = homeActivity;
        this.t = zf1Var;
        this.r = z;
        this.s = z2;
    }

    public /* synthetic */ zv1(HomeActivity homeActivity, g53 g53Var, zf1 zf1Var, boolean z, boolean z2) {
        this.o = (byte) 2;
        this.p = homeActivity;
        this.q = g53Var;
        this.t = zf1Var;
        this.r = z;
        this.s = z2;
    }

    public /* synthetic */ zv1(HomeActivity homeActivity, g53 g53Var, boolean z, boolean z2, zf1 zf1Var, int i, byte b) {
        this.o = b;
        this.p = homeActivity;
        this.q = g53Var;
        this.r = z;
        this.s = z2;
        this.t = zf1Var;
    }
}
