package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zo4 extends m53 {
    public final jy0 a;

    public zo4(jy0 jy0Var) {
        this.a = jy0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo4)) {
            return false;
        }
        zo4 zo4Var = (zo4) obj;
        pa paVar = bh6.a;
        return paVar.equals(paVar) && x92.j(this.a, zo4Var.a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new ap4(bh6.a, this.a);
    }

    public final int hashCode() {
        int c = yk2.c(1022 * 31, 31, false);
        jy0 jy0Var = this.a;
        return c + (jy0Var != null ? jy0Var.hashCode() : 0);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ap4 ap4Var = (ap4) f53Var;
        pa paVar = ap4Var.D;
        pa paVar2 = bh6.a;
        if (!x92.j(paVar, paVar2)) {
            ap4Var.D = paVar2;
            if (ap4Var.E) {
                ap4Var.g1();
            }
        }
        ap4Var.C = this.a;
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + bh6.a + ", overrideDescendants=false, touchBoundsExpansion=" + this.a + ")";
    }
}
