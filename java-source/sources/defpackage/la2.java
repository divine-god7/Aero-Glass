package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class la2 extends bc2 {
    public static final /* synthetic */ long t = cq.a.objectFieldOffset(la2.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;
    public final ql0 s;

    public la2(ql0 ql0Var) {
        this.s = ql0Var;
    }

    @Override // defpackage.bc2
    public final boolean m() {
        return true;
    }

    @Override // defpackage.bc2
    public final void n(Throwable th) {
        if (cq.a.compareAndSwapInt(this, t, 0, 1)) {
            this.s.k(th);
        }
    }
}
