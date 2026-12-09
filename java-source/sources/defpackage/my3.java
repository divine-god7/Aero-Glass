package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class my3 implements x33 {
    public final x33 a;
    public final y4 b;

    public my3(x33 x33Var, y4 y4Var) {
        y4Var.getClass();
        this.a = x33Var;
        this.b = y4Var;
    }

    @Override // defpackage.x33
    public final in4 a() {
        return this.a.a();
    }

    @Override // defpackage.x33
    public final void b() {
        h("repeat");
        this.a.b();
    }

    @Override // defpackage.x33
    public final void c() {
        x33 x33Var = this.a;
        zb3 zb3Var = (zb3) x33Var.f().getValue();
        h((zb3Var == null || !zb3Var.d) ? "play" : "pause");
        x33Var.c();
    }

    @Override // defpackage.x33
    public final AutoCloseable d() {
        return this.a.d();
    }

    @Override // defpackage.x33
    public final void e() {
        h("shuffle");
        this.a.e();
    }

    @Override // defpackage.x33
    public final in4 f() {
        return this.a.f();
    }

    @Override // defpackage.x33
    public final void g(long j) {
        h("seek");
        this.a.g(j);
    }

    public final void h(String str) {
        this.b.a(new c5("widget_action", v23.Z(new dm3("kind", "now_playing"), new dm3("action", str))));
    }

    @Override // defpackage.x33
    public final void next() {
        h("next");
        this.a.next();
    }

    @Override // defpackage.x33
    public final void previous() {
        h("previous");
        this.a.previous();
    }
}
