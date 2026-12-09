package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d44 implements Runnable {
    public final /* synthetic */ x30 o;
    public final /* synthetic */ c44 p;
    public final /* synthetic */ bn0 q;

    public d44(x30 x30Var, c44 c44Var, bn0 bn0Var) {
        this.o = x30Var;
        this.p = c44Var;
        this.q = bn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x30 x30Var = this.o;
        try {
            u42.N(x30Var.s.x(za6.p), new t4(this.p, x30Var, this.q, null));
        } catch (Throwable th) {
            x30Var.p(th);
        }
    }
}
