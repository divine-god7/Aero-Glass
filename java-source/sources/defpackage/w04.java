package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class w04 implements zq2 {
    public final /* synthetic */ qq2 o;
    public final /* synthetic */ ez3 p;
    public final /* synthetic */ ai0 q;
    public final /* synthetic */ qq2 r;
    public final /* synthetic */ x30 s;
    public final /* synthetic */ m93 t;
    public final /* synthetic */ pg1 u;

    public w04(qq2 qq2Var, ez3 ez3Var, ai0 ai0Var, qq2 qq2Var2, x30 x30Var, m93 m93Var, pg1 pg1Var) {
        this.o = qq2Var;
        this.p = ez3Var;
        this.q = ai0Var;
        this.r = qq2Var2;
        this.s = x30Var;
        this.t = m93Var;
        this.u = pg1Var;
    }

    @Override // defpackage.zq2
    public final void l(br2 br2Var, qq2 qq2Var) {
        qq2 qq2Var2 = this.o;
        ez3 ez3Var = this.p;
        if (qq2Var == qq2Var2) {
            ez3Var.o = kp0.M(this.q, null, new cn0(this.t, this.u, (ne0) null), 3);
            return;
        }
        if (qq2Var == this.r) {
            yb2 yb2Var = (yb2) ez3Var.o;
            if (yb2Var != null) {
                yb2Var.e(null);
            }
            ez3Var.o = null;
        }
        if (qq2Var == qq2.ON_DESTROY) {
            this.s.h(t45.a);
        }
    }
}
