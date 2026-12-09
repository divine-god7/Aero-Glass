package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ps0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;

    public /* synthetic */ ps0(fu0 fu0Var, byte b) {
        this.o = b;
        this.p = fu0Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        fu0 fu0Var = this.p;
        g70 g70Var = yb0.a;
        t45 t45Var = t45.a;
        int i = 0;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    mt0.g(this.p, "19", 18.0f, 18.0f, 50.0f, null, qe1.s, 0L, null, 0, ih1Var, 1600944, 464);
                    c81 c81Var = th4.c;
                    Object P = ih1Var.P();
                    if (P == g70Var) {
                        P = new vm0((byte) 28);
                        ih1Var.m0(P);
                    }
                    ik4.a(ih1Var, d7.p(c81Var, (bg1) P));
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    c81 c81Var2 = th4.c;
                    Object P2 = ih1Var2.P();
                    if (P2 == g70Var) {
                        P2 = new vm0((byte) 29);
                        ih1Var2.m0(P2);
                    }
                    ik4.a(ih1Var2, d7.p(c81Var2, (bg1) P2));
                    mt0.d(this.p, (d52) uf2.q0.getValue(), 66.0f, 66.0f, 34.0f, null, 0L, ih1Var2, 28032, 48);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    c81 c81Var3 = th4.c;
                    Object P3 = ih1Var3.P();
                    if (P3 == g70Var) {
                        P3 = new at0(b2);
                        ih1Var3.m0(P3);
                    }
                    ik4.a(ih1Var3, d7.p(c81Var3, (bg1) P3));
                    for (Object obj4 : w70.R((d52) uf2.K.getValue(), (d52) uf2.I.getValue(), uf2.h())) {
                        int i2 = i + 1;
                        if (i < 0) {
                            w70.g0();
                            throw null;
                        }
                        mt0.d(this.p, (d52) obj4, (i * 44.0f) + 16.0f, 112.0f, 22.0f, null, 0L, ih1Var3, 27648, 48);
                        i = i2;
                    }
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 17) != 16)) {
                    float f = fu0Var.a;
                    float f2 = 8.0f * f;
                    d53 d53Var = d53.a;
                    g53 k = th4.k(ux5.z(d53Var, f2, f2), 52.0f * f);
                    Object P4 = ih1Var4.P();
                    if (P4 == g70Var) {
                        P4 = new at0(r3);
                        ih1Var4.m0(P4);
                    }
                    g53 p = d7.p(k, (bg1) P4);
                    i33 c = wz.c(g70.t, false);
                    int hashCode = Long.hashCode(ih1Var4.T);
                    to3 l = ih1Var4.l();
                    g53 U = w70.U(ih1Var4, p);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(gl2.g0);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, c);
                    lo4.d(c53.s, ih1Var4, l);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U);
                    r32.a(uf2.j(), null, th4.k(d53Var, 24.0f * f), b80.d, ih1Var4, 3120, 0);
                    ih1Var4.q(true);
                    c81 c81Var4 = th4.c;
                    Object P5 = ih1Var4.P();
                    if (P5 == g70Var) {
                        P5 = new at0((byte) 3);
                        ih1Var4.m0(P5);
                    }
                    ik4.a(ih1Var4, d7.p(c81Var4, (bg1) P5));
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ih1 ih1Var5 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 17) != 16)) {
                    d52 d52Var = (d52) uf2.F0.getValue();
                    fu0 fu0Var2 = this.p;
                    mt0.d(fu0Var2, d52Var, 18.0f, 18.0f, 36.0f, null, 0L, ih1Var5, 28032, 48);
                    mt0.g(fu0Var2, "18°", 18.0f, 54.0f, 46.0f, null, qe1.s, 0L, null, 0, ih1Var5, 1600944, 464);
                    c81 c81Var5 = th4.c;
                    Object P6 = ih1Var5.P();
                    if (P6 == g70Var) {
                        P6 = new at0(false ? (byte) 1 : (byte) 0);
                        ih1Var5.m0(P6);
                    }
                    ik4.a(ih1Var5, d7.p(c81Var5, (bg1) P6));
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case 5:
                ih1 ih1Var6 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 17) != 16)) {
                    c81 c81Var6 = th4.c;
                    boolean f3 = ih1Var6.f(fu0Var);
                    Object P7 = ih1Var6.P();
                    if (f3 || P7 == g70Var) {
                        P7 = new bs0(fu0Var, (byte) 2);
                        ih1Var6.m0(P7);
                    }
                    ik4.a(ih1Var6, d7.q(c81Var6, (bg1) P7));
                } else {
                    ih1Var6.X();
                }
                return t45Var;
            case 6:
                ih1 ih1Var7 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 17) != 16)) {
                    d52 d52Var2 = (d52) uf2.F0.getValue();
                    fu0 fu0Var3 = this.p;
                    mt0.d(fu0Var3, d52Var2, 18.0f, 18.0f, 34.0f, null, 0L, ih1Var7, 28032, 48);
                    mt0.g(fu0Var3, "18°", 18.0f, 52.0f, 44.0f, null, qe1.s, 0L, null, 0, ih1Var7, 1600944, 464);
                    c81 c81Var7 = th4.c;
                    Object P8 = ih1Var7.P();
                    if (P8 == g70Var) {
                        P8 = new at0((byte) 10);
                        ih1Var7.m0(P8);
                    }
                    ik4.a(ih1Var7, d7.p(c81Var7, (bg1) P8));
                } else {
                    ih1Var7.X();
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ih1 ih1Var8 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var8.U(intValue8 & 1, (intValue8 & 17) != 16)) {
                    boolean f4 = ih1Var8.f(fu0Var);
                    Object P9 = ih1Var8.P();
                    if (f4 || P9 == g70Var) {
                        P9 = new js0(fu0Var, (byte) 1);
                        ih1Var8.m0(P9);
                    }
                    mt0.h(fu0Var, (zf1) P9, null, ih1Var8, 0);
                } else {
                    ih1Var8.X();
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ih1 ih1Var9 = (ih1) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var9.U(intValue9 & 1, (intValue9 & 17) != 16)) {
                    mt0.d(this.p, uf2.m(), 15.84f, 12.76f, 18.48f, null, 0L, ih1Var9, 0, 48);
                    bx5.a.f(ih1Var9, 0);
                } else {
                    ih1Var9.X();
                }
                return t45Var;
            case 9:
                ih1 ih1Var10 = (ih1) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var10.U(intValue10 & 1, (intValue10 & 17) != 16)) {
                    mt0.d(this.p, (d52) uf2.R.getValue(), 0.0f, 0.0f, 20.0f, null, 0L, ih1Var10, 28032, 48);
                } else {
                    ih1Var10.X();
                }
                return t45Var;
            default:
                a00 a00Var = (a00) obj;
                ih1 ih1Var11 = (ih1) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue11 & 6) == 0) {
                    intValue11 |= ih1Var11.f(a00Var) ? (byte) 4 : (byte) 2;
                }
                if (ih1Var11.U(intValue11 & 1, (intValue11 & 19) != 18)) {
                    t61.a(a00Var, o50.o, fu0Var.b, ih1Var11, (intValue11 & 14) | 48);
                } else {
                    ih1Var11.X();
                }
                return t45Var;
        }
    }
}
