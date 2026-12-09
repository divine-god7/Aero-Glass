package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g65 implements de5 {
    public final String a;
    public final tm3 b;

    public g65(e82 e82Var, String str) {
        this.a = str;
        this.b = ux5.x(e82Var);
    }

    @Override // defpackage.de5
    public final int a(tu0 tu0Var) {
        return e().d;
    }

    @Override // defpackage.de5
    public final int b(tu0 tu0Var) {
        return e().b;
    }

    @Override // defpackage.de5
    public final int c(tu0 tu0Var, pk2 pk2Var) {
        return e().c;
    }

    @Override // defpackage.de5
    public final int d(tu0 tu0Var, pk2 pk2Var) {
        return e().a;
    }

    public final e82 e() {
        return (e82) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g65) {
            return x92.j(e(), ((g65) obj).e());
        }
        return false;
    }

    public final void f(e82 e82Var) {
        this.b.setValue(e82Var);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a + "(left=" + e().a + ", top=" + e().b + ", right=" + e().c + ", bottom=" + e().d + ")";
    }
}
