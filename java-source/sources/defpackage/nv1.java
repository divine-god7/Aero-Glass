package defpackage;

import com.siddastic.launcher.lab.GlassLabActivity;
import com.siddastic.launcher.lock.LockScreenActivity;
import com.siddastic.launcher.pin.PinShortcutActivity;
import com.siddastic.launcher.pin.PinWidgetActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nv1 implements jd3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ la0 b;

    public /* synthetic */ nv1(la0 la0Var, byte b) {
        this.a = b;
        this.b = la0Var;
    }

    @Override // defpackage.jd3
    public final void a(la0 la0Var) {
        byte b = this.a;
        la0 la0Var2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                GlassLabActivity glassLabActivity = (GlassLabActivity) la0Var2;
                if (!glassLabActivity.L) {
                    glassLabActivity.L = true;
                    on0 on0Var = ((jn0) ((xj1) glassLabActivity.d())).a;
                    glassLabActivity.M = (la5) on0Var.c.get();
                    glassLabActivity.N = (gk2) on0Var.d.get();
                    break;
                }
                break;
            case 1:
                LockScreenActivity lockScreenActivity = (LockScreenActivity) la0Var2;
                if (!lockScreenActivity.L) {
                    lockScreenActivity.L = true;
                    on0 on0Var2 = ((jn0) ((xw2) lockScreenActivity.d())).a;
                    u7 u7Var = on0Var2.a;
                    lockScreenActivity.N = (la5) on0Var2.c.get();
                    lockScreenActivity.O = (gk2) on0Var2.d.get();
                    lockScreenActivity.P = (fv0) on0Var2.w.get();
                    lockScreenActivity.Q = (xb3) on0Var2.r.get();
                    lockScreenActivity.R = (x33) on0Var2.B.get();
                    lockScreenActivity.S = (gc5) on0Var2.l.get();
                    lockScreenActivity.T = new k8(u7Var.a, co0.a());
                    lockScreenActivity.U = new k8(u7Var.a, co0.a());
                    lockScreenActivity.V = (zn) on0Var2.E.get();
                    lockScreenActivity.W = (sg3) on0Var2.F.get();
                    lockScreenActivity.X = on0Var2.c();
                    lockScreenActivity.Y = (gx2) on0Var2.t.get();
                    lockScreenActivity.Z = (y4) on0Var2.D.get();
                    lockScreenActivity.a0 = (x10) on0Var2.s.get();
                    lockScreenActivity.b0 = (f74) on0Var2.K.get();
                    lockScreenActivity.c0 = (et2) on0Var2.u.get();
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                PinShortcutActivity pinShortcutActivity = (PinShortcutActivity) la0Var2;
                if (!pinShortcutActivity.L) {
                    pinShortcutActivity.L = true;
                    on0 on0Var3 = ((jn0) ((rq3) pinShortcutActivity.d())).a;
                    pinShortcutActivity.M = new ki0(on0Var3.a.a);
                    pinShortcutActivity.N = (y02) on0Var3.p.get();
                    break;
                }
                break;
            default:
                PinWidgetActivity pinWidgetActivity = (PinWidgetActivity) la0Var2;
                if (!pinWidgetActivity.L) {
                    pinWidgetActivity.L = true;
                    on0 on0Var4 = ((jn0) ((tq3) pinWidgetActivity.d())).a;
                    pinWidgetActivity.M = new ki0(on0Var4.a.a);
                    pinWidgetActivity.N = (y02) on0Var4.p.get();
                    pinWidgetActivity.O = (gc5) on0Var4.l.get();
                    pinWidgetActivity.P = (yd5) on0Var4.C.get();
                    pinWidgetActivity.Q = (q12) on0Var4.A.get();
                    break;
                }
                break;
        }
    }
}
