package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class x40 extends w40 {
    public final pg1 r;

    public x40(pg1 pg1Var, rh0 rh0Var, int i, b10 b10Var) {
        super(rh0Var, i, b10Var);
        this.r = pg1Var;
    }

    @Override // defpackage.w40
    public Object d(zv3 zv3Var, ne0 ne0Var) {
        Object f = this.r.f(zv3Var, ne0Var);
        return f == bi0.o ? f : t45.a;
    }

    @Override // defpackage.w40
    public w40 e(rh0 rh0Var, int i, b10 b10Var) {
        return new x40(this.r, rh0Var, i, b10Var);
    }

    @Override // defpackage.w40
    public final String toString() {
        return "block[" + this.r + "] -> " + super.toString();
    }
}
