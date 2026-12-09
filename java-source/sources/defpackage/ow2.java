package defpackage;

import android.app.KeyguardManager;
import com.siddastic.launcher.lock.LockScreenActivity;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ow2 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ hn4 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ hn4 u;
    public final /* synthetic */ hn4 v;

    public /* synthetic */ ow2(Object obj, Object obj2, Object obj3, Object obj4, hn4 hn4Var, hn4 hn4Var2, hn4 hn4Var3, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
        this.p = hn4Var;
        this.u = hn4Var2;
        this.v = hn4Var3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        r12 r12Var;
        m95 m95Var;
        long j;
        boolean z;
        ?? r4;
        ?? r42;
        j81 wi4Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        hn4 hn4Var = this.v;
        hn4 hn4Var2 = this.u;
        Object obj3 = this.t;
        Object obj4 = this.s;
        Object obj5 = this.r;
        Object obj6 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                r12 r12Var2 = (r12) obj6;
                xf2 xf2Var = (xf2) obj5;
                boolean z2 = xf2Var.m0;
                LockScreenActivity lockScreenActivity = (LockScreenActivity) obj4;
                gr4 gr4Var = lockScreenActivity.y0;
                KeyguardManager keyguardManager = (KeyguardManager) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i = LockScreenActivity.z0;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    c81 c81Var = th4.c;
                    i33 c = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, c81Var);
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
                    or4.d(r12Var2, c81Var, 0.0f, false, ih1Var, 48, 12);
                    if (z2 || lockScreenActivity.r()) {
                        ih1Var.d0(991569245);
                        fv0 fv0Var = lockScreenActivity.P;
                        if (fv0Var == null) {
                            x92.g0("depthCutouts");
                            throw null;
                        }
                        iz3 iz3Var = fv0.m;
                        m95 c2 = um6.c(r12Var2, fv0Var, 0.0f, null, ih1Var, 448, 8);
                        r12Var = r12Var2;
                        ih1Var.q(false);
                        m95Var = c2;
                    } else {
                        ih1Var.d0(991687820);
                        ih1Var.q(false);
                        m95Var = null;
                        r12Var = r12Var2;
                    }
                    b80 b80Var = (b80) this.p.getValue();
                    long j2 = b80Var != null ? b80Var.a : b80.d;
                    boolean r = lockScreenActivity.r();
                    Object obj7 = yb0.a;
                    if (r) {
                        ih1Var.d0(991958016);
                        boolean booleanValue = ((Boolean) gr4Var.getValue()).booleanValue();
                        cz2 cz2Var = xf2Var.l0;
                        si1 a = r12Var.a();
                        boolean booleanValue2 = ((Boolean) lockScreenActivity.n0.getValue()).booleanValue();
                        ab0 I = d7.I(-1926316479, new pw2(r12Var, (byte) 0), ih1Var);
                        boolean h = ih1Var.h(lockScreenActivity);
                        Object P = ih1Var.P();
                        if (h || P == obj7) {
                            P = new rw2(lockScreenActivity, (byte) 1);
                            ih1Var.m0(P);
                        }
                        bg1 bg1Var = (bg1) P;
                        boolean h2 = ih1Var.h(lockScreenActivity);
                        Object P2 = ih1Var.P();
                        if (h2 || P2 == obj7) {
                            P2 = new qw2(lockScreenActivity, (byte) 6);
                            ih1Var.m0(P2);
                        }
                        zf1 zf1Var = (zf1) P2;
                        Boolean valueOf = Boolean.valueOf(z2);
                        boolean h3 = ih1Var.h(lockScreenActivity);
                        Object P3 = ih1Var.P();
                        if (h3 || P3 == obj7) {
                            P3 = new rw2(lockScreenActivity, (byte) 2);
                            ih1Var.m0(P3);
                        }
                        sx2.d(cz2Var, a, j2, I, bg1Var, zf1Var, null, booleanValue2, m95Var, booleanValue, valueOf, (bg1) P3, ih1Var, 3072);
                        r4 = 0;
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(993953300);
                        boolean booleanValue3 = ((Boolean) gr4Var.getValue()).booleanValue();
                        si1 a2 = r12Var.a();
                        List list = (List) hn4Var2.getValue();
                        zb3 zb3Var = (zb3) hn4Var.getValue();
                        if (keyguardManager == null || !keyguardManager.isDeviceSecure()) {
                            j = j2;
                            z = false;
                        } else {
                            j = j2;
                            z = true;
                        }
                        boolean booleanValue4 = ((Boolean) lockScreenActivity.s0.getValue()).booleanValue();
                        boolean h4 = ih1Var.h(lockScreenActivity);
                        Object P4 = ih1Var.P();
                        if (h4 || P4 == obj7) {
                            P4 = new qw2(lockScreenActivity, (byte) 7);
                            ih1Var.m0(P4);
                        }
                        zf1 zf1Var2 = (zf1) P4;
                        boolean h5 = ih1Var.h(lockScreenActivity);
                        Object P5 = ih1Var.P();
                        if (h5 || P5 == obj7) {
                            P5 = new rw2(lockScreenActivity, (byte) 3);
                            ih1Var.m0(P5);
                        }
                        bg1 bg1Var2 = (bg1) P5;
                        boolean h6 = ih1Var.h(lockScreenActivity);
                        Object P6 = ih1Var.P();
                        if (h6 || P6 == obj7) {
                            P6 = new rw2(lockScreenActivity, (byte) 4);
                            ih1Var.m0(P6);
                        }
                        bg1 bg1Var3 = (bg1) P6;
                        boolean h7 = ih1Var.h(lockScreenActivity);
                        Object P7 = ih1Var.P();
                        if (h7 || P7 == obj7) {
                            P7 = new qw2(lockScreenActivity, (byte) 8);
                            ih1Var.m0(P7);
                        }
                        zf1 zf1Var3 = (zf1) P7;
                        boolean h8 = ih1Var.h(lockScreenActivity);
                        Object P8 = ih1Var.P();
                        if (h8 || P8 == obj7) {
                            P8 = new qw2(lockScreenActivity, (byte) 9);
                            ih1Var.m0(P8);
                        }
                        zf1 zf1Var4 = (zf1) P8;
                        boolean h9 = ih1Var.h(lockScreenActivity);
                        Object P9 = ih1Var.P();
                        if (h9 || P9 == obj7) {
                            P9 = new qw2(lockScreenActivity, (byte) 10);
                            ih1Var.m0(P9);
                        }
                        zf1 zf1Var5 = (zf1) P9;
                        boolean h10 = ih1Var.h(lockScreenActivity);
                        Object P10 = ih1Var.P();
                        if (h10 || P10 == obj7) {
                            P10 = new qw2(lockScreenActivity, (byte) 0);
                            ih1Var.m0(P10);
                        }
                        zf1 zf1Var6 = (zf1) P10;
                        boolean h11 = ih1Var.h(lockScreenActivity);
                        Object P11 = ih1Var.P();
                        if (h11 || P11 == obj7) {
                            P11 = new qw2(lockScreenActivity, (byte) 1);
                            ih1Var.m0(P11);
                        }
                        zf1 zf1Var7 = (zf1) P11;
                        boolean h12 = ih1Var.h(lockScreenActivity);
                        Object P12 = ih1Var.P();
                        if (h12 || P12 == obj7) {
                            P12 = new qw2(lockScreenActivity, (byte) 2);
                            ih1Var.m0(P12);
                        }
                        zf1 zf1Var8 = (zf1) P12;
                        boolean h13 = ih1Var.h(lockScreenActivity);
                        Object P13 = ih1Var.P();
                        if (h13 || P13 == obj7) {
                            P13 = new qw2(lockScreenActivity, (byte) 3);
                            ih1Var.m0(P13);
                        }
                        zf1 zf1Var9 = (zf1) P13;
                        boolean h14 = ih1Var.h(lockScreenActivity);
                        Object P14 = ih1Var.P();
                        if (h14 || P14 == obj7) {
                            P14 = new rw2(lockScreenActivity, (byte) 0);
                            ih1Var.m0(P14);
                        }
                        bg1 bg1Var4 = (bg1) P14;
                        boolean h15 = ih1Var.h(lockScreenActivity);
                        Object P15 = ih1Var.P();
                        if (h15 || P15 == obj7) {
                            P15 = new qw2(lockScreenActivity, (byte) 4);
                            ih1Var.m0(P15);
                        }
                        zf1 zf1Var10 = (zf1) P15;
                        boolean h16 = ih1Var.h(lockScreenActivity);
                        Object P16 = ih1Var.P();
                        if (h16 || P16 == obj7) {
                            P16 = new qw2(lockScreenActivity, (byte) 5);
                            ih1Var.m0(P16);
                        }
                        bz2.h(a2, list, zb3Var, z, booleanValue4, new mw2(zf1Var2, bg1Var2, bg1Var3, zf1Var3, zf1Var4, zf1Var5, zf1Var6, zf1Var7, zf1Var8, zf1Var9, bg1Var4, zf1Var10, (zf1) P16), null, j, m95Var, xf2Var.l0, d7.I(-289381964, new my2(r12Var, lockScreenActivity, (byte) 15), ih1Var), null, lockScreenActivity.d0.h(), lockScreenActivity.f0.h(), xf2Var.n0, booleanValue3, ih1Var, 0, 48, 4672);
                        r4 = 0;
                        ih1Var.q(false);
                    }
                    if (lockScreenActivity.r()) {
                        ih1Var.d0(998131728);
                    } else {
                        ih1Var.d0(447837686);
                        y50.b(xf2Var.R, r12Var.a(), null, ih1Var, r4);
                    }
                    ih1Var.q(r4);
                    boolean booleanValue5 = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
                    float f = lockScreenActivity.s() ? 1.0f : 0.0f;
                    if (!lockScreenActivity.s() || booleanValue5) {
                        r42 = 0;
                        wi4Var = new wi4();
                    } else {
                        r42 = 0;
                        wi4Var = or4.m0(600, 0, null, 6);
                    }
                    hn4 b2 = te.b(f, wi4Var, "lockDark", ih1Var, 3072, 20);
                    if (((Number) b2.getValue()).floatValue() > 0.0f) {
                        ih1Var.d0(998640593);
                        boolean f2 = ih1Var.f(b2);
                        Object P17 = ih1Var.P();
                        if (f2 || P17 == obj7) {
                            P17 = new dl(b2, (byte) 5);
                            ih1Var.m0(P17);
                        }
                        wz.a(b33.p(n63.C(c81Var, (bg1) P17), b80.b, e44.c), ih1Var, r42);
                        ih1Var.q(r42);
                    } else {
                        ih1Var.d0(998977904);
                        ih1Var.q(r42);
                    }
                    ih1Var.q(true);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            default:
                kf2 kf2Var = (kf2) obj;
                kf2Var.getClass();
                tj5.p((y4) obj6, (jk5) obj5, (qg1) obj4, (zf1) obj3, this.p, (w83) hn4Var2, (w83) hn4Var, kf2Var, v61.r, (vy3) obj2, 3072);
                return t45Var;
        }
    }
}
