package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sy extends m53 {
    public final zf1 a;

    public sy(zf1 zf1Var) {
        zf1Var.getClass();
        this.a = zf1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sy) && x92.j(this.a, ((sy) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        zf1 zf1Var = this.a;
        zf1Var.getClass();
        ty tyVar = new ty();
        lm4 lm4Var = wz1.a;
        tyVar.C = new al(zf1Var, (byte) 19);
        return tyVar;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        ty tyVar = (ty) f53Var;
        tyVar.getClass();
        zf1 zf1Var = this.a;
        zf1Var.getClass();
        lm4 lm4Var = wz1.a;
        tyVar.C = new al(zf1Var, (byte) 19);
        x92.X(tyVar).V(false);
    }

    public final String toString() {
        return "BlurUnderControlsElement(shown=" + this.a + ")";
    }
}
