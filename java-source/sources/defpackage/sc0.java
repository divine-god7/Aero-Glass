package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sc0 implements f65 {
    public final bg1 a;

    public sc0(bg1 bg1Var) {
        this.a = bg1Var;
    }

    @Override // defpackage.f65
    public final Object a(to3 to3Var) {
        return this.a.k(to3Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sc0) && x92.j(this.a, ((sc0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ")";
    }
}
