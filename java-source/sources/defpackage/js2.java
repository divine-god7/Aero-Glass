package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class js2 implements yb4 {
    public final yb4 a;
    public final yb4 b;

    public js2(yb4 yb4Var, yb4 yb4Var2) {
        yb4Var.getClass();
        yb4Var2.getClass();
        this.a = yb4Var;
        this.b = yb4Var2;
    }

    @Override // defpackage.yb4
    public final int a(String str) {
        str.getClass();
        Integer r = so4.r(str);
        if (r != null) {
            return r.intValue();
        }
        kp.q(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // defpackage.yb4
    public final String b() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // defpackage.yb4
    public final j46 c() {
        return uo4.d;
    }

    @Override // defpackage.yb4
    public final int d() {
        return 2;
    }

    @Override // defpackage.yb4
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof js2)) {
            return false;
        }
        js2 js2Var = (js2) obj;
        return x92.j(this.a, js2Var.a) && x92.j(this.b, js2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 710441009) * 31);
    }

    @Override // defpackage.yb4
    public final List i(int i) {
        if (i >= 0) {
            return s31.o;
        }
        k64.a(ru3.k(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
        return null;
    }

    @Override // defpackage.yb4
    public final yb4 j(int i) {
        if (i < 0) {
            k64.a(ru3.k(i, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        kp.w("Unreached");
        return null;
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.a + ", " + this.b + ')';
    }
}
