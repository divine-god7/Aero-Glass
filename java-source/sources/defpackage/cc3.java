package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cc3 implements bd2 {
    public final bd2 a;
    public final zb4 b;

    public cc3(bd2 bd2Var) {
        bd2Var.getClass();
        this.a = bd2Var;
        this.b = new zb4(bd2Var.c());
    }

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        if (bo4Var.g()) {
            return bo4Var.j(this.a);
        }
        return null;
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return this.b;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        if (obj != null) {
            co4Var.i(this.a, obj);
        } else {
            co4Var.f();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && cc3.class == obj.getClass() && x92.j(this.a, ((cc3) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
