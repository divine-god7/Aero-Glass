package defpackage;

import android.app.KeyguardManager;
import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class p47 {
    public static final void a(si1 si1Var, gc5 gc5Var, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, g53 g53Var, jk5 jk5Var, ih1 ih1Var, int i) {
        int i2;
        g53 g53Var2;
        jk5 jk5Var2;
        int i3;
        jk5 jk5Var3;
        int i4;
        g53 g53Var3;
        gc5Var.getClass();
        bg1Var.getClass();
        zf1Var2.getClass();
        ih1Var.e0(-1503782899);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(si1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ih1Var.f(gc5Var) : ih1Var.h(gc5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.h(zf1Var2) ? 16384 : 8192;
        }
        int i5 = 196608 | i2;
        if ((1572864 & i) == 0) {
            i5 = 720896 | i2;
        }
        int i6 = i5;
        if (ih1Var.U(i6 & 1, (599187 & i6) != 599186)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                i85 a = bu2.a(ih1Var);
                if (a == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                i3 = 0;
                jk5Var3 = (jk5) tn4.k(fz3.a(jk5.class), a, null, x92.Q(wn4.h(a), ih1Var), wn4.g(a), ih1Var);
                i4 = i6 & (-3670017);
                g53Var3 = d53.a;
            } else {
                ih1Var.X();
                i4 = i6 & (-3670017);
                i3 = 0;
                g53Var3 = g53Var;
                jk5Var3 = jk5Var;
            }
            ih1Var.r();
            w83 l = u42.l(jk5Var3.s, ih1Var, i3, 7);
            Context context = (Context) ih1Var.j(e7.b);
            ay3 e = or4.e(((br2) ih1Var.j(vt2.a)).h().j);
            boolean d = ih1Var.d(((rq2) o35.B(e, e.getValue(), ih1Var, i3, i3).getValue()).ordinal()) | ih1Var.f(context);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (d || P == obj) {
                context.getClass();
                KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
                P = Boolean.valueOf(keyguardManager == null || (keyguardManager.isKeyguardLocked() && keyguardManager.isDeviceSecure()));
                ih1Var.m0(P);
            }
            boolean booleanValue = ((Boolean) P).booleanValue();
            boolean h = ((i4 & 112) == 32 || ((i4 & 64) != 0 && ih1Var.h(gc5Var))) | ih1Var.h(context);
            Object P2 = ih1Var.P();
            if (h || P2 == obj) {
                P2 = new ow1(gc5Var, context, (byte) 18);
                ih1Var.m0(P2);
            }
            kp0.j(gc5Var, context, (bg1) P2, ih1Var);
            Object obj2 = (ot2) ih1Var.j(ps1.a);
            s52 s52Var = ((vj5) l.getValue()).l;
            l14 l14Var = jk5Var3.e;
            boolean z = ((vj5) l.getValue()).k;
            boolean h2 = ((i4 & 7168) == 2048) | ih1Var.h(context) | ih1Var.f(obj2);
            Object P3 = ih1Var.P();
            if (h2 || P3 == obj) {
                P3 = new kl((Object) bg1Var, (Object) context, obj2, (byte) 26);
                ih1Var.m0(P3);
            }
            pg1 pg1Var = (pg1) P3;
            Object P4 = ih1Var.P();
            if (P4 == obj) {
                P4 = new se0((byte) 28);
                ih1Var.m0(P4);
            }
            pg1 pg1Var2 = (pg1) P4;
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = new ku2((byte) 21);
                ih1Var.m0(P5);
            }
            g53 g53Var4 = g53Var3;
            s05.c(s52Var, si1Var, l14Var, gc5Var, z, zf1Var, pg1Var, pg1Var2, (bg1) P5, g53Var4, zf1Var2, null, false, null, null, null, null, booleanValue, ih1Var, ((i4 << 3) & 112) | 113246208 | ((i4 << 6) & 7168) | ((i4 << 9) & 458752) | ((i4 << 12) & 1879048192), (i4 >> 12) & 14, 129024);
            g53Var2 = g53Var4;
            jk5Var2 = jk5Var3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            jk5Var2 = jk5Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new wj(si1Var, gc5Var, zf1Var, bg1Var, zf1Var2, g53Var2, jk5Var2, i);
        }
    }
}
