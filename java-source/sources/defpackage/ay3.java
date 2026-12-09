package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ay3 implements in4, ha1, bh1 {
    private final yb2 job;
    public final /* synthetic */ in4 o;

    public ay3(kn4 kn4Var, zm4 zm4Var) {
        this.o = kn4Var;
        this.job = zm4Var;
    }

    @Override // defpackage.bh1
    public final ha1 a(rh0 rh0Var, int i, b10 b10Var) {
        return (((i < 0 || i >= 2) && i != -2) || b10Var != b10.p) ? x92.w(this, rh0Var, i, b10Var) : this;
    }

    @Override // defpackage.ha1
    public final Object b(ia1 ia1Var, ne0 ne0Var) {
        return this.o.b(ia1Var, ne0Var);
    }

    @Override // defpackage.in4
    public final Object getValue() {
        return this.o.getValue();
    }
}
