package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class dc2 extends bc2 {
    public final fc2 s;
    public final ec2 t;
    public final g60 u;
    public final Object v;

    public dc2(fc2 fc2Var, ec2 ec2Var, g60 g60Var, Object obj) {
        this.s = fc2Var;
        this.t = ec2Var;
        this.u = g60Var;
        this.v = obj;
    }

    @Override // defpackage.bc2
    public final boolean m() {
        return false;
    }

    @Override // defpackage.bc2
    public final void n(Throwable th) {
        g60 g60Var = this.u;
        g60 a0 = fc2.a0(g60Var);
        fc2 fc2Var = this.s;
        ec2 ec2Var = this.t;
        Object obj = this.v;
        if (a0 == null || !fc2Var.i0(ec2Var, a0, obj)) {
            ec2Var.o.e(new xs2(2), 2);
            g60 a02 = fc2.a0(g60Var);
            if (a02 == null || !fc2Var.i0(ec2Var, a02, obj)) {
                fc2Var.A(fc2Var.M(ec2Var, obj));
            }
        }
    }
}
