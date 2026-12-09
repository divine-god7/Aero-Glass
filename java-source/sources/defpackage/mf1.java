package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mf1 extends RuntimeException {
    public final nf1 o;
    public final Throwable p;

    public mf1(nf1 nf1Var, Throwable th) {
        super(th);
        this.o = nf1Var;
        this.p = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.p;
    }
}
