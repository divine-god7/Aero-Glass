package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class d51 extends th0 {
    public static final /* synthetic */ int t = 0;
    public long q;
    public boolean r;
    public rp s;

    public final void J(boolean z) {
        long j = this.q - (z ? 4294967296L : 1L);
        this.q = j;
        if (j <= 0 && this.r) {
            shutdown();
        }
    }

    public final void K(sw0 sw0Var) {
        rp rpVar = this.s;
        if (rpVar == null) {
            rpVar = new rp();
            this.s = rpVar;
        }
        rpVar.addLast(sw0Var);
    }

    public final void L(boolean z) {
        this.q = (z ? 4294967296L : 1L) + this.q;
        if (z) {
            return;
        }
        this.r = true;
    }

    public abstract long M();

    public final boolean N() {
        rp rpVar = this.s;
        if (rpVar == null) {
            return false;
        }
        sw0 sw0Var = (sw0) (rpVar.isEmpty() ? null : rpVar.removeFirst());
        if (sw0Var == null) {
            return false;
        }
        sw0Var.run();
        return true;
    }

    public abstract void shutdown();
}
