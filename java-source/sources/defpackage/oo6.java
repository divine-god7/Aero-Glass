package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class oo6 {
    public static final void a(g53 g53Var, ww3 ww3Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-714464401);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(ww3Var) ? 32 : 16;
        }
        int i3 = i & 384;
        ab0 ab0Var2 = xw5.a;
        if (i3 == 0) {
            i2 |= ih1Var.h(ab0Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            Object P = ih1Var.P();
            if (P == yb0.a) {
                Object tm3Var = new tm3(null, c53.y);
                ih1Var.m0(tm3Var);
                P = tm3Var;
            }
            nx b = b(ab0Var2, ih1Var, (i2 >> 6) & 14);
            b33.a(ww3Var.a(b), d7.I(274270255, new b(g53Var, (w83) P, ab0Var, b, (byte) 2), ih1Var), ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 2, i, g53Var, ww3Var, ab0Var);
        }
    }

    public static final nx b(ab0 ab0Var, ih1 ih1Var, int i) {
        boolean z = (((i & 14) ^ 6) > 4 && ih1Var.f(ab0Var)) || (i & 6) == 4;
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (z || P == obj) {
            P = new nx(ab0Var);
            ih1Var.m0(P);
        }
        nx nxVar = (nx) P;
        boolean f = ih1Var.f(nxVar);
        Object P2 = ih1Var.P();
        if (f || P2 == obj) {
            P2 = new w(nxVar, (byte) 10);
            ih1Var.m0(P2);
        }
        kp0.i(nxVar, (bg1) P2, ih1Var);
        return nxVar;
    }

    public static tm3 c() {
        return ce5.a;
    }
}
