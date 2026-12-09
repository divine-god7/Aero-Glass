package defpackage;

import android.app.KeyguardManager;
import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nw2 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ LockScreenActivity p;
    public final /* synthetic */ xf2 q;
    public final /* synthetic */ KeyguardManager r;
    public final /* synthetic */ hn4 s;
    public final /* synthetic */ hn4 t;
    public final /* synthetic */ hn4 u;

    public /* synthetic */ nw2(xf2 xf2Var, LockScreenActivity lockScreenActivity, KeyguardManager keyguardManager, w83 w83Var, w83 w83Var2, w83 w83Var3) {
        this.q = xf2Var;
        this.p = lockScreenActivity;
        this.r = keyguardManager;
        this.s = w83Var;
        this.t = w83Var2;
        this.u = w83Var3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i = LockScreenActivity.z0;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    xf2 xf2Var = this.q;
                    mo1 T = kp0.T(xf2Var.b, xf2Var.a, ih1Var);
                    kl1.a(T, kl1.b(T, false, false, ih1Var, 0, 14), xf2Var.I, a27.b(xf2Var), xf2Var.L, d7.I(-1082614132, new nw2(this.p, xf2Var, this.r, this.s, this.t, this.u), ih1Var), ih1Var, 196608, 0);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                int i2 = LockScreenActivity.z0;
                if (ih1Var2.U(1 & intValue2, (intValue2 & 3) != 2)) {
                    LockScreenActivity lockScreenActivity = this.p;
                    la5 la5Var = lockScreenActivity.N;
                    ne0 ne0Var = null;
                    if (la5Var == null) {
                        x92.g0("wallpapers");
                        throw null;
                    }
                    r12 V = or4.V(la5Var, la5Var.m, false, ih1Var2, 8);
                    boolean f = ih1Var2.f(V) | ih1Var2.h(lockScreenActivity);
                    Object P = ih1Var2.P();
                    g70 g70Var = yb0.a;
                    if (f || P == g70Var) {
                        P = new fj2(V, lockScreenActivity, ne0Var, (byte) 4);
                        ih1Var2.m0(P);
                    }
                    kp0.n((pg1) P, ih1Var2, V);
                    Object P2 = ih1Var2.P();
                    if (P2 == g70Var) {
                        x33 t = lockScreenActivity.t();
                        k8 k8Var = lockScreenActivity.T;
                        if (k8Var == null) {
                            x92.g0("events");
                            throw null;
                        }
                        k8 k8Var2 = lockScreenActivity.U;
                        if (k8Var2 == null) {
                            x92.g0("contacts");
                            throw null;
                        }
                        zn znVar = lockScreenActivity.V;
                        if (znVar == null) {
                            x92.g0("suggestions");
                            throw null;
                        }
                        l14 l14Var = lockScreenActivity.X;
                        if (l14Var == null) {
                            x92.g0("icons");
                            throw null;
                        }
                        sg3 sg3Var = lockScreenActivity.W;
                        if (sg3Var == null) {
                            x92.g0("weather");
                            throw null;
                        }
                        ot2 ot2Var = new ot2(t, k8Var, k8Var2, znVar, l14Var, sg3Var, null, null);
                        ih1Var2.m0(ot2Var);
                        P2 = ot2Var;
                    }
                    b33.a(ps1.a.a((ot2) P2), d7.I(-187305140, new ow2(V, this.q, lockScreenActivity, this.r, this.s, this.t, this.u, (byte) 0), ih1Var2), ih1Var2, 56);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ nw2(LockScreenActivity lockScreenActivity, xf2 xf2Var, KeyguardManager keyguardManager, hn4 hn4Var, hn4 hn4Var2, hn4 hn4Var3) {
        this.p = lockScreenActivity;
        this.q = xf2Var;
        this.r = keyguardManager;
        this.s = hn4Var;
        this.t = hn4Var2;
        this.u = hn4Var3;
    }
}
