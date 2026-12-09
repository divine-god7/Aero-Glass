package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qx1 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ w83 q;
    public final /* synthetic */ w83 r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ qx1(r12 r12Var, xf2 xf2Var, boolean z, k13 k13Var, ai0 ai0Var, gk2 gk2Var, fv0 fv0Var, w83 w83Var, w83 w83Var2, w83 w83Var3, w83 w83Var4) {
        this.s = r12Var;
        this.t = xf2Var;
        this.p = z;
        this.u = k13Var;
        this.v = ai0Var;
        this.w = gk2Var;
        this.x = fv0Var;
        this.q = w83Var;
        this.r = w83Var2;
        this.y = w83Var3;
        this.z = w83Var4;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        boolean z;
        yy1 yy1Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.r;
        w83 w83Var2 = this.q;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.v;
        Object obj8 = this.u;
        Object obj9 = this.t;
        Object obj10 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                r12 r12Var = (r12) obj10;
                xf2 xf2Var = (xf2) obj9;
                k13 k13Var = (k13) obj8;
                ai0 ai0Var = (ai0) obj7;
                gk2 gk2Var = (gk2) obj6;
                fv0 fv0Var = (fv0) obj5;
                w83 w83Var3 = (w83) obj4;
                w83 w83Var4 = (w83) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                byte b2 = 2;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    qt2 b3 = r12Var.b();
                    z8 z8Var = null;
                    if (b3 != null) {
                        if (ok4.b((fb5) w83Var2.getValue()) != null) {
                            b3 = null;
                        }
                        if (b3 != null) {
                            z8Var = b3.b;
                        }
                    }
                    z8 z8Var2 = z8Var;
                    ea5 ea5Var = new ea5(ok4.b((fb5) w83Var2.getValue()), ((Boolean) w83Var.getValue()).booleanValue(), (z95) w83Var3.getValue(), xf2Var.f0, xf2Var.y0, xf2Var.g0, this.p, xf2Var.h0);
                    Object P = ih1Var.P();
                    g70 g70Var = yb0.a;
                    if (P == g70Var) {
                        P = new uw1(w83Var4, b2);
                        ih1Var.m0(P);
                    }
                    bg1 bg1Var = (bg1) P;
                    boolean h = ih1Var.h(k13Var);
                    Object P2 = ih1Var.P();
                    if (h || P2 == g70Var) {
                        P2 = new sw1(k13Var, (byte) 1);
                        ih1Var.m0(P2);
                    }
                    zf1 zf1Var = (zf1) P2;
                    boolean h2 = ih1Var.h(ai0Var) | ih1Var.h(gk2Var);
                    Object P3 = ih1Var.P();
                    if (h2 || P3 == g70Var) {
                        P3 = new vj1(ai0Var, gk2Var, b2);
                        ih1Var.m0(P3);
                    }
                    bg1 bg1Var2 = (bg1) P3;
                    boolean h3 = ih1Var.h(ai0Var) | ih1Var.h(gk2Var);
                    Object P4 = ih1Var.P();
                    if (h3 || P4 == g70Var) {
                        P4 = new vj1(ai0Var, gk2Var, (byte) 3);
                        ih1Var.m0(P4);
                    }
                    bg1 bg1Var3 = (bg1) P4;
                    boolean h4 = ih1Var.h(ai0Var) | ih1Var.h(fv0Var) | ih1Var.h(gk2Var);
                    Object P5 = ih1Var.P();
                    if (h4 || P5 == g70Var) {
                        P5 = new rd((Object) ai0Var, (Object) fv0Var, (Object) gk2Var, (byte) 17);
                        ih1Var.m0(P5);
                    }
                    bg1 bg1Var4 = (bg1) P5;
                    boolean h5 = ih1Var.h(ai0Var) | ih1Var.h(gk2Var);
                    Object P6 = ih1Var.P();
                    if (h5 || P6 == g70Var) {
                        P6 = new vj1(ai0Var, gk2Var, (byte) 4);
                        ih1Var.m0(P6);
                    }
                    da5.d(ea5Var, bg1Var, zf1Var, bg1Var2, null, z8Var2, bg1Var3, bg1Var4, (bg1) P6, ih1Var, 48);
                    break;
                }
            default:
                bz3 bz3Var = (bz3) obj10;
                az3 az3Var = (az3) obj9;
                az3 az3Var2 = (az3) obj8;
                o01 o01Var = (o01) obj7;
                az3 az3Var3 = (az3) obj6;
                az3 az3Var4 = (az3) obj5;
                az3 az3Var5 = (az3) obj4;
                eg0 eg0Var = (eg0) obj3;
                float floatValue = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                float f = bz3Var.o + floatValue;
                bz3Var.o = f;
                boolean z2 = az3Var.o;
                boolean z3 = this.p;
                if (!z2 && !az3Var2.o && o01Var != null && !az3Var3.o && !z3 && f < 0.0f) {
                    az3Var.o = true;
                }
                if (!az3Var4.o) {
                    if (az3Var5.o) {
                        lm4 lm4Var = li5.a;
                        yy1Var = (yy1) w83Var2.getValue();
                    } else {
                        lm4 lm4Var2 = li5.a;
                        yy1Var = (yy1) w83Var.getValue();
                    }
                    if (yy1Var != yy1.r) {
                        z = false;
                        if (!az3Var.o && !az3Var2.o && eg0Var != null && !az3Var3.o && !z3 && bz3Var.o > 0.0f && z) {
                            az3Var2.o = true;
                        }
                        if (az3Var.o && o01Var != null) {
                            o01Var.a(floatValue);
                        }
                        if (az3Var2.o && eg0Var != null) {
                            eg0Var.a(floatValue);
                            break;
                        }
                    }
                }
                z = true;
                if (!az3Var.o) {
                    az3Var2.o = true;
                }
                if (az3Var.o) {
                    o01Var.a(floatValue);
                }
                if (az3Var2.o) {
                    eg0Var.a(floatValue);
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ qx1(bz3 bz3Var, az3 az3Var, az3 az3Var2, o01 o01Var, az3 az3Var3, boolean z, az3 az3Var4, az3 az3Var5, eg0 eg0Var, w83 w83Var, w83 w83Var2) {
        this.s = bz3Var;
        this.t = az3Var;
        this.u = az3Var2;
        this.v = o01Var;
        this.w = az3Var3;
        this.p = z;
        this.x = az3Var4;
        this.y = az3Var5;
        this.z = eg0Var;
        this.q = w83Var;
        this.r = w83Var2;
    }
}
