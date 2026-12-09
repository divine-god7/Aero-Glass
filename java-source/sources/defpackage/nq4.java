package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class nq4 implements i54 {
    public final kf1 o;
    public final String p;
    public boolean q;

    public nq4(kf1 kf1Var, String str) {
        this.o = kf1Var;
        this.p = str;
    }

    public final void b() {
        if (this.q) {
            or4.g0(21, "statement is closed");
            throw null;
        }
    }

    @Override // defpackage.i54
    public void d() {
        b();
    }

    @Override // defpackage.i54
    public void reset() {
        b();
    }
}
