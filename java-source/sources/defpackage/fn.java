package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fn extends c85 {
    public final l14 b;
    public final k5 c;
    public final zf1 d;
    public final f44 e;
    public final y02 f;
    public final fd g;
    public final kn4 h;
    public final ay3 i;
    public final ay3 j;

    public fn(gp gpVar, zn znVar, rn rnVar, l14 l14Var, k5 k5Var, f44 f44Var, gk2 gk2Var, y02 y02Var) {
        gpVar.getClass();
        znVar.getClass();
        rnVar.getClass();
        k5Var.getClass();
        gk2Var.getClass();
        y02Var.getClass();
        vm vmVar = vm.v;
        ha1 ha1Var = gk2Var.b;
        fd fdVar = new fd(ha1Var, (byte) 1);
        fd fdVar2 = new fd(ha1Var, (byte) 2);
        this.b = l14Var;
        this.c = k5Var;
        this.d = vmVar;
        this.e = f44Var;
        this.f = y02Var;
        this.g = fdVar2;
        kn4 f = o35.f("");
        this.h = f;
        zm zmVar = new zm(new ya1(y02Var.p, (byte) 1), (byte) 0);
        ya1 ya1Var = new ya1(gpVar.g, (byte) 1);
        ra1 ra1Var = znVar.d;
        ha1 H = b33.H(new va1(new ha1[]{ya1Var, ra1Var, f, zmVar}, new en(this, rnVar, null), (byte) 1), vw0.a);
        i70 D = x92.D(this);
        fn4 fn4Var = new fn4(5000L, Long.MAX_VALUE);
        Set Q0 = v70.Q0(kf2.t);
        gi4 gi4Var = gi4.p;
        this.i = or4.d0(H, D, fn4Var, new um(gi4Var, "", gi4Var, Q0));
        this.j = or4.d0(fdVar, x92.D(this), new fn4(5000L, Long.MAX_VALUE), Boolean.TRUE);
    }
}
