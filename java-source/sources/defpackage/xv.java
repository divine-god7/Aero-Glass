package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xv implements t30 {
    public final wv[] o;

    public xv(wv[] wvVarArr) {
        this.o = wvVarArr;
    }

    public final void a() {
        for (wv wvVar : this.o) {
            gx0 gx0Var = wvVar.t;
            if (gx0Var == null) {
                x92.g0("handle");
                throw null;
            }
            gx0Var.a();
        }
    }

    @Override // defpackage.t30
    public final void b(Throwable th) {
        a();
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.o + ']';
    }
}
