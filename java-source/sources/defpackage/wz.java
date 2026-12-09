package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class wz {
    public static final q83 a = b(true);
    public static final q83 b = b(false);
    public static final vz c = vz.b;

    public static final void a(g53 g53Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-211209833);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 0;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            int hashCode = Long.hashCode(ih1Var.T);
            g53 U = w70.U(ih1Var, g53Var);
            to3 l = ih1Var.l();
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new uz(g53Var, i, b2);
        }
    }

    public static final q83 b(boolean z) {
        q83 q83Var = new q83(9);
        hy hyVar = g70.p;
        q83Var.m(hyVar, new zz(hyVar, z));
        hy hyVar2 = g70.q;
        q83Var.m(hyVar2, new zz(hyVar2, z));
        hy hyVar3 = g70.r;
        q83Var.m(hyVar3, new zz(hyVar3, z));
        hy hyVar4 = g70.s;
        q83Var.m(hyVar4, new zz(hyVar4, z));
        hy hyVar5 = g70.t;
        q83Var.m(hyVar5, new zz(hyVar5, z));
        hy hyVar6 = g70.u;
        q83Var.m(hyVar6, new zz(hyVar6, z));
        hy hyVar7 = g70.v;
        q83Var.m(hyVar7, new zz(hyVar7, z));
        hy hyVar8 = g70.w;
        q83Var.m(hyVar8, new zz(hyVar8, z));
        hy hyVar9 = g70.x;
        q83Var.m(hyVar9, new zz(hyVar9, z));
        return q83Var;
    }

    public static final i33 c(h4 h4Var, boolean z) {
        i33 i33Var = (i33) (z ? a : b).g(h4Var);
        return i33Var == null ? new zz(h4Var, z) : i33Var;
    }

    public static final void d(zq3 zq3Var, ar3 ar3Var, d33 d33Var, pk2 pk2Var, int i, int i2, h4 h4Var) {
        hy hyVar;
        Object k = d33Var.k();
        tz tzVar = k instanceof tz ? (tz) k : null;
        zq3.j(zq3Var, ar3Var, ((tzVar == null || (hyVar = tzVar.C) == null) ? h4Var : hyVar).a((ar3Var.o << 32) | (ar3Var.p & 4294967295L), (i << 32) | (i2 & 4294967295L), pk2Var));
    }
}
