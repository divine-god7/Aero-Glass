package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vk2 extends f53 implements xk2 {
    public qg1 C;

    public vk2(qg1 qg1Var) {
        this.C = qg1Var;
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        return (j33) this.C.e(k33Var, d33Var, new od0(j));
    }

    public final void e1(qg1 qg1Var) {
        this.C = qg1Var;
    }

    public final String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.C + ")";
    }
}
