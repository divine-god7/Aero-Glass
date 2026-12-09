package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v15 {
    public final n35 a;
    public final tm3 b = ux5.x(null);
    public final /* synthetic */ a25 c;

    public v15(a25 a25Var, n35 n35Var, String str) {
        this.c = a25Var;
        this.a = n35Var;
    }

    public final u15 a(bg1 bg1Var, Object obj, lg lgVar, bg1 bg1Var2) {
        u15 b = b();
        a25 a25Var = this.c;
        if (b == null) {
            Object k = bg1Var2.k(a25Var.c());
            Object k2 = bg1Var2.k(a25Var.c());
            n35 n35Var = this.a;
            lg lgVar2 = (lg) n35Var.a.k(k2);
            lgVar2.d();
            y15 y15Var = new y15(a25Var, k, lgVar2, n35Var);
            b = new u15(this, y15Var, bg1Var, bg1Var2);
            this.b.setValue(b);
            a25Var.j.add(y15Var);
        }
        b.q = bg1Var2;
        b.p = bg1Var;
        b.b(a25Var.f(), obj, lgVar);
        return b;
    }

    public final u15 b() {
        return (u15) this.b.getValue();
    }

    public final void c() {
        u15 b = b();
        if (b != null) {
            y15 y15Var = b.o;
            bg1 bg1Var = b.q;
            a25 a25Var = this.c;
            y15Var.l(bg1Var.k(a25Var.f().b()), b.q.k(a25Var.f().d()), (j81) b.p.k(a25Var.f()));
        }
    }
}
