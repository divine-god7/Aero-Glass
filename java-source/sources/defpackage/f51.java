package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f51 extends g51 {
    public final Runnable q;

    public f51(long j, Runnable runnable) {
        super(j);
        this.q = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.run();
    }

    @Override // defpackage.g51
    public final String toString() {
        return super.toString() + this.q;
    }
}
