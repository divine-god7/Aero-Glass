package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class aw extends m53 {
    public zv a;
    public q90 b;

    public final boolean equals(Object obj) {
        return obj == this;
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new zv(this);
    }

    public final int hashCode() {
        return 234;
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
    }

    public final Object j(pe0 pe0Var) {
        q90 q90Var = this.b;
        if (q90Var == null) {
            q90Var = o35.b();
            this.b = q90Var;
            zv zvVar = this.a;
            if (zvVar != null && zvVar.B) {
                zvVar.C = nm3.c(zvVar, new m(zvVar, zvVar.D, (byte) 8));
            }
        }
        Object j0 = q90Var.j0(pe0Var);
        return j0 == bi0.o ? j0 : t45.a;
    }
}
