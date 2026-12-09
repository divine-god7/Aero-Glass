package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y45 extends th0 {
    public static final y45 q = new y45();

    @Override // defpackage.th0
    public final void F(rh0 rh0Var, Runnable runnable) {
        lq0.r.q.e(runnable, true, false);
    }

    @Override // defpackage.th0
    public final void G(rh0 rh0Var, Runnable runnable) {
        lq0.r.q.e(runnable, true, true);
    }

    @Override // defpackage.th0
    public final th0 I(int i) {
        e44.n(i);
        return i >= ps4.d ? this : super.I(i);
    }

    @Override // defpackage.th0
    public final String toString() {
        return "Dispatchers.IO";
    }
}
