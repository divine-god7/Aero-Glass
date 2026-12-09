package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u15 implements hn4 {
    public final y15 o;
    public bg1 p;
    public bg1 q;
    public final /* synthetic */ v15 r;

    public u15(v15 v15Var, y15 y15Var, bg1 bg1Var, bg1 bg1Var2) {
        this.r = v15Var;
        this.o = y15Var;
        this.p = bg1Var;
        this.q = bg1Var2;
    }

    public final void b(w15 w15Var, Object obj, lg lgVar) {
        Object k = this.q.k(w15Var.d());
        boolean g = this.r.c.g();
        y15 y15Var = this.o;
        if (g) {
            y15Var.l(this.q.k(w15Var.b()), k, (j81) this.p.k(w15Var));
        } else {
            y15Var.m(k, (j81) this.p.k(w15Var), obj, lgVar);
        }
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        b(this.r.c.f(), null, null);
        return this.o.v.getValue();
    }
}
