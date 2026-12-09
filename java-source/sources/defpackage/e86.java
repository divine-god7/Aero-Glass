package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class e86 extends u56 {
    public boolean p;

    public e86(ui6 ui6Var) {
        super(ui6Var);
        ((ui6) this.o).P++;
    }

    public final void S() {
        if (this.p) {
            return;
        }
        kp.w("Not initialized");
    }

    public final void T() {
        if (this.p) {
            kp.w("Can't initialize twice");
        } else {
            if (U()) {
                return;
            }
            ((ui6) this.o).R.incrementAndGet();
            this.p = true;
        }
    }

    public boolean U() {
        return false;
    }
}
