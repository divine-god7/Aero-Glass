package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class os4 extends ks4 {
    public final Runnable q;

    public os4(Runnable runnable, long j, boolean z) {
        super(z, j);
        this.q = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.q;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(kp0.G(runnable));
        sb.append(", ");
        sb.append(this.o);
        sb.append(", ");
        sb.append(this.p ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
