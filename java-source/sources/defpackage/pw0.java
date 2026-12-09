package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pw0 extends Exception {
    public final Throwable o;

    public pw0(Throwable th, th0 th0Var, rh0 rh0Var) {
        super("Coroutine dispatcher " + th0Var + " threw an exception, context = " + rh0Var, th);
        this.o = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.o;
    }
}
