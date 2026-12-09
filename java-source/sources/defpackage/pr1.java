package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pr1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ pr1(zb3 zb3Var, boolean z, x33 x33Var, boolean z2, int i) {
        this.r = zb3Var;
        this.p = z;
        this.s = x33Var;
        this.q = z2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.s;
        Object obj4 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                int Z = e44.Z(1);
                ps1.D((zb3) obj4, this.p, (x33) obj3, this.q, (ih1) obj, Z);
                break;
            default:
                pg1 pg1Var = (pg1) obj4;
                iq3 iq3Var = (iq3) obj3;
                p12 p12Var = (p12) obj;
                vy3 vy3Var = (vy3) obj2;
                p12Var.getClass();
                vy3Var.getClass();
                if (!this.p) {
                    pg1Var.f(p12Var, vy3Var);
                }
                if (!this.q) {
                    iq3Var.a(new dm3(p12Var, vy3Var));
                    break;
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ pr1(boolean z, pg1 pg1Var, boolean z2, iq3 iq3Var) {
        this.p = z;
        this.r = pg1Var;
        this.q = z2;
        this.s = iq3Var;
    }
}
