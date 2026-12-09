package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class tw6 extends iw6 {
    public boolean q;

    public tw6(xx6 xx6Var) {
        super(xx6Var);
        this.p.G++;
    }

    public final void T() {
        if (this.q) {
            return;
        }
        kp.w("Not initialized");
    }

    public final void U() {
        if (this.q) {
            kp.w("Can't initialize twice");
            return;
        }
        V();
        this.p.H++;
        this.q = true;
    }

    public void V() {
    }
}
