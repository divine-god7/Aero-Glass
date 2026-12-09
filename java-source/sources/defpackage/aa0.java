package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class aa0 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ la0 p;

    public /* synthetic */ aa0(la0 la0Var, byte b) {
        this.o = b;
        this.p = la0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        la0 la0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                la0.l(la0Var);
                break;
            default:
                la0Var.invalidateOptionsMenu();
                break;
        }
    }
}
