package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iv3 implements yb4 {
    public final String a;
    public final gv3 b;

    public iv3(String str, gv3 gv3Var) {
        gv3Var.getClass();
        this.a = str;
        this.b = gv3Var;
    }

    @Override // defpackage.yb4
    public final int a(String str) {
        str.getClass();
        g();
        throw null;
    }

    @Override // defpackage.yb4
    public final String b() {
        return this.a;
    }

    @Override // defpackage.yb4
    public final j46 c() {
        return this.b;
    }

    @Override // defpackage.yb4
    public final int d() {
        return 0;
    }

    @Override // defpackage.yb4
    public final String e(int i) {
        g();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iv3)) {
            return false;
        }
        iv3 iv3Var = (iv3) obj;
        return this.a.equals(iv3Var.a) && x92.j(this.b, iv3Var.b);
    }

    public final void g() {
        throw new IllegalStateException(ru3.q(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.yb4
    public final List i(int i) {
        g();
        throw null;
    }

    @Override // defpackage.yb4
    public final yb4 j(int i) {
        g();
        throw null;
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.a + ')';
    }
}
