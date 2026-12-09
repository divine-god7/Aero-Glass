package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class l60 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;

    public /* synthetic */ l60(bg1 bg1Var, byte b) {
        this.o = b;
        this.p = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        d53 d53Var = d53.a;
        Object obj3 = yb0.a;
        float f = 0.0f;
        int i = 0;
        bg1 bg1Var = this.p;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String d = ho4.d(2131755162, ih1Var);
                    boolean f2 = ih1Var.f(bg1Var);
                    Object P = ih1Var.P();
                    Object obj4 = P;
                    if (f2 || P == obj3) {
                        Object hiVar = new hi(bg1Var, (byte) 4);
                        ih1Var.m0(hiVar);
                        obj4 = hiVar;
                    }
                    vl1.a(d, (zf1) obj4, null, false, false, ih1Var, 0, 28);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    String d2 = ho4.d(2131755609, ih1Var2);
                    g53 V = kp0.V(d53Var, "homeScreenGestures");
                    boolean f3 = ih1Var2.f(bg1Var);
                    Object P2 = ih1Var2.P();
                    Object obj5 = P2;
                    if (f3 || P2 == obj3) {
                        Object hiVar2 = new hi(bg1Var, (byte) 6);
                        ih1Var2.m0(hiVar2);
                        obj5 = hiVar2;
                    }
                    vl1.c(d2, V, null, (zf1) obj5, true, null, 0L, null, null, ih1Var2, 24624, 484);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                hm0.j(bg1Var, (ih1) obj, e44.Z(1));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t24 t24Var = (t24) obj;
                Float f4 = (Float) obj2;
                f4.floatValue();
                t24Var.getClass();
                float floatValue = 1.0f - (((Number) bg1Var.k(f4)).floatValue() * 0.06f);
                t24Var.p(floatValue);
                t24Var.q(floatValue);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t24 t24Var2 = (t24) obj;
                Float f5 = (Float) obj2;
                f5.floatValue();
                t24Var2.getClass();
                t24Var2.c(((Number) bg1Var.k(f5)).floatValue() * 0.88f);
                return t45Var;
            case 5:
                t24 t24Var3 = (t24) obj;
                Float f6 = (Float) obj2;
                f6.floatValue();
                t24Var3.getClass();
                t24Var3.c(((Number) bg1Var.k(f6)).floatValue());
                return t45Var;
            case 6:
                t24 t24Var4 = (t24) obj;
                Float f7 = (Float) obj2;
                f7.floatValue();
                t24Var4.getClass();
                float floatValue2 = ((Number) bg1Var.k(f7)).floatValue();
                t24Var4.p(floatValue2);
                t24Var4.q(floatValue2);
                t24Var4.c(b33.x(floatValue2, 0.0f, 1.0f));
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                t24 t24Var5 = (t24) obj;
                Float f8 = (Float) obj2;
                f8.floatValue();
                t24Var5.getClass();
                t24Var5.c(b33.x(((Number) bg1Var.k(f8)).floatValue(), 0.0f, 1.0f));
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                t24 t24Var6 = (t24) obj;
                Float f9 = (Float) obj2;
                f9.floatValue();
                t24Var6.getClass();
                t24Var6.c(((Number) bg1Var.k(f9)).floatValue());
                return t45Var;
            case 9:
                t24 t24Var7 = (t24) obj;
                Float f10 = (Float) obj2;
                float floatValue3 = f10.floatValue();
                t24Var7.getClass();
                if (((Number) bg1Var.k(f10)).floatValue() > 0.9f && ((int) (floatValue3 / 500.0f)) % 2 == 0) {
                    f = 1.0f;
                }
                t24Var7.c(f);
                return t45Var;
            case 10:
                t24 t24Var8 = (t24) obj;
                Float f11 = (Float) obj2;
                f11.floatValue();
                t24Var8.getClass();
                t24Var8.c(1.0f - (((Number) bg1Var.k(f11)).floatValue() * 0.6f));
                return t45Var;
            case 11:
                t24 t24Var9 = (t24) obj;
                Float f12 = (Float) obj2;
                f12.floatValue();
                t24Var9.getClass();
                t24Var9.c(((Number) bg1Var.k(f12)).floatValue());
                return t45Var;
            case w17.c /* 12 */:
                t24 t24Var10 = (t24) obj;
                Float f13 = (Float) obj2;
                f13.floatValue();
                t24Var10.getClass();
                t24Var10.c(((Number) bg1Var.k(f13)).floatValue());
                return t45Var;
            case 13:
                t24 t24Var11 = (t24) obj;
                Float f14 = (Float) obj2;
                f14.floatValue();
                t24Var11.getClass();
                t24Var11.c(((Number) bg1Var.k(f14)).floatValue() * 0.55f);
                return t45Var;
            case 14:
                t24 t24Var12 = (t24) obj;
                Float f15 = (Float) obj2;
                f15.floatValue();
                t24Var12.getClass();
                t24Var12.c(((Number) bg1Var.k(f15)).floatValue());
                return t45Var;
            case ho4.e /* 15 */:
                t24 t24Var13 = (t24) obj;
                Float f16 = (Float) obj2;
                f16.floatValue();
                t24Var13.getClass();
                t24Var13.c(((Number) bg1Var.k(f16)).floatValue());
                return t45Var;
            case 16:
                t24 t24Var14 = (t24) obj;
                Float f17 = (Float) obj2;
                f17.floatValue();
                t24Var14.getClass();
                t24Var14.c(1.0f - (((Number) bg1Var.k(f17)).floatValue() * 0.39999998f));
                return t45Var;
            case 17:
                t24 t24Var15 = (t24) obj;
                Float f18 = (Float) obj2;
                f18.floatValue();
                t24Var15.getClass();
                t24Var15.c(((Number) bg1Var.k(f18)).floatValue());
                return t45Var;
            case 18:
                t24 t24Var16 = (t24) obj;
                Float f19 = (Float) obj2;
                f19.floatValue();
                t24Var16.getClass();
                t24Var16.c(b33.x(((Number) bg1Var.k(f19)).floatValue(), 0.0f, 1.0f));
                return t45Var;
            case 19:
                t24 t24Var17 = (t24) obj;
                Float f20 = (Float) obj2;
                f20.floatValue();
                t24Var17.getClass();
                t24Var17.c(b33.x(((Number) bg1Var.k(f20)).floatValue(), 0.0f, 1.0f));
                return t45Var;
            case 20:
                t24 t24Var18 = (t24) obj;
                Float f21 = (Float) obj2;
                f21.floatValue();
                t24Var18.getClass();
                float floatValue4 = ((Number) bg1Var.k(f21)).floatValue();
                t24Var18.c(floatValue4);
                float f22 = (floatValue4 * 0.07999998f) + 0.92f;
                t24Var18.p(f22);
                t24Var18.q(f22);
                return t45Var;
            case 21:
                t24 t24Var19 = (t24) obj;
                Float f23 = (Float) obj2;
                f23.floatValue();
                t24Var19.getClass();
                t24Var19.c(1.0f - ((Number) bg1Var.k(f23)).floatValue());
                return t45Var;
            case 22:
                t24 t24Var20 = (t24) obj;
                Float f24 = (Float) obj2;
                f24.floatValue();
                t24Var20.getClass();
                t24Var20.c(((Number) bg1Var.k(f24)).floatValue());
                return t45Var;
            case 23:
                ((Integer) obj2).getClass();
                return (bu1) bg1Var.k((um2) obj);
            case 24:
                ((Integer) obj2).getClass();
                sx2.b(bg1Var, (ih1) obj, e44.Z(7));
                return t45Var;
            case 25:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    re4.o(wd4.L, (d52) uf2.S.getValue(), re4.t, this.p, null, null, ih1Var3, 390, 48);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case 26:
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    vl1.f(ho4.d(2131755574, ih1Var4), true, this.p, kp0.V(d53Var, "developerOptions"), false, null, ih1Var4, 3120, 48);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case 27:
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    for (Object obj6 : re4.l) {
                        int i2 = i + 1;
                        if (i < 0) {
                            w70.g0();
                            throw null;
                        }
                        String d3 = ho4.d(((Number) ((dm3) obj6).o).intValue(), ih1Var5);
                        boolean f25 = ih1Var5.f(bg1Var) | ih1Var5.d(i);
                        Object P3 = ih1Var5.P();
                        if (f25 || P3 == obj3) {
                            P3 = new qn1(bg1Var, i, (byte) 2);
                            ih1Var5.m0(P3);
                        }
                        vl1.c(d3, null, null, (zf1) P3, true, null, 0L, null, null, ih1Var5, 24576, 486);
                        i = i2;
                    }
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            default:
                ih1 ih1Var6 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    String d4 = ho4.d(2131755659, ih1Var6);
                    g53 V2 = kp0.V(d53Var, "helpLicenses");
                    boolean f26 = ih1Var6.f(bg1Var);
                    Object P4 = ih1Var6.P();
                    Object obj7 = P4;
                    if (f26 || P4 == obj3) {
                        Object hiVar3 = new hi(bg1Var, (byte) 12);
                        ih1Var6.m0(hiVar3);
                        obj7 = hiVar3;
                    }
                    vl1.c(d4, V2, null, (zf1) obj7, true, null, 0L, null, null, ih1Var6, 24624, 484);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ l60(bg1 bg1Var, int i, byte b) {
        this.o = b;
        this.p = bg1Var;
    }
}
