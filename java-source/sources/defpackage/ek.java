package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ek implements qg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ ek(byte b) {
        this.o = b;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        d53 d53Var = d53.a;
        int i = 4;
        int i2 = 2;
        int i3 = 6;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                k33Var.getClass();
                d33Var.getClass();
                ar3 e = d33Var.e(((od0) obj3).a);
                int d0 = k33Var.d0(ik.u);
                int d02 = k33Var.d0(ik.v);
                int i4 = e.o;
                int i5 = e.p - d02;
                if (i5 < 0) {
                    i5 = 0;
                }
                break;
            case 1:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    mj.i(6, ih1Var, true);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((jm2) obj).getClass();
                if (ih1Var2.U(1 & intValue2, (intValue2 & 17) != 16)) {
                    mj.i(6, ih1Var2, false);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    ih1Var3.X();
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 17) != 16)) {
                    d52 i6 = uf2.i();
                    float[] fArr = qm.a;
                    r32.a(i6, null, th4.k(d53Var, 44.0f), 0L, ih1Var4, 432, 8);
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
            case 5:
                pg1 pg1Var = (pg1) obj;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                if ((intValue5 & 6) == 0) {
                    intValue5 |= ih1Var5.h(pg1Var) ? 4 : 2;
                }
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 19) != 18)) {
                    pg1Var.f(ih1Var5, Integer.valueOf(intValue5 & 14));
                    break;
                } else {
                    ih1Var5.X();
                    break;
                }
            case 6:
                pg1 pg1Var2 = (pg1) obj;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                if ((intValue6 & 6) == 0) {
                    intValue6 |= ih1Var6.h(pg1Var2) ? 4 : 2;
                }
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 19) != 18)) {
                    pg1Var2.f(ih1Var6, Integer.valueOf(intValue6 & 14));
                    break;
                } else {
                    ih1Var6.X();
                    break;
                }
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ge0 ge0Var = (ge0) obj;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                if ((intValue7 & 6) == 0) {
                    intValue7 |= ih1Var7.f(ge0Var) ? 4 : 2;
                }
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 19) != 18)) {
                    wz.a(b33.p(th4.e(th4.d(u42.E(d53Var, 0.0f, ie0.g, 1), 1.0f), ie0.f), ge0Var.c, e44.c), ih1Var7, 0);
                    break;
                } else {
                    ih1Var7.X();
                    break;
                }
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ih1 ih1Var8 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var8.U(intValue8 & 1, (intValue8 & 17) != 16)) {
                    ih1Var8.X();
                    break;
                }
                break;
            case 9:
                ih1 ih1Var9 = (ih1) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var9.U(intValue9 & 1, (intValue9 & 17) != 16)) {
                    nv4.b(ho4.d(2131755350, ih1Var9), null, b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var9, 384, 0, 262138);
                    break;
                } else {
                    ih1Var9.X();
                    break;
                }
            case 10:
                ih1 ih1Var10 = (ih1) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var10.U(intValue10 & 1, (intValue10 & 17) != 16)) {
                    ih1Var10.X();
                    break;
                }
                break;
            case 11:
                ih1 ih1Var11 = (ih1) obj2;
                int intValue11 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var11.U(intValue11 & 1, (intValue11 & 17) != 16)) {
                    ih1Var11.X();
                    break;
                }
                break;
            case w17.c /* 12 */:
                ih1 ih1Var12 = (ih1) obj2;
                int intValue12 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var12.U(intValue12 & 1, (intValue12 & 17) != 16)) {
                    ih1Var12.X();
                    break;
                }
                break;
            case 13:
                a00 a00Var = (a00) obj;
                ih1 ih1Var13 = (ih1) obj2;
                int intValue13 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue13 & 6) == 0) {
                    intValue13 |= ih1Var13.f(a00Var) ? 4 : 2;
                }
                if (ih1Var13.U(intValue13 & 1, (intValue13 & 19) != 18)) {
                    t61.g(a00Var, true, ih1Var13, (intValue13 & 14) | 48);
                    break;
                } else {
                    ih1Var13.X();
                    break;
                }
            case 14:
                a00 a00Var2 = (a00) obj;
                ih1 ih1Var14 = (ih1) obj2;
                int intValue14 = ((Integer) obj3).intValue();
                a00Var2.getClass();
                if ((intValue14 & 6) == 0) {
                    intValue14 |= ih1Var14.f(a00Var2) ? 4 : 2;
                }
                if (ih1Var14.U(intValue14 & 1, (intValue14 & 19) != 18)) {
                    t61.f(a00Var2, fb2.o, ih1Var14, (intValue14 & 14) | 48);
                    break;
                } else {
                    ih1Var14.X();
                    break;
                }
            case ho4.e /* 15 */:
                a00 a00Var3 = (a00) obj;
                ih1 ih1Var15 = (ih1) obj2;
                int intValue15 = ((Integer) obj3).intValue();
                a00Var3.getClass();
                if ((intValue15 & 6) == 0) {
                    intValue15 |= ih1Var15.f(a00Var3) ? 4 : 2;
                }
                if (ih1Var15.U(intValue15 & 1, (intValue15 & 19) != 18)) {
                    t61.k(a00Var3, true, ih1Var15, (intValue15 & 14) | 48);
                    break;
                } else {
                    ih1Var15.X();
                    break;
                }
            case 16:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                ih1 ih1Var16 = (ih1) obj2;
                int intValue16 = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (ih1Var16.U(intValue16 & 1, (intValue16 & 17) != 16)) {
                    y80 a = w80.a(new np(t61.L, true, new kp((byte) 0)), g70.B, ih1Var16, 6);
                    int hashCode = Long.hashCode(ih1Var16.T);
                    to3 l = ih1Var16.l();
                    g53 U = w70.U(ih1Var16, d53Var);
                    sb0.d.getClass();
                    ih1Var16.g0();
                    if (ih1Var16.S) {
                        ih1Var16.k(sf2Var);
                    } else {
                        ih1Var16.p0();
                    }
                    lo4.d(eb0Var4, ih1Var16, a);
                    lo4.d(eb0Var3, ih1Var16, l);
                    lo4.d(eb0Var2, ih1Var16, Integer.valueOf(hashCode));
                    lo4.c(ih1Var16);
                    lo4.d(eb0Var, ih1Var16, U);
                    ih1Var16.d0(-1915808979);
                    int i7 = 0;
                    while (i7 < i2) {
                        u44 a2 = t44.a(new np(t61.L, true, new kp((byte) 0)), g70.y, ih1Var16, i3);
                        int hashCode2 = Long.hashCode(ih1Var16.T);
                        to3 l2 = ih1Var16.l();
                        g53 U2 = w70.U(ih1Var16, d53Var);
                        sb0.d.getClass();
                        ih1Var16.g0();
                        if (ih1Var16.S) {
                            ih1Var16.k(sf2Var);
                        } else {
                            ih1Var16.p0();
                        }
                        lo4.d(eb0Var4, ih1Var16, a2);
                        lo4.d(eb0Var3, ih1Var16, l2);
                        lo4.d(eb0Var2, ih1Var16, Integer.valueOf(hashCode2));
                        lo4.c(ih1Var16);
                        lo4.d(eb0Var, ih1Var16, U2);
                        ih1Var16.d0(-1400689844);
                        int i8 = 0;
                        while (i8 < i) {
                            int i9 = i8;
                            wz.a(b33.p(th4.k(d53Var, t61.K), (i7 + i8) % 3 == 0 ? t61.c : t61.b, q44.a), ih1Var16, 0);
                            i8 = i9 + 1;
                            i = 4;
                        }
                        ih1Var16.q(false);
                        ih1Var16.q(true);
                        i7++;
                        i = 4;
                        i2 = 2;
                        i3 = 6;
                    }
                    ih1Var16.q(false);
                    ih1Var16.q(true);
                    break;
                } else {
                    ih1Var16.X();
                    break;
                }
            case 17:
                ih1 ih1Var17 = (ih1) obj2;
                int intValue17 = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (ih1Var17.U(intValue17 & 1, (intValue17 & 17) != 16)) {
                    g53 C = u42.C(b33.p(th4.d(d53Var, 1.0f), b80.b(0.3f, b80.b), e44.c), t61.M);
                    y80 a3 = w80.a(new np(t61.L, true, new kp((byte) 0)), g70.B, ih1Var17, 6);
                    int hashCode3 = Long.hashCode(ih1Var17.T);
                    to3 l3 = ih1Var17.l();
                    g53 U3 = w70.U(ih1Var17, C);
                    sb0.d.getClass();
                    ih1Var17.g0();
                    if (ih1Var17.S) {
                        ih1Var17.k(sf2Var);
                    } else {
                        ih1Var17.p0();
                    }
                    lo4.d(c53.t, ih1Var17, a3);
                    lo4.d(c53.s, ih1Var17, l3);
                    lo4.d(c53.u, ih1Var17, Integer.valueOf(hashCode3));
                    lo4.c(ih1Var17);
                    lo4.d(c53.r, ih1Var17, U3);
                    ih1Var17.d0(-1018334469);
                    for (int i10 = 0; i10 < 2; i10++) {
                        wz.a(b33.p(th4.e(th4.d(d53Var, 1.0f), t61.N), t61.b, q44.a(t61.O)), ih1Var17, 0);
                    }
                    ih1Var17.q(false);
                    ih1Var17.q(true);
                    break;
                } else {
                    ih1Var17.X();
                    break;
                }
            case 18:
                ih1 ih1Var18 = (ih1) obj2;
                int intValue18 = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (ih1Var18.U(intValue18 & 1, (intValue18 & 17) != 16)) {
                    wz.a(b33.p(th4.e(th4.m(d53Var, t61.P), t61.Q), t61.b, q44.a), ih1Var18, 0);
                    break;
                } else {
                    ih1Var18.X();
                    break;
                }
            case 19:
                ih1 ih1Var19 = (ih1) obj2;
                int intValue19 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (ih1Var19.U(intValue19 & 1, (intValue19 & 17) != 16)) {
                    nv4.b(ho4.d(2131756159, ih1Var19), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.c, ih1Var19, 0, 0, 131070);
                    nv4.b(ho4.d(2131756150, ih1Var19), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.g, ih1Var19, 0, 0, 131070);
                    break;
                } else {
                    ih1Var19.X();
                    break;
                }
            case 20:
                ih1 ih1Var20 = (ih1) obj2;
                int intValue20 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var20.U(intValue20 & 1, (intValue20 & 17) != 16)) {
                    nv4.b(ho4.d(2131756144, ih1Var20), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var20, 0, 0, 262142);
                    break;
                } else {
                    ih1Var20.X();
                    break;
                }
            case 21:
                ih1 ih1Var21 = (ih1) obj2;
                int intValue21 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var21.U(intValue21 & 1, (intValue21 & 17) != 16)) {
                    nv4.b(ho4.d(2131756148, ih1Var21), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var21, 0, 0, 262142);
                    break;
                } else {
                    ih1Var21.X();
                    break;
                }
            case 22:
                ih1 ih1Var22 = (ih1) obj2;
                int intValue22 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var22.U(intValue22 & 1, (intValue22 & 17) != 16)) {
                    ih1Var22.X();
                    break;
                }
                break;
            case 23:
                ih1 ih1Var23 = (ih1) obj2;
                int intValue23 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var23.U(intValue23 & 1, (intValue23 & 17) != 16)) {
                    nv4.b(ho4.d(2131755314, ih1Var23), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var23, 0, 0, 262142);
                    break;
                } else {
                    ih1Var23.X();
                    break;
                }
            case 24:
                ih1 ih1Var24 = (ih1) obj2;
                int intValue24 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var24.U(intValue24 & 1, (intValue24 & 17) != 16)) {
                    nv4.b(ho4.d(2131755312, ih1Var24), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var24, 0, 0, 262142);
                    break;
                } else {
                    ih1Var24.X();
                    break;
                }
            case 25:
                ih1 ih1Var25 = (ih1) obj2;
                int intValue25 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var25.U(intValue25 & 1, (intValue25 & 17) != 16)) {
                    nv4.b(ho4.d(2131755039, ih1Var25), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var25, 0, 0, 262142);
                    break;
                } else {
                    ih1Var25.X();
                    break;
                }
            case 26:
                ih1 ih1Var26 = (ih1) obj2;
                int intValue26 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var26.U(intValue26 & 1, (intValue26 & 17) != 16)) {
                    nv4.b(ho4.d(2131755043, ih1Var26), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var26, 0, 0, 262142);
                    break;
                } else {
                    ih1Var26.X();
                    break;
                }
            case 27:
                ih1 ih1Var27 = (ih1) obj2;
                int intValue27 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var27.U(intValue27 & 1, (intValue27 & 17) != 16)) {
                    nv4.b(ho4.d(2131755042, ih1Var27), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var27, 0, 0, 262142);
                    break;
                } else {
                    ih1Var27.X();
                    break;
                }
            case 28:
                ih1 ih1Var28 = (ih1) obj2;
                int intValue28 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var28.U(intValue28 & 1, (intValue28 & 17) != 16)) {
                    nv4.b(ho4.d(2131755186, ih1Var28), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var28, 0, 0, 131070);
                    break;
                } else {
                    ih1Var28.X();
                    break;
                }
            default:
                ih1 ih1Var29 = (ih1) obj2;
                int intValue29 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (ih1Var29.U(intValue29 & 1, (intValue29 & 17) != 16)) {
                    nv4.b(ho4.d(2131755179, ih1Var29), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.i, ih1Var29, 0, 0, 131070);
                    break;
                } else {
                    ih1Var29.X();
                    break;
                }
        }
        return t45Var;
    }
}
