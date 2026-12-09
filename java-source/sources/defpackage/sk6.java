package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sk6 implements Runnable {
    public final ms4 o;

    public sk6() {
        this.o = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            ms4 ms4Var = this.o;
            if (ms4Var != null) {
                ms4Var.a(e);
            }
        }
    }

    public sk6(ms4 ms4Var) {
        this.o = ms4Var;
    }
}
