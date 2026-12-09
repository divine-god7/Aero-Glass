package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class k16 {
    public static final void a(z61 z61Var, si1 si1Var, bg1 bg1Var, zf1 zf1Var, g53 g53Var, yf yfVar, ih1 ih1Var, int i) {
        int i2;
        si1 si1Var2;
        g53 g53Var2;
        zf1 zf1Var2;
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(-65649910);
        if ((i & 6) == 0) {
            i2 = (ih1Var.d(z61Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            si1Var2 = si1Var;
            i2 |= ih1Var.f(si1Var2) ? 32 : 16;
        } else {
            si1Var2 = si1Var;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            i3 |= (262144 & i) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 131072 : 65536;
        }
        byte b = 0;
        if (ih1Var.U(i3 & 1, (74899 & i3) != 74898)) {
            n63.a(false, zf1Var, ih1Var, (i3 >> 6) & 112, 1);
            Object[] objArr = {z61Var};
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new uv0((byte) 13);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) ux5.C(objArr, (zf1) P, ih1Var, 48);
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = new qc1();
                ih1Var.m0(P2);
            }
            qc1 qc1Var = (qc1) P2;
            Object P3 = ih1Var.P();
            ne0 ne0Var = null;
            if (P3 == obj) {
                P3 = new a71(qc1Var, ne0Var, b);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, qc1Var);
            c81 c81Var = th4.c;
            int i4 = i3 & 7168;
            boolean z = i4 == 2048;
            Object P4 = ih1Var.P();
            byte b2 = 3;
            if (z || P4 == obj) {
                P4 = new om(zf1Var, b2);
                ih1Var.m0(P4);
            }
            t45 t45Var = t45.a;
            g53 a = tq4.a(c81Var, t45Var, (PointerInputEventHandler) P4);
            i33 c = wz.c(g70.w, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, a);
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
            b33.d(yfVar, null, ih1Var, (i3 >> 15) & 14);
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "feedbackSheet");
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = fj.h;
                ih1Var.m0(P5);
            }
            g53 a2 = tq4.a(V, t45Var, (PointerInputEventHandler) P5);
            String d = ho4.d(2131755725, ih1Var);
            if (ko4.C((String) w83Var.getValue())) {
                ih1Var.d0(703957433);
                ih1Var.q(false);
                zf1Var2 = null;
            } else {
                ih1Var.d0(703968935);
                boolean f = ((i3 & 896) == 256) | ih1Var.f(w83Var);
                Object P6 = ih1Var.P();
                if (f || P6 == obj) {
                    P6 = new uj(bg1Var, w83Var, (byte) 3);
                    ih1Var.m0(P6);
                }
                zf1Var2 = (zf1) P6;
                ih1Var.q(false);
            }
            rm1.d(si1Var2, a2, d, zf1Var, zf1Var2, false, null, yfVar, null, d7.I(-1225583045, new my2(qc1Var, w83Var, (byte) 9), ih1Var), ih1Var, ((i3 << 6) & 29360128) | ((i3 >> 3) & 14) | 805306368 | i4, 352);
            ih1Var.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xj(z61Var, si1Var, bg1Var, zf1Var, g53Var2, yfVar, i);
        }
    }

    public static m35 b() {
        return or4.m0(250, 0, null, 6);
    }

    public static t41 c() {
        return o41.c(b(), 2);
    }

    public static u51 d() {
        return o41.d(or4.m0(200, 0, null, 6), 2);
    }
}
