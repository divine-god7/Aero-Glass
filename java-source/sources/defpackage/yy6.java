package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yy6 {
    public static final void a(d52 d52Var, String str, long j, zf1 zf1Var, ih1 ih1Var, int i) {
        ih1Var.e0(1766943923);
        int i2 = i | (ih1Var.f(d52Var) ? 4 : 2) | (ih1Var.f(str) ? 32 : 16) | (ih1Var.e(j) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            d53 d53Var = d53.a;
            g53 p = e44.p(th4.k(d53Var, 44.0f), false, null, new t34(0), zf1Var, 11);
            boolean z = (i2 & 112) == 32;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new ti(str, (byte) 17);
                ih1Var.m0(P);
            }
            g53 b = va4.b(p, false, (bg1) P);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, b);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            r32.a(d52Var, null, th4.k(d53Var, 18.0f), j, ih1Var, (i2 & 14) | 432 | ((i2 << 3) & 7168), 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new jj1(d52Var, str, j, zf1Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0569  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.time.LocalDate r73, defpackage.bg1 r74, defpackage.g53 r75, java.time.LocalDate r76, defpackage.ih1 r77, int r78) {
        /*
            Method dump skipped, instructions count: 1679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy6.b(java.time.LocalDate, bg1, g53, java.time.LocalDate, ih1, int):void");
    }
}
