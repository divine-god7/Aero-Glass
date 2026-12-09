package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z23 implements pg1 {
    public final /* synthetic */ c45 o;
    public final /* synthetic */ ab0 p;

    public z23(c45 c45Var, ab0 ab0Var) {
        this.o = c45Var;
        this.p = ab0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        ih1 ih1Var = (ih1) obj;
        int intValue = ((Number) obj2).intValue();
        if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
            nv4.a(this.o.j, this.p, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
