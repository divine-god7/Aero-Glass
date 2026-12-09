package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class gf1 extends m53 {
    public final wd2 a;

    public gf1(wd2 wd2Var) {
        wd2Var.getClass();
        this.a = wd2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gf1) && x92.j(this.a, ((gf1) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        wd2 wd2Var = this.a;
        wd2Var.getClass();
        hf1 hf1Var = new hf1();
        hf1Var.C = wd2Var;
        return hf1Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        hf1 hf1Var = (hf1) f53Var;
        hf1Var.getClass();
        wd2 wd2Var = this.a;
        wd2Var.getClass();
        hf1Var.C = wd2Var;
    }

    public final String toString() {
        return "FrameElement(targets=" + this.a + ")";
    }
}
