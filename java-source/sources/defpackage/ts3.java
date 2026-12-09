package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ts3 extends m53 {
    public final pa a;

    public ts3(pa paVar) {
        this.a = paVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ts3) && this.a.equals(((ts3) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new us3(this.a, null);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        us3 us3Var = (us3) f53Var;
        pa paVar = us3Var.D;
        pa paVar2 = this.a;
        if (x92.j(paVar, paVar2)) {
            return;
        }
        us3Var.D = paVar2;
        if (us3Var.E) {
            us3Var.g1();
        }
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.a + ", overrideDescendants=false)";
    }
}
