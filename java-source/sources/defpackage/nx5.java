package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class nx5 {
    public static final ab0 a = new ab0(144634046, false, new ek((byte) 16));
    public static final ab0 b = new ab0(-340514695, false, new ek((byte) 17));
    public static final ab0 c = new ab0(1542245254, false, new ek((byte) 18));

    public static final void a(io3 io3Var, si1 si1Var, zf1 zf1Var, ih1 ih1Var, int i) {
        zf1 zf1Var2;
        si1 si1Var2;
        io3Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(1132659391);
        int i2 = (ih1Var.h(io3Var) ? 4 : 2) | i | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128);
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            y4 y4Var = (y4) ih1Var.j(g5.a);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = kp0.y(ih1Var);
                ih1Var.m0(P);
            }
            ai0 ai0Var = (ai0) P;
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = ux5.x(null);
                ih1Var.m0(P2);
            }
            w83 w83Var = (w83) P2;
            boolean h = ih1Var.h(io3Var);
            Object P3 = ih1Var.P();
            if (h || P3 == obj) {
                P3 = new ow1(io3Var, w83Var, (byte) 26);
                ih1Var.m0(P3);
            }
            b33.g(io3Var, null, (bg1) P3, ih1Var, i2 & 14);
            boolean h2 = ih1Var.h(y4Var);
            Object P4 = ih1Var.P();
            if (h2 || P4 == obj) {
                P4 = new dm2(y4Var, w83Var, (byte) 8);
                ih1Var.m0(P4);
            }
            pg1 pg1Var = (pg1) P4;
            boolean f = ih1Var.f(pg1Var);
            Object P5 = ih1Var.P();
            if (f || P5 == obj) {
                P5 = new vf3(pg1Var, (byte) 2);
                ih1Var.m0(P5);
            }
            zf1 zf1Var3 = (zf1) P5;
            if (((zf1) w83Var.getValue()) != null) {
                ih1Var.d0(1858968987);
                n63.a(false, zf1Var3, ih1Var, 0, 1);
            } else {
                ih1Var.d0(1793490659);
            }
            ih1Var.q(false);
            boolean z = ((zf1) w83Var.getValue()) != null;
            j60 j60Var = new j60(y4Var, zf1Var, ai0Var, pg1Var, zf1Var3, si1Var, w83Var);
            zf1Var2 = zf1Var;
            si1Var2 = si1Var;
            b33.f(z, null, false, d7.I(-1765871241, j60Var, ih1Var), ih1Var, 3072, 6);
        } else {
            zf1Var2 = zf1Var;
            si1Var2 = si1Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kl(io3Var, si1Var2, zf1Var2, i);
        }
    }
}
