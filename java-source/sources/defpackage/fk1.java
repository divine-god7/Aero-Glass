package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fk1 implements qg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ si1 p;
    public final /* synthetic */ bg1 q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ fk1(bg1 bg1Var, bg1 bg1Var2, si1 si1Var, al1 al1Var, wl1 wl1Var, mo1 mo1Var, boolean z) {
        this.s = al1Var;
        this.t = mo1Var;
        this.r = z;
        this.q = bg1Var;
        this.v = wl1Var;
        this.u = bg1Var2;
        this.p = si1Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        g53 a;
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj4 = this.v;
        Object obj5 = this.u;
        Object obj6 = this.t;
        Object obj7 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                al1 al1Var = (al1) obj7;
                mo1 mo1Var = (mo1) obj6;
                wl1 wl1Var = (wl1) obj4;
                bg1 bg1Var = (bg1) obj5;
                z80 z80Var = (z80) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                z80Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(z80Var) ? 4 : 2;
                }
                if (!ih1Var.U(1 & intValue, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    a = z80Var.a(d53.a, true);
                    zk1.b(al1Var, mo1Var, this.r, this.q, wl1Var, bg1Var, this.p, a, ih1Var, 0);
                    break;
                }
            default:
                y4 y4Var = (y4) obj7;
                w83 w83Var = (w83) obj6;
                w83 w83Var2 = (w83) obj5;
                w83 w83Var3 = (w83) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    boolean z = this.r;
                    boolean g = ih1Var2.g(z);
                    bg1 bg1Var2 = this.q;
                    boolean f = g | ih1Var2.f(bg1Var2) | ih1Var2.h(y4Var);
                    Object P = ih1Var2.P();
                    g70 g70Var = yb0.a;
                    if (f || P == g70Var) {
                        lb lbVar = new lb((byte) 6, (Object) bg1Var2, (Object) y4Var, (Object) w83Var2, z);
                        ih1Var2.m0(lbVar);
                        P = lbVar;
                    }
                    bg1 bg1Var3 = (bg1) P;
                    boolean f2 = ih1Var2.f(w83Var);
                    Object P2 = ih1Var2.P();
                    byte b2 = 25;
                    if (f2 || P2 == g70Var) {
                        P2 = new n95(w83Var, b2);
                        ih1Var2.m0(P2);
                    }
                    zf1 zf1Var = (zf1) P2;
                    Object P3 = ih1Var2.P();
                    if (P3 == g70Var) {
                        P3 = new he4(w83Var3, (byte) 25);
                        ih1Var2.m0(P3);
                    }
                    tg5.c(this.p, bg1Var3, zf1Var, null, 0.0f, (bg1) P3, ih1Var2, 196608);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ fk1(si1 si1Var, bg1 bg1Var, boolean z, y4 y4Var, w83 w83Var, w83 w83Var2, w83 w83Var3) {
        this.p = si1Var;
        this.q = bg1Var;
        this.r = z;
        this.s = y4Var;
        this.t = w83Var;
        this.u = w83Var2;
        this.v = w83Var3;
    }
}
