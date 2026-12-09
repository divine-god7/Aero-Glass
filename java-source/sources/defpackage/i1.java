package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i1 extends rq4 implements pg1 {
    public boolean s;
    public /* synthetic */ long t;
    public final /* synthetic */ p84 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(p84 p84Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = p84Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        long j = ((qc3) obj).a;
        i1 i1Var = new i1(this.u, (ne0) obj2);
        i1Var.t = j;
        return i1Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        i1 i1Var = new i1(this.u, ne0Var);
        i1Var.t = ((qc3) obj).a;
        return i1Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (z) {
            if (z) {
                u42.R(obj);
                return obj;
            }
            kp.w("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        u42.R(obj);
        long j = this.t;
        this.s = true;
        Object b = k84.b(this.u.f0, j, this);
        bi0 bi0Var = bi0.o;
        return b == bi0Var ? bi0Var : b;
    }
}
