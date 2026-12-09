package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class me implements de5 {
    public final short a;
    public final String b;
    public final tm3 c = ux5.x(v72.e);
    public final tm3 d = ux5.x(Boolean.TRUE);

    /* JADX WARN: Multi-variable type inference failed */
    public me(int i, String str) {
        this.a = i;
        this.b = str;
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

    public final v72 e() {
        return (v72) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof me) {
            return this.a == ((me) obj).a;
        }
        return false;
    }

    public final void f(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    public final void g(ff5 ff5Var, int i) {
        short s = this.a;
        if (i == 0 || (i & s) != 0) {
            this.c.setValue(ff5Var.a.i(s));
            f(ff5Var.a.u(s));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return this.b + "(" + e().a + ", " + e().b + ", " + e().c + ", " + e().d + ")";
    }
}
