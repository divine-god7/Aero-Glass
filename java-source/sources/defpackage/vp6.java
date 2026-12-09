package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vp6 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ c96 p;
    public final /* synthetic */ long q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ mr6 s;

    public /* synthetic */ vp6(mr6 mr6Var, c96 c96Var, long j, boolean z, byte b) {
        this.o = b;
        this.p = c96Var;
        this.q = j;
        this.r = z;
        this.s = mr6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        long j = this.q;
        boolean z = this.r;
        c96 c96Var = this.p;
        mr6 mr6Var = this.s;
        switch (b) {
            case u42.s /* 0 */:
                mr6Var.Z(c96Var);
                mr6Var.l0(c96Var, j, z);
                break;
            default:
                mr6Var.Z(c96Var);
                mr6Var.l0(c96Var, j, z);
                break;
        }
    }
}
