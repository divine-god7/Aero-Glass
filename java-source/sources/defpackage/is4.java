package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class is4 extends m53 {
    public final wd2 a;
    public final long b;
    public final List c;
    public final bk d;

    public is4(wd2 wd2Var, long j, List list, bk bkVar) {
        wd2Var.getClass();
        this.a = wd2Var;
        this.b = j;
        this.c = list;
        this.d = bkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof is4)) {
            return false;
        }
        is4 is4Var = (is4) obj;
        return x92.j(this.a, is4Var.a) && this.b == is4Var.b && this.c.equals(is4Var.c) && x92.j(this.d, is4Var.d);
    }

    @Override // defpackage.m53
    public final f53 h() {
        wd2 wd2Var = this.a;
        wd2Var.getClass();
        js4 js4Var = new js4();
        js4Var.C = wd2Var;
        js4Var.D = this.b;
        js4Var.E = this.c;
        js4Var.F = this.d;
        return js4Var;
    }

    public final int hashCode() {
        int e = yk2.e(this.c, yk2.b(this.a.hashCode() * 31, 31, this.b), 31);
        bk bkVar = this.d;
        return e + (bkVar == null ? 0 : bkVar.hashCode());
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        js4 js4Var = (js4) f53Var;
        js4Var.getClass();
        long j = js4Var.D;
        long j2 = this.b;
        if (j != j2) {
            js4Var.C.a.remove(Long.valueOf(j));
        }
        wd2 wd2Var = this.a;
        wd2Var.getClass();
        js4Var.C = wd2Var;
        js4Var.D = j2;
        js4Var.E = this.c;
        js4Var.F = this.d;
    }

    public final String toString() {
        return "TargetElement(targets=" + this.a + ", id=" + this.b + ", apps=" + this.c + ", app=" + this.d + ")";
    }
}
