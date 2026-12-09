package defpackage;

import android.app.Notification;
import android.app.Service;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class l46 {
    public static final void a(yq3 yq3Var, z8 z8Var, si1 si1Var, zf1 zf1Var, zf1 zf1Var2, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        si1Var.getClass();
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(-1100123935);
        int i2 = i | (ih1Var.h(yq3Var) ? 4 : 2) | (ih1Var.f(z8Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 2048 : 1024) | (ih1Var.h(zf1Var2) ? 16384 : 8192) | 196608;
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            g53 p = b33.p(th4.c, b80.b(0.3f, b80.b), e44.c);
            boolean z = (i2 & 57344) == 16384;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new om(zf1Var2, (byte) 19);
                ih1Var.m0(P);
            }
            t45 t45Var = t45.a;
            g53 a = tq4.a(p, t45Var, (PointerInputEventHandler) P);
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
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "pinSheet");
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = fj.p;
                ih1Var.m0(P2);
            }
            rm1.d(si1Var, tq4.a(V, t45Var, (PointerInputEventHandler) P2), ho4.d(2131756269, ih1Var), null, null, false, null, null, null, d7.I(-745644718, new tt0(z8Var, yq3Var, zf1Var2, si1Var, zf1Var, (byte) 4), ih1Var), ih1Var, 805306374, 504);
            ih1Var.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vf0(yq3Var, z8Var, si1Var, zf1Var, zf1Var2, g53Var2, i, (byte) 5);
        }
    }

    public static void b(Service service, int i, Notification notification, int i2) {
        if (Build.VERSION.SDK_INT >= 34) {
            if (i2 == 0 || i2 == -1) {
                service.startForeground(i, notification, i2);
                return;
            } else {
                service.startForeground(i, notification, i2 & 1073745919);
                return;
            }
        }
        if (i2 == 0 || i2 == -1) {
            service.startForeground(i, notification, i2);
        } else {
            service.startForeground(i, notification, i2 & 255);
        }
    }
}
