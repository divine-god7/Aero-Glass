package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class hi6 {
    public static final t57 a = new t57((byte) 27);

    public static final void a(boolean z, u14 u14Var, tu4 tu4Var, ih1 ih1Var, int i) {
        int i2;
        rv4 d;
        ih1Var.e0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (ih1Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.d(u14Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(tu4Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean f = (i3 == 4) | ih1Var.f(tu4Var);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (f || P == g70Var) {
                P = new qu4(tu4Var, z);
                ih1Var.m0(P);
            }
            cu4 cu4Var = (cu4) P;
            boolean h = (i3 == 4) | ih1Var.h(tu4Var);
            Object P2 = ih1Var.P();
            if (h || P2 == g70Var) {
                P2 = new uu4(tu4Var, z);
                ih1Var.m0(P2);
            }
            uc3 uc3Var = (uc3) P2;
            boolean g = aw4.g(tu4Var.l().b);
            int i4 = (int) (z ? tu4Var.l().b >> 32 : tu4Var.l().b & 4294967295L);
            vp2 vp2Var = tu4Var.d;
            float f2 = 0.0f;
            if (vp2Var != null && (d = vp2Var.d()) != null) {
                qv4 qv4Var = d.a;
                if (i4 >= 0) {
                    pv4 pv4Var = qv4Var.a;
                    r63 r63Var = qv4Var.b;
                    if (pv4Var.a.p.length() != 0) {
                        int min = Math.min(r63Var.d(i4), Math.min(r63Var.b - 1, r63Var.f - 1));
                        if (i4 <= r63Var.c(min, false)) {
                            r63Var.m(min);
                            ArrayList arrayList = r63Var.h;
                            hm3 hm3Var = (hm3) arrayList.get(ec.b(min, arrayList));
                            f2 = hm3Var.a.d.g(min - hm3Var.d);
                        }
                    }
                }
            }
            float f3 = f2;
            boolean h2 = ih1Var.h(cu4Var);
            Object P3 = ih1Var.P();
            if (h2 || P3 == g70Var) {
                P3 = new qs2(cu4Var, (byte) 6);
                ih1Var.m0(P3);
            }
            jm6.b(uc3Var, z, u14Var, g, 0L, f3, tq4.a(d53.a, cu4Var, (PointerInputEventHandler) P3), ih1Var, (i2 << 3) & 1008);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vl0(z, u14Var, tu4Var, i);
        }
    }

    public static final boolean b(tu4 tu4Var, boolean z) {
        ok2 c;
        vp2 vp2Var = tu4Var.d;
        if (vp2Var == null || (c = vp2Var.c()) == null) {
            return false;
        }
        vy3 g = o35.g(c.h(w70.p(c, true).f()), c.h((Float.floatToRawIntBits(r2.c) << 32) | (Float.floatToRawIntBits(r2.d) & 4294967295L)));
        long j = tu4Var.j(z);
        float f = g.a;
        float f2 = g.c;
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        if (f > intBitsToFloat || intBitsToFloat > f2) {
            return false;
        }
        float f3 = g.b;
        float f4 = g.d;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return f3 <= intBitsToFloat2 && intBitsToFloat2 <= f4;
    }
}
