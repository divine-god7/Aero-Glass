package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class e51 extends g51 {
    public final x30 q;
    public final /* synthetic */ i51 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e51(i51 i51Var, long j, x30 x30Var) {
        super(j);
        this.r = i51Var;
        this.q = x30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.q.D(this.r);
    }

    @Override // defpackage.g51
    public final String toString() {
        return super.toString() + this.q;
    }
}
