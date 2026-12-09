package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yl6 extends ur5 {
    public boolean p;

    public yl6(ui6 ui6Var) {
        super(ui6Var);
        ((ui6) this.o).P++;
    }

    public boolean S() {
        return false;
    }

    public final void T() {
        if (this.p) {
            return;
        }
        kp.w("Not initialized");
    }

    public final void U() {
        if (this.p) {
            kp.w("Can't initialize twice");
        } else {
            if (S()) {
                return;
            }
            ((ui6) this.o).R.incrementAndGet();
            this.p = true;
        }
    }
}
