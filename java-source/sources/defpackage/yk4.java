package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yk4 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ nu p;
    public final /* synthetic */ af1 q;
    public final /* synthetic */ w83 r;

    public /* synthetic */ yk4(nu nuVar, af1 af1Var, w83 w83Var, byte b) {
        this.o = b;
        this.p = nuVar;
        this.q = af1Var;
        this.r = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.r;
        af1 af1Var = this.q;
        nu nuVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((pg1) nuVar.k).f(af1Var, (vy3) w83Var.getValue());
                break;
            case 1:
                ((pg1) nuVar.l).f(af1Var, (vy3) w83Var.getValue());
                break;
            default:
                ((pg1) nuVar.b).f(af1Var, (vy3) w83Var.getValue());
                break;
        }
        return t45Var;
    }
}
