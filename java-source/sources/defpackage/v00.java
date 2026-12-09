package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v00 extends bw {
    public x30 a;
    public bg1 b;

    public v00(bg1 bg1Var, x30 x30Var) {
        this.a = x30Var;
        this.b = bg1Var;
    }

    @Override // defpackage.bw
    public final void a() {
        this.b = null;
        this.a = null;
    }

    @Override // defpackage.bw
    public final void b(Throwable th) {
        x30 x30Var = this.a;
        if (x30Var != null) {
            x30Var.h(u42.n(th));
        }
    }
}
