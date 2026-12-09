package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uv4 {
    public final tm3 a = ux5.x(null);
    public rg b;
    public final sj4 c;

    public uv4(rg rgVar) {
        gv4 gv4Var = new gv4((byte) 2);
        rgVar.getClass();
        pg pgVar = new pg(rgVar);
        ArrayList arrayList = pgVar.p;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            List list = (List) gv4Var.k(((og) arrayList.get(i)).a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i2 = 0; i2 < size2; i2++) {
                qg qgVar = (qg) list.get(i2);
                arrayList3.add(new og(qgVar.b, qgVar.c, qgVar.a, qgVar.d));
            }
            a80.k0(arrayList2, arrayList3);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.b = pgVar.c();
        this.c = new sj4();
    }

    public static qg c(qg qgVar, qv4 qv4Var) {
        int c = qv4Var.b.c(r3.f - 1, false);
        if (qgVar.b < c) {
            return qg.d(qgVar, null, Math.min(qgVar.c, c), 11);
        }
        return null;
    }

    public final void a(int i, ih1 ih1Var) {
        char c;
        boolean z;
        ih1Var.e0(1154651354);
        char c2 = 2;
        int i2 = (ih1Var.h(this) ? 4 : 2) | i;
        boolean z2 = false;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            od odVar = (od) ih1Var.j(qc0.s);
            rg rgVar = this.b;
            List a = rgVar.a(rgVar.p.length());
            int size = a.size();
            int i3 = 0;
            while (i3 < size) {
                qg qgVar = (qg) a.get(i3);
                int i4 = qgVar.b;
                Object obj = qgVar.a;
                if (i4 != qgVar.c) {
                    ih1Var.d0(725478935);
                    Object P = ih1Var.P();
                    Object obj2 = yb0.a;
                    Object obj3 = P;
                    if (P == obj2) {
                        obj3 = ru3.e(ih1Var);
                    }
                    u73 u73Var = (u73) obj3;
                    c = c2;
                    g53 C = n63.C(d53.a, new le4((Object) this, (Object) qgVar, (byte) 5));
                    Object P2 = ih1Var.P();
                    Object obj4 = P2;
                    if (P2 == obj2) {
                        Object gv4Var = new gv4((byte) 3);
                        ih1Var.m0(gv4Var);
                        obj4 = gv4Var;
                    }
                    g53 f = va4.b(C, z2, (bg1) obj4).f(new bw4(new qa0(this, qgVar, (byte) 4))).f(new u22(u73Var));
                    vs3.a.getClass();
                    g53 a2 = my5.a(f, b33.d);
                    boolean h = ih1Var.h(this) | ih1Var.f(qgVar) | ih1Var.h(odVar);
                    Object P3 = ih1Var.P();
                    Object obj5 = P3;
                    if (h || P3 == obj2) {
                        Object qq3Var = new qq3(this, qgVar, odVar);
                        ih1Var.m0(qq3Var);
                        obj5 = qq3Var;
                    }
                    wz.a(e44.r(a2, u73Var, false, null, null, (zf1) obj5, 508), ih1Var, 0);
                    hs2 hs2Var = (hs2) obj;
                    vv4 a3 = hs2Var.a();
                    if (a3 == null || (a3.a == null && a3.b == null && a3.c == null && a3.d == null)) {
                        z = false;
                        ih1Var.d0(728331710);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(726303039);
                        Object P4 = ih1Var.P();
                        Object obj6 = P4;
                        if (P4 == obj2) {
                            Object is2Var = new is2(u73Var);
                            ih1Var.m0(is2Var);
                            obj6 = is2Var;
                        }
                        is2 is2Var2 = (is2) obj6;
                        Object P5 = ih1Var.P();
                        boolean z3 = false;
                        Object obj7 = P5;
                        if (P5 == obj2) {
                            Object ejVar = new ej((Object) is2Var2, (ne0) (z3 ? 1 : 0), (byte) 20);
                            ih1Var.m0(ejVar);
                            obj7 = ejVar;
                        }
                        kp0.n((pg1) obj7, ih1Var, t45.a);
                        qm3 qm3Var = is2Var2.b;
                        qm3 qm3Var2 = is2Var2.b;
                        Boolean valueOf = Boolean.valueOf((qm3Var.h() & 2) != 0);
                        Boolean valueOf2 = Boolean.valueOf((qm3Var2.h() & 1) != 0);
                        Boolean valueOf3 = Boolean.valueOf((qm3Var2.h() & 4) != 0);
                        vv4 a4 = hs2Var.a();
                        kk4 kk4Var = a4 != null ? a4.a : null;
                        vv4 a5 = hs2Var.a();
                        kk4 kk4Var2 = a5 != null ? a5.b : null;
                        vv4 a6 = hs2Var.a();
                        kk4 kk4Var3 = a6 != null ? a6.c : null;
                        vv4 a7 = hs2Var.a();
                        Object[] objArr = {valueOf, valueOf2, valueOf3, kk4Var, kk4Var2, kk4Var3, a7 != null ? a7.d : null};
                        boolean h2 = ih1Var.h(this) | ih1Var.f(qgVar);
                        Object P6 = ih1Var.P();
                        Object obj8 = P6;
                        if (h2 || P6 == obj2) {
                            Object le4Var = new le4(this, qgVar, is2Var2);
                            ih1Var.m0(le4Var);
                            obj8 = le4Var;
                        }
                        b(objArr, (bg1) obj8, ih1Var, (i2 << 6) & 896);
                        z = false;
                        ih1Var.q(false);
                    }
                    ih1Var.q(z);
                } else {
                    c = c2;
                    z = z2;
                    ih1Var.d0(728345598);
                    ih1Var.q(z);
                }
                i3++;
                z2 = z;
                c2 = c;
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pw2(this, i, (byte) 29);
        }
    }

    public final void b(Object[] objArr, bg1 bg1Var, ih1 ih1Var, int i) {
        ih1Var.e0(-2083052099);
        int i2 = (i & 48) == 0 ? (ih1Var.h(bg1Var) ? 32 : 16) | i : i;
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(this) ? 256 : 128;
        }
        ih1Var.b0(-358306546, Integer.valueOf(objArr.length));
        int i3 = i2 | (ih1Var.d(objArr.length) ? 4 : 0);
        for (Object obj : objArr) {
            i3 |= ih1Var.h(obj) ? 4 : 0;
        }
        ih1Var.q(false);
        if ((i3 & 14) == 0) {
            i3 |= 2;
        }
        byte b = 1;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            oh ohVar = new oh((byte) 2);
            ArrayList arrayList = ohVar.o;
            arrayList.add(bg1Var);
            ohVar.c(objArr);
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean h = ih1Var.h(this) | ((i3 & 112) == 32);
            Object P = ih1Var.P();
            if (h || P == yb0.a) {
                P = new tx(this, bg1Var, b);
                ih1Var.m0(P);
            }
            kp0.l(array, (bg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 16, i, this, objArr, bg1Var);
        }
    }
}
