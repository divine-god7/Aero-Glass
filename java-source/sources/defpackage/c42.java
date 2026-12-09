package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class c42 extends m53 {
    public final u73 a;

    public c42(u73 u73Var) {
        this.a = u73Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c42) && this.a.equals(((c42) obj).a);
    }

    @Override // defpackage.m53
    public final f53 h() {
        return new e42(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        e42 e42Var = (e42) f53Var;
        e42Var.getClass();
        u73 u73Var = e42Var.C;
        u73 u73Var2 = this.a;
        if (u73Var2.equals(u73Var)) {
            return;
        }
        e42Var.C = u73Var2;
        zm4 zm4Var = e42Var.E;
        ne0 ne0Var = null;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        if (e42Var.B) {
            e42Var.E = kp0.M(e42Var.S0(), null, new h9(e42Var, ne0Var, (byte) 11), 3);
        }
    }

    public final String toString() {
        return "IconPressElement(interactionSource=" + this.a + ")";
    }
}
