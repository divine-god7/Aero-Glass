package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xk4 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ bm4 p;
    public final /* synthetic */ nu q;
    public final /* synthetic */ s32 r;

    public /* synthetic */ xk4(nu nuVar, bm4 bm4Var, s32 s32Var) {
        this.q = nuVar;
        this.p = bm4Var;
        this.r = s32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = yb0.a;
        s32 s32Var = this.r;
        nu nuVar = this.q;
        bm4 bm4Var = this.p;
        byte b2 = 0;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String d = ho4.d(2131756077, ih1Var);
                    boolean f = ih1Var.f(nuVar) | ih1Var.f(bm4Var);
                    Object P = ih1Var.P();
                    if (f || P == obj3) {
                        P = new uk4(nuVar, bm4Var, (byte) 2);
                        ih1Var.m0(P);
                    }
                    xf6.j(d, (zf1) P, null, null, true, false, false, null, null, null, d7.I(1370645384, new bl4(bm4Var, s32Var, (byte) 0), ih1Var), ih1Var, 24576, 1004);
                    if (bm4Var.e) {
                        ih1Var.d0(-2059029099);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(-2059221299);
                        xf6.j(ho4.d(2131756050, ih1Var), (zf1) nuVar.h, null, null, false, false, false, null, null, null, ry5.d, ih1Var, 0, 1020);
                        ih1Var.q(false);
                    }
                } else {
                    ih1Var.X();
                }
                return t45Var;
            default:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    int i = 0;
                    for (Object obj4 : bm4Var.d) {
                        int i2 = i + 1;
                        if (i < 0) {
                            w70.g0();
                            throw null;
                        }
                        af1 af1Var = (af1) obj4;
                        Object P2 = ih1Var2.P();
                        if (P2 == obj3) {
                            P2 = ux5.x(vy3.e);
                            ih1Var2.m0(P2);
                        }
                        w83 w83Var = (w83) P2;
                        String str = af1Var.c;
                        String str2 = af1Var.d;
                        boolean z = i == 0 ? 1 : b2;
                        Object P3 = ih1Var2.P();
                        if (P3 == obj3) {
                            P3 = new he4(w83Var, (byte) 4);
                            ih1Var2.m0(P3);
                        }
                        g53 V = kp0.V(d7.F(d53.a, (bg1) P3), "spotlightPinned");
                        boolean f2 = ih1Var2.f(nuVar) | ih1Var2.f(af1Var);
                        Object P4 = ih1Var2.P();
                        if (f2 || P4 == obj3) {
                            P4 = new yk4(nuVar, af1Var, w83Var, b2);
                            ih1Var2.m0(P4);
                        }
                        zf1 zf1Var = (zf1) P4;
                        boolean f3 = ih1Var2.f(nuVar) | ih1Var2.f(af1Var);
                        Object P5 = ih1Var2.P();
                        if (f3 || P5 == obj3) {
                            P5 = new yk4(nuVar, af1Var, w83Var, (byte) 1);
                            ih1Var2.m0(P5);
                        }
                        xf6.j(str, zf1Var, V, str2, z, false, true, null, null, (zf1) P5, d7.I(-308868426, new zk4(af1Var, s32Var, (byte) 0), ih1Var2), ih1Var2, 1573248, 416);
                        i = i2;
                        b2 = 0;
                    }
                } else {
                    ih1Var2.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ xk4(bm4 bm4Var, nu nuVar, s32 s32Var) {
        this.p = bm4Var;
        this.q = nuVar;
        this.r = s32Var;
    }
}
