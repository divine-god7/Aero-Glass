package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class m25 extends m53 {
    public final eo2 a;

    public m25(eo2 eo2Var) {
        this.a = eo2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m25) && x92.j(this.a, ((m25) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        n25 n25Var = new n25();
        n25Var.C = this.a;
        return n25Var;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ((n25) f53Var).C = this.a;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.a + ")";
    }
}
