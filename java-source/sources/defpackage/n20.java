package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n20 {
    public final pv4 a;

    public n20(pv4 pv4Var) {
        this.a = pv4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n20)) {
            return false;
        }
        pv4 pv4Var = this.a;
        rg rgVar = pv4Var.a;
        pv4 pv4Var2 = ((n20) obj).a;
        return x92.j(rgVar, pv4Var2.a) && pv4Var.b.c(pv4Var2.b) && x92.j(pv4Var.c, pv4Var2.c) && pv4Var.d == pv4Var2.d && pv4Var.e == pv4Var2.e && pv4Var.f == pv4Var2.f && x92.j(pv4Var.g, pv4Var2.g) && pv4Var.h == pv4Var2.h && pv4Var.i == pv4Var2.i && od0.b(pv4Var.j, pv4Var2.j);
    }

    public final int hashCode() {
        pv4 pv4Var = this.a;
        int hashCode = pv4Var.a.hashCode() * 31;
        iw4 iw4Var = pv4Var.b;
        kk4 kk4Var = iw4Var.a;
        long j = kk4Var.b;
        mw4[] mw4VarArr = lw4.b;
        int hashCode2 = Long.hashCode(j) * 31;
        qe1 qe1Var = kk4Var.c;
        int i = (hashCode2 + (qe1Var != null ? qe1Var.o : 0)) * 31;
        me1 me1Var = kk4Var.d;
        int hashCode3 = (i + (me1Var != null ? Integer.hashCode(me1Var.a) : 0)) * 31;
        ne1 ne1Var = kk4Var.e;
        int hashCode4 = (hashCode3 + (ne1Var != null ? Integer.hashCode(ne1Var.a) : 0)) * 31;
        pd1 pd1Var = kk4Var.f;
        int hashCode5 = (hashCode4 + (pd1Var != null ? pd1Var.hashCode() : 0)) * 31;
        String str = kk4Var.g;
        int b = yk2.b((hashCode5 + (str != null ? str.hashCode() : 0)) * 31, 31, kk4Var.h);
        jx jxVar = kk4Var.i;
        int hashCode6 = (b + (jxVar != null ? Float.hashCode(jxVar.a) : 0)) * 31;
        dv4 dv4Var = kk4Var.j;
        int hashCode7 = (hashCode6 + (dv4Var != null ? dv4Var.hashCode() : 0)) * 31;
        du2 du2Var = kk4Var.k;
        int hashCode8 = du2Var != null ? du2Var.o.hashCode() : 0;
        long j2 = kk4Var.l;
        int i2 = b80.m;
        int hashCode9 = (iw4Var.b.hashCode() + yk2.b((hashCode7 + hashCode8) * 31, 961, j2)) * 31;
        yr3 yr3Var = iw4Var.c;
        return Long.hashCode(pv4Var.j) + ((pv4Var.i.hashCode() + ((pv4Var.h.hashCode() + ((pv4Var.g.hashCode() + ru3.c(pv4Var.f, yk2.c((yk2.e(pv4Var.c, (hashCode9 + (yr3Var != null ? yr3Var.hashCode() : 0) + hashCode) * 31, 31) + pv4Var.d) * 31, 31, pv4Var.e), 31)) * 31)) * 31)) * 31);
    }
}
