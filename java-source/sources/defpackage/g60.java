package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g60 extends bc2 implements f60 {
    public final fc2 s;

    public g60(fc2 fc2Var) {
        this.s = fc2Var;
    }

    @Override // defpackage.f60
    public final boolean c(Throwable th) {
        return l().J(th);
    }

    @Override // defpackage.f60
    public final yb2 getParent() {
        return l();
    }

    @Override // defpackage.bc2
    public final boolean m() {
        return true;
    }

    @Override // defpackage.bc2
    public final void n(Throwable th) {
        this.s.E(l());
    }
}
