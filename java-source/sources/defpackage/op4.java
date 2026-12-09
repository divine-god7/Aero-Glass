package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class op4 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;

    public /* synthetic */ op4(String str) {
        this.o = (byte) 0;
        this.p = str;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        g70 g70Var = yb0.a;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    g53 V = kp0.V(th4.c, "subjectSearch");
                    String str = this.p;
                    boolean f = ih1Var.f(str);
                    Object P = ih1Var.P();
                    if (f || P == g70Var) {
                        P = new ab2(str, (byte) 13);
                        ih1Var.m0(P);
                    }
                    pp4.a(va4.b(V, false, (bg1) P), ih1Var, 0);
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((yf) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    iw4 iw4Var = uo.e;
                    g53 E = u42.E(d53Var, ik.i + ik.j, 0.0f, 2);
                    Object P2 = ih1Var2.P();
                    if (P2 == g70Var) {
                        P2 = new w5((byte) 19);
                        ih1Var2.m0(P2);
                    }
                    nv4.b(this.p, va4.b(E, false, (bg1) P2), 0L, 0L, 0L, new vs4(3), 0L, 2, false, 1, 0, iw4Var, ih1Var2, 0, 24960, 109564);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    ih1Var3.X();
                    break;
                } else {
                    nv4.b(this.p, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.f, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var3, 0, 0, 131070);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var4.U(intValue4 & 1, (intValue4 & 17) != 16)) {
                    ih1Var4.X();
                    break;
                } else {
                    nv4.b(this.p, th4.r(d53Var, 1), b80.d, 0L, 0L, new vs4(3), 0L, 0, false, 1, 0, uo.f, ih1Var4, 432, 27648, 105464);
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                a00 a00Var = (a00) obj;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue5 & 6) == 0) {
                    intValue5 |= ih1Var5.f(a00Var) ? 4 : 2;
                }
                if (!ih1Var5.U(intValue5 & 1, (intValue5 & 19) != 18)) {
                    ih1Var5.X();
                    break;
                } else {
                    iw4 iw4Var2 = bz2.F;
                    g53 a = a00Var.a(d53Var, g70.w);
                    float f2 = bz2.z;
                    nv4.b(this.p, u42.G(a, f2, 0.0f, f2, bz2.H, 2), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4Var2, ih1Var5, 0, 12607872, 110588);
                    break;
                }
            case 5:
                ih1 ih1Var6 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (!ih1Var6.U(intValue6 & 1, (intValue6 & 17) != 16)) {
                    ih1Var6.X();
                    break;
                } else {
                    nv4.b(this.p, null, 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.e, ih1Var6, 0, 0, 130046);
                    break;
                }
            case 6:
                ih1 ih1Var7 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (!ih1Var7.U(intValue7 & 1, (intValue7 & 17) != 16)) {
                    ih1Var7.X();
                    break;
                } else {
                    nv4.b(this.p, null, 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.e, ih1Var7, 0, 0, 130046);
                    break;
                }
            default:
                ih1 ih1Var8 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                ((w44) obj).getClass();
                if (!ih1Var8.U(intValue8 & 1, (intValue8 & 17) != 16)) {
                    ih1Var8.X();
                    break;
                } else {
                    nv4.b(this.p, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var8, 0, 0, 262142);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ op4(String str, byte b) {
        this.o = b;
        this.p = str;
    }
}
