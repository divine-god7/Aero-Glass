package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uc6 implements Runnable {
    public final /* synthetic */ nc6 o;
    public final /* synthetic */ nc6 p;
    public final /* synthetic */ long q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ ld6 s;

    public uc6(ld6 ld6Var, nc6 nc6Var, nc6 nc6Var2, long j, boolean z) {
        this.o = nc6Var;
        this.p = nc6Var2;
        this.q = j;
        this.r = z;
        this.s = ld6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.s.Z(this.o, this.p, this.q, this.r, null);
    }
}
