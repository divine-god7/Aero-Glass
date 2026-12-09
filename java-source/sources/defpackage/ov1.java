package defpackage;

import android.content.Context;
import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ov1 implements jd3 {
    public final /* synthetic */ HomeActivity a;

    public ov1(HomeActivity homeActivity) {
        this.a = homeActivity;
    }

    @Override // defpackage.jd3
    public final void a(la0 la0Var) {
        HomeActivity homeActivity = this.a;
        if (homeActivity.L) {
            return;
        }
        homeActivity.L = true;
        on0 on0Var = ((jn0) ((ry1) homeActivity.d())).a;
        u7 u7Var = on0Var.a;
        homeActivity.N = (la5) on0Var.c.get();
        homeActivity.O = (gk2) on0Var.d.get();
        homeActivity.P = (dx4) on0Var.z.get();
        homeActivity.Q = new u7(u7Var.a, false);
        homeActivity.R = (y02) on0Var.p.get();
        homeActivity.S = (gc5) on0Var.l.get();
        homeActivity.T = (q12) on0Var.A.get();
        homeActivity.U = (kc5) on0Var.m.get();
        homeActivity.V = (fv0) on0Var.w.get();
        homeActivity.W = (x33) on0Var.B.get();
        homeActivity.X = (xb3) on0Var.r.get();
        homeActivity.Y = (yd5) on0Var.C.get();
        homeActivity.Z = new k8(u7Var.a, co0.a());
        homeActivity.a0 = new k8(u7Var.a, co0.a());
        homeActivity.b0 = (x10) on0Var.s.get();
        homeActivity.c0 = (io3) on0Var.e.get();
        homeActivity.d0 = (jf2) on0Var.j.get();
        homeActivity.e0 = (y4) on0Var.D.get();
        homeActivity.j0 = (zn) on0Var.E.get();
        homeActivity.k0 = (sg3) on0Var.F.get();
        Context context = u7Var.a;
        homeActivity.l0 = new q72(context, co0.a(), (byte) 2);
        homeActivity.m0 = new c23(context, (byte) 1);
        homeActivity.n0 = on0Var.c();
        homeActivity.o0 = (gx2) on0Var.t.get();
        homeActivity.p0 = (et2) on0Var.u.get();
        homeActivity.q0 = (ya5) on0Var.q.get();
        homeActivity.r0 = new k5((y02) on0Var.p.get(), (gk2) on0Var.d.get(), (la5) on0Var.c.get(), context, co0.a());
        homeActivity.s0 = (la3) on0Var.J.get();
    }
}
