package defpackage;

import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gl0 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ j12 p;
    public final /* synthetic */ rd4 q;

    public /* synthetic */ gl0(j12 j12Var, rd4 rd4Var, byte b) {
        this.o = b;
        this.p = j12Var;
        this.q = rd4Var;
    }

    private final Object d(Object obj, Object obj2) {
        ih1 ih1Var = (ih1) obj;
        int intValue = ((Integer) obj2).intValue();
        if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
            String d = ho4.d(2131755755, ih1Var);
            boolean z = this.p.L;
            rd4 rd4Var = this.q;
            boolean h = ih1Var.h(rd4Var);
            Object P = ih1Var.P();
            if (h || P == yb0.a) {
                ql0 ql0Var = new ql0(1, rd4Var, rd4.class, "setVolumeHud", "setVolumeHud(Z)V", 0, (byte) 11);
                ih1Var.m0(ql0Var);
                P = ql0Var;
            }
            vl1.f(d, z, (bg1) ((ah1) P), null, false, null, ih1Var, 0, 56);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        rd4 rd4Var;
        byte b = this.o;
        d53 d53Var = d53.a;
        rd4 rd4Var2 = this.q;
        g70 g70Var = yb0.a;
        t45 t45Var = t45.a;
        j12 j12Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String d = ho4.d(2131755580, ih1Var);
                    boolean z = j12Var.e;
                    rd4 rd4Var3 = this.q;
                    boolean h = ih1Var.h(rd4Var3);
                    Object P = ih1Var.P();
                    if (h || P == g70Var) {
                        w8 w8Var = new w8(1, rd4Var3, rd4.class, "setDockGlass", "setDockGlass(Z)V", 0, (byte) 9);
                        ih1Var.m0(w8Var);
                        P = w8Var;
                    }
                    vl1.f(d, z, (bg1) ((ah1) P), kp0.V(d53Var, "dockGlass"), false, null, ih1Var, 3072, 48);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    String d2 = ho4.d(2131755690, ih1Var2);
                    boolean z2 = j12Var.b;
                    rd4 rd4Var4 = this.q;
                    boolean h2 = ih1Var2.h(rd4Var4);
                    Object P2 = ih1Var2.P();
                    if (h2 || P2 == g70Var) {
                        w8 w8Var2 = new w8(1, rd4Var4, rd4.class, "setDockMagnification", "setDockMagnification(Z)V", 0, (byte) 10);
                        ih1Var2.m0(w8Var2);
                        P2 = w8Var2;
                    }
                    vl1.f(d2, z2, (bg1) ((ah1) P2), kp0.V(d53Var, "dockMagnify"), false, null, ih1Var2, 3072, 48);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                rl0.d(j12Var, rd4Var2, (ih1) obj, e44.Z(1));
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    for (dm3 dm3Var : re4.j) {
                        xu1 xu1Var = (xu1) dm3Var.o;
                        String d3 = ho4.d(((Number) dm3Var.p).intValue(), ih1Var3);
                        boolean z3 = j12Var.E == xu1Var;
                        boolean h3 = ih1Var3.h(rd4Var2) | ih1Var3.d(xu1Var.ordinal());
                        Object P3 = ih1Var3.P();
                        if (h3 || P3 == g70Var) {
                            P3 = new v5(rd4Var2, xu1Var, (byte) 14);
                            ih1Var3.m0(P3);
                        }
                        vl1.b(d3, z3, (zf1) P3, null, null, ih1Var3, 0, 24);
                    }
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    String d4 = ho4.d(2131755719, ih1Var4);
                    boolean z4 = j12Var.F;
                    rd4 rd4Var5 = this.q;
                    boolean h4 = ih1Var4.h(rd4Var5);
                    Object P4 = ih1Var4.P();
                    if (h4 || P4 == g70Var) {
                        ql0 ql0Var = new ql0(1, rd4Var5, rd4.class, "setSounds", "setSounds(Z)V", 0, (byte) 0);
                        ih1Var4.m0(ql0Var);
                        P4 = ql0Var;
                    }
                    vl1.f(d4, z4, (bg1) ((ah1) P4), null, false, null, ih1Var4, 0, 56);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            case 5:
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    String d5 = ho4.d(2131755688, ih1Var5);
                    boolean z5 = j12Var.G;
                    rd4 rd4Var6 = this.q;
                    boolean h5 = ih1Var5.h(rd4Var6);
                    Object P5 = ih1Var5.P();
                    if (h5 || P5 == g70Var) {
                        ql0 ql0Var2 = new ql0(1, rd4Var6, rd4.class, "setLockSound", "setLockSound(Z)V", 0, (byte) 1);
                        ih1Var5.m0(ql0Var2);
                        P5 = ql0Var2;
                    }
                    vl1.f(d5, z5, (bg1) ((ah1) P5), kp0.V(d53Var, "lockSound"), false, null, ih1Var5, 3072, 48);
                } else {
                    ih1Var5.X();
                }
                return t45Var;
            case 6:
                ((Integer) obj2).getClass();
                rl0.j(j12Var, rd4Var2, (ih1) obj, e44.Z(1));
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ih1 ih1Var6 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (ih1Var6.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    float f = j12Var.y;
                    rd4 rd4Var7 = this.q;
                    boolean h6 = ih1Var6.h(rd4Var7);
                    Object P6 = ih1Var6.P();
                    if (h6 || P6 == g70Var) {
                        w8 w8Var3 = new w8(1, rd4Var7, rd4.class, "setGlassClarity", "setGlassClarity(F)V", 0, (byte) 19);
                        ih1Var6.m0(w8Var3);
                        P6 = w8Var3;
                    }
                    vl1.e(f, (bg1) ((ah1) P6), ho4.d(2131755561, ih1Var6), ho4.d(2131755753, ih1Var6), kp0.V(d53Var, "glassClarity"), ih1Var6, 24576);
                } else {
                    ih1Var6.X();
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ih1 ih1Var7 = (ih1) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 3) != 2)) {
                    String d6 = ho4.d(2131755764, ih1Var7);
                    boolean z6 = j12Var.j;
                    rd4 rd4Var8 = this.q;
                    boolean h7 = ih1Var7.h(rd4Var8);
                    Object P7 = ih1Var7.P();
                    if (h7 || P7 == g70Var) {
                        w8 w8Var4 = new w8(1, rd4Var8, rd4.class, "setWidgetGlass", "setWidgetGlass(Z)V", 0, (byte) 25);
                        ih1Var7.m0(w8Var4);
                        P7 = w8Var4;
                    }
                    vl1.f(d6, z6, (bg1) ((ah1) P7), null, false, null, ih1Var7, 0, 56);
                } else {
                    ih1Var7.X();
                }
                return t45Var;
            case 9:
                ih1 ih1Var8 = (ih1) obj;
                int intValue8 = ((Integer) obj2).intValue();
                if (ih1Var8.U(intValue8 & 1, (intValue8 & 3) != 2)) {
                    String d7 = ho4.d(2131755758, ih1Var8);
                    boolean z7 = j12Var.M;
                    rd4 rd4Var9 = this.q;
                    boolean h8 = ih1Var8.h(rd4Var9);
                    Object P8 = ih1Var8.P();
                    if (h8 || P8 == g70Var) {
                        P8 = new w8(1, rd4Var9, rd4.class, "setHomeWallpaperBlur", "setHomeWallpaperBlur(Z)V", 0, (byte) 26);
                        ih1Var8.m0(P8);
                    }
                    vl1.f(d7, z7, (bg1) ((ah1) P8), null, false, null, ih1Var8, 0, 56);
                } else {
                    ih1Var8.X();
                }
                return t45Var;
            case 10:
                ih1 ih1Var9 = (ih1) obj;
                int intValue9 = ((Integer) obj2).intValue();
                if (ih1Var9.U(intValue9 & 1, (intValue9 & 3) != 2)) {
                    String d8 = ho4.d(2131755667, ih1Var9);
                    boolean z8 = j12Var.a;
                    rd4 rd4Var10 = this.q;
                    boolean h9 = ih1Var9.h(rd4Var10);
                    Object P9 = ih1Var9.P();
                    if (h9 || P9 == g70Var) {
                        w8 w8Var5 = new w8(1, rd4Var10, rd4.class, "setLayoutLocked", "setLayoutLocked(Z)V", 0, (byte) 27);
                        ih1Var9.m0(w8Var5);
                        P9 = w8Var5;
                    }
                    vl1.f(d8, z8, (bg1) ((ah1) P9), null, false, null, ih1Var9, 0, 56);
                    String d9 = ho4.d(2131755549, ih1Var9);
                    boolean z9 = j12Var.f;
                    boolean h10 = ih1Var9.h(rd4Var10);
                    Object P10 = ih1Var9.P();
                    if (h10 || P10 == g70Var) {
                        w8 w8Var6 = new w8(1, rd4Var10, rd4.class, "setAutoAddNewApps", "setAutoAddNewApps(Z)V", 0, (byte) 28);
                        ih1Var9.m0(w8Var6);
                        P10 = w8Var6;
                    }
                    vl1.f(d9, z9, (bg1) ((ah1) P10), null, false, null, ih1Var9, 0, 56);
                } else {
                    ih1Var9.X();
                }
                return t45Var;
            case 11:
                ih1 ih1Var10 = (ih1) obj;
                int intValue10 = ((Integer) obj2).intValue();
                if (ih1Var10.U(intValue10 & 1, (intValue10 & 3) != 2)) {
                    String d10 = ho4.d(2131755629, ih1Var10);
                    boolean z10 = j12Var.o;
                    rd4 rd4Var11 = this.q;
                    boolean h11 = ih1Var10.h(rd4Var11);
                    Object P11 = ih1Var10.P();
                    if (h11 || P11 == g70Var) {
                        P11 = new w8(1, rd4Var11, rd4.class, "setHiddenAppsLocked", "setHiddenAppsLocked(Z)V", 0, (byte) 29);
                        ih1Var10.m0(P11);
                    }
                    vl1.f(d10, z10, (bg1) ((ah1) P11), null, false, null, ih1Var10, 0, 56);
                } else {
                    ih1Var10.X();
                }
                return t45Var;
            case w17.c /* 12 */:
                ih1 ih1Var11 = (ih1) obj;
                int intValue11 = ((Integer) obj2).intValue();
                if (ih1Var11.U(intValue11 & 1, (intValue11 & 3) != 2)) {
                    String d11 = ho4.d(2131755665, ih1Var11);
                    boolean z11 = j12Var.C;
                    rd4 rd4Var12 = this.q;
                    boolean h12 = ih1Var11.h(rd4Var12);
                    Object P12 = ih1Var11.P();
                    if (h12 || P12 == g70Var) {
                        w8 w8Var7 = new w8(1, rd4Var12, rd4.class, "setLiquidLens", "setLiquidLens(Z)V", 0, (byte) 20);
                        ih1Var11.m0(w8Var7);
                        P12 = w8Var7;
                    }
                    vl1.f(d11, z11, (bg1) ((ah1) P12), null, false, null, ih1Var11, 0, 56);
                } else {
                    ih1Var11.X();
                }
                return t45Var;
            case 13:
                ih1 ih1Var12 = (ih1) obj;
                int intValue12 = ((Integer) obj2).intValue();
                if (ih1Var12.U(intValue12 & 1, (intValue12 & 3) != 2)) {
                    String d12 = ho4.d(2131755616, ih1Var12);
                    boolean z12 = j12Var.s;
                    rd4 rd4Var13 = this.q;
                    boolean h13 = ih1Var12.h(rd4Var13);
                    Object P13 = ih1Var12.P();
                    if (h13 || P13 == g70Var) {
                        w8 w8Var8 = new w8(1, rd4Var13, rd4.class, "setGlassEdge", "setGlassEdge(Z)V", 0, (byte) 8);
                        ih1Var12.m0(w8Var8);
                        P13 = w8Var8;
                    }
                    vl1.f(d12, z12, (bg1) ((ah1) P13), kp0.V(d53Var, "glassEdge"), false, null, ih1Var12, 3072, 48);
                } else {
                    ih1Var12.X();
                }
                return t45Var;
            case 14:
                ih1 ih1Var13 = (ih1) obj;
                int intValue13 = ((Integer) obj2).intValue();
                if (ih1Var13.U(intValue13 & 1, (intValue13 & 3) != 2)) {
                    String d13 = ho4.d(2131755718, ih1Var13);
                    boolean z13 = j12Var.g;
                    rd4 rd4Var14 = this.q;
                    boolean h14 = ih1Var13.h(rd4Var14);
                    Object P14 = ih1Var13.P();
                    if (h14 || P14 == g70Var) {
                        w8 w8Var9 = new w8(1, rd4Var14, rd4.class, "setNotificationDots", "setNotificationDots(Z)V", 0, (byte) 11);
                        rd4Var = rd4Var14;
                        ih1Var13.m0(w8Var9);
                        P14 = w8Var9;
                    } else {
                        rd4Var = rd4Var14;
                    }
                    vl1.f(d13, z13, (bg1) ((ah1) P14), null, false, null, ih1Var13, 0, 56);
                    String d14 = ho4.d(2131755566, ih1Var13);
                    boolean z14 = j12Var.h;
                    boolean h15 = ih1Var13.h(rd4Var);
                    Object P15 = ih1Var13.P();
                    if (h15 || P15 == g70Var) {
                        w8 w8Var10 = new w8(1, rd4Var, rd4.class, "setNotificationCounts", "setNotificationCounts(Z)V", 0, (byte) 12);
                        ih1Var13.m0(w8Var10);
                        P15 = w8Var10;
                    }
                    vl1.f(d14, z14, (bg1) ((ah1) P15), null, j12Var.g, null, ih1Var13, 0, 40);
                } else {
                    ih1Var13.X();
                }
                return t45Var;
            case ho4.e /* 15 */:
                ih1 ih1Var14 = (ih1) obj;
                int intValue14 = ((Integer) obj2).intValue();
                if (ih1Var14.U(intValue14 & 1, (intValue14 & 3) != 2)) {
                    for (dm3 dm3Var2 : re4.c) {
                        ww4 ww4Var = (ww4) dm3Var2.o;
                        String d15 = ho4.d(((Number) dm3Var2.p).intValue(), ih1Var14);
                        boolean z15 = j12Var.w == ww4Var;
                        boolean h16 = ih1Var14.h(rd4Var2) | ih1Var14.d(ww4Var.ordinal());
                        Object P16 = ih1Var14.P();
                        if (h16 || P16 == g70Var) {
                            P16 = new v5(rd4Var2, ww4Var, (byte) 16);
                            ih1Var14.m0(P16);
                        }
                        vl1.b(d15, z15, (zf1) P16, null, null, ih1Var14, 0, 24);
                    }
                } else {
                    ih1Var14.X();
                }
                return t45Var;
            case 16:
                ih1 ih1Var15 = (ih1) obj;
                int intValue15 = ((Integer) obj2).intValue();
                if (ih1Var15.U(intValue15 & 1, (intValue15 & 3) != 2)) {
                    String d16 = ho4.d(2131755751, ih1Var15);
                    boolean z16 = j12Var.B;
                    rd4 rd4Var15 = this.q;
                    boolean h17 = ih1Var15.h(rd4Var15);
                    Object P17 = ih1Var15.P();
                    if (h17 || P17 == g70Var) {
                        w8 w8Var11 = new w8(1, rd4Var15, rd4.class, "setTiltLight", "setTiltLight(Z)V", 0, (byte) 21);
                        ih1Var15.m0(w8Var11);
                        P17 = w8Var11;
                    }
                    vl1.f(d16, z16, (bg1) ((ah1) P17), null, false, null, ih1Var15, 0, 56);
                } else {
                    ih1Var15.X();
                }
                return t45Var;
            case 17:
                ih1 ih1Var16 = (ih1) obj;
                int intValue16 = ((Integer) obj2).intValue();
                if (ih1Var16.U(intValue16 & 1, (intValue16 & 3) != 2)) {
                    String d17 = ho4.d(2131755704, ih1Var16);
                    boolean z17 = j12Var.A;
                    rd4 rd4Var16 = this.q;
                    boolean h18 = ih1Var16.h(rd4Var16);
                    Object P18 = ih1Var16.P();
                    if (h18 || P18 == g70Var) {
                        w8 w8Var12 = new w8(1, rd4Var16, rd4.class, "setReduceTransparency", "setReduceTransparency(Z)V", 0, (byte) 22);
                        ih1Var16.m0(w8Var12);
                        P18 = w8Var12;
                    }
                    vl1.f(d17, z17, (bg1) ((ah1) P18), null, false, null, ih1Var16, 0, 56);
                } else {
                    ih1Var16.X();
                }
                return t45Var;
            case 18:
                ih1 ih1Var17 = (ih1) obj;
                int intValue17 = ((Integer) obj2).intValue();
                if (ih1Var17.U(intValue17 & 1, (intValue17 & 3) != 2)) {
                    for (dm3 dm3Var3 : re4.e) {
                        t01 t01Var = (t01) dm3Var3.o;
                        String d18 = ho4.d(((Number) dm3Var3.p).intValue(), ih1Var17);
                        boolean z18 = j12Var.U == t01Var;
                        boolean h19 = ih1Var17.h(rd4Var2) | ih1Var17.d(t01Var.ordinal());
                        Object P19 = ih1Var17.P();
                        if (h19 || P19 == g70Var) {
                            P19 = new v5(rd4Var2, t01Var, (byte) 17);
                            ih1Var17.m0(P19);
                        }
                        vl1.b(d18, z18, (zf1) P19, null, null, ih1Var17, 0, 24);
                    }
                } else {
                    ih1Var17.X();
                }
                return t45Var;
            case 19:
                ih1 ih1Var18 = (ih1) obj;
                int intValue18 = ((Integer) obj2).intValue();
                if (ih1Var18.U(intValue18 & 1, (intValue18 & 3) != 2)) {
                    String d19 = ho4.d(2131755595, ih1Var18);
                    boolean z19 = j12Var.W;
                    rd4 rd4Var17 = this.q;
                    boolean h20 = ih1Var18.h(rd4Var17);
                    Object P20 = ih1Var18.P();
                    if (h20 || P20 == g70Var) {
                        w8 w8Var13 = new w8(1, rd4Var17, rd4.class, "setDrawerSuggestions", "setDrawerSuggestions(Z)V", 0, (byte) 13);
                        ih1Var18.m0(w8Var13);
                        P20 = w8Var13;
                    }
                    vl1.f(d19, z19, (bg1) ((ah1) P20), kp0.V(d53Var, "drawerSuggestions"), false, null, ih1Var18, 3072, 48);
                } else {
                    ih1Var18.X();
                }
                return t45Var;
            case 20:
                ih1 ih1Var19 = (ih1) obj;
                int intValue19 = ((Integer) obj2).intValue();
                if (ih1Var19.U(intValue19 & 1, (intValue19 & 3) != 2)) {
                    String d20 = ho4.d(2131755593, ih1Var19);
                    boolean z20 = j12Var.V;
                    rd4 rd4Var18 = this.q;
                    boolean h21 = ih1Var19.h(rd4Var18);
                    Object P21 = ih1Var19.P();
                    if (h21 || P21 == g70Var) {
                        w8 w8Var14 = new w8(1, rd4Var18, rd4.class, "setDrawerKeyboard", "setDrawerKeyboard(Z)V", 0, (byte) 14);
                        ih1Var19.m0(w8Var14);
                        P21 = w8Var14;
                    }
                    vl1.f(d20, z20, (bg1) ((ah1) P21), kp0.V(d53Var, "drawerKeyboard"), false, null, ih1Var19, 3072, 48);
                } else {
                    ih1Var19.X();
                }
                return t45Var;
            case 21:
                ((Integer) obj2).getClass();
                rl0.f(j12Var, rd4Var2, (ih1) obj, e44.Z(1));
                return t45Var;
            case 22:
                ih1 ih1Var20 = (ih1) obj;
                int intValue20 = ((Integer) obj2).intValue();
                if (ih1Var20.U(intValue20 & 1, (intValue20 & 3) != 2)) {
                    for (dm3 dm3Var4 : re4.k) {
                        zm1 zm1Var = (zm1) dm3Var4.o;
                        String d21 = ho4.d(((Number) dm3Var4.p).intValue(), ih1Var20);
                        boolean z21 = j12Var.z == zm1Var;
                        boolean h22 = ih1Var20.h(rd4Var2) | ih1Var20.d(zm1Var.ordinal());
                        Object P22 = ih1Var20.P();
                        if (h22 || P22 == g70Var) {
                            P22 = new v5(rd4Var2, zm1Var, (byte) 13);
                            ih1Var20.m0(P22);
                        }
                        vl1.b(d21, z21, (zf1) P22, null, null, ih1Var20, 0, 24);
                    }
                } else {
                    ih1Var20.X();
                }
                return t45Var;
            case 23:
                ((Integer) obj2).getClass();
                rl0.h(j12Var, rd4Var2, (ih1) obj, e44.Z(1));
                return t45Var;
            case 24:
                ih1 ih1Var21 = (ih1) obj;
                int intValue21 = ((Integer) obj2).intValue();
                if (ih1Var21.U(intValue21 & 1, (intValue21 & 3) != 2)) {
                    Iterator it = qx0.r.iterator();
                    while (it.hasNext()) {
                        qx0 qx0Var = (qx0) it.next();
                        String l = rl0.l(qx0Var, ih1Var21);
                        boolean z22 = j12Var.c == qx0Var;
                        boolean h23 = ih1Var21.h(rd4Var2) | ih1Var21.d(qx0Var.ordinal());
                        Object P23 = ih1Var21.P();
                        if (h23 || P23 == g70Var) {
                            P23 = new v5(rd4Var2, qx0Var, (byte) 12);
                            ih1Var21.m0(P23);
                        }
                        String lowerCase = qx0Var.name().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        vl1.b(l, z22, (zf1) P23, kp0.V(d53Var, "dockSize_".concat(lowerCase)), null, ih1Var21, 0, 16);
                    }
                } else {
                    ih1Var21.X();
                }
                return t45Var;
            case 25:
                ih1 ih1Var22 = (ih1) obj;
                int intValue22 = ((Integer) obj2).intValue();
                if (ih1Var22.U(intValue22 & 1, (intValue22 & 3) != 2)) {
                    Iterator it2 = new w82(4, 5, 1).iterator();
                    while (true) {
                        v82 v82Var = (v82) it2;
                        if (v82Var.q) {
                            int nextInt = v82Var.nextInt();
                            String c = ho4.c(2131623946, nextInt, new Object[]{Integer.valueOf(nextInt)}, ih1Var22);
                            boolean z23 = j12Var.d == nextInt;
                            boolean h24 = ih1Var22.h(rd4Var2) | ih1Var22.d(nextInt);
                            Object P24 = ih1Var22.P();
                            if (h24 || P24 == g70Var) {
                                P24 = new nl0(rd4Var2, nextInt, (byte) 0);
                                ih1Var22.m0(P24);
                            }
                            vl1.b(c, z23, (zf1) P24, kp0.V(d53Var, "dockApps_" + nextInt), null, ih1Var22, 0, 16);
                        }
                    }
                } else {
                    ih1Var22.X();
                }
                return t45Var;
            case 26:
                ih1 ih1Var23 = (ih1) obj;
                int intValue23 = ((Integer) obj2).intValue();
                if (ih1Var23.U(intValue23 & 1, (intValue23 & 3) != 2)) {
                    for (dm3 dm3Var5 : re4.f) {
                        fb2 fb2Var = (fb2) dm3Var5.o;
                        String d22 = ho4.d(((Number) dm3Var5.p).intValue(), ih1Var23);
                        boolean z24 = j12Var.H == fb2Var;
                        boolean h25 = ih1Var23.h(rd4Var2) | ih1Var23.d(fb2Var.ordinal());
                        Object P25 = ih1Var23.P();
                        if (h25 || P25 == g70Var) {
                            P25 = new v5(rd4Var2, fb2Var, (byte) 25);
                            ih1Var23.m0(P25);
                        }
                        vl1.b(d22, z24, (zf1) P25, null, null, ih1Var23, 0, 24);
                    }
                } else {
                    ih1Var23.X();
                }
                return t45Var;
            case 27:
                ih1 ih1Var24 = (ih1) obj;
                int intValue24 = ((Integer) obj2).intValue();
                if (ih1Var24.U(intValue24 & 1, (intValue24 & 3) != 2)) {
                    for (dm3 dm3Var6 : re4.i) {
                        o50 o50Var = (o50) dm3Var6.o;
                        String d23 = ho4.d(((Number) dm3Var6.p).intValue(), ih1Var24);
                        boolean z25 = j12Var.I == o50Var;
                        boolean h26 = ih1Var24.h(rd4Var2) | ih1Var24.d(o50Var.ordinal());
                        Object P26 = ih1Var24.P();
                        if (h26 || P26 == g70Var) {
                            P26 = new v5(rd4Var2, o50Var, (byte) 24);
                            ih1Var24.m0(P26);
                        }
                        vl1.b(d23, z25, (zf1) P26, null, null, ih1Var24, 0, 24);
                    }
                } else {
                    ih1Var24.X();
                }
                return t45Var;
            case 28:
                return d(obj, obj2);
            default:
                ih1 ih1Var25 = (ih1) obj;
                int intValue25 = ((Integer) obj2).intValue();
                if (ih1Var25.U(intValue25 & 1, (intValue25 & 3) != 2)) {
                    String d24 = ho4.d(2131755723, ih1Var25);
                    boolean z26 = j12Var.N;
                    rd4 rd4Var19 = this.q;
                    boolean h27 = ih1Var25.h(rd4Var19);
                    Object P27 = ih1Var25.P();
                    if (h27 || P27 == g70Var) {
                        ql0 ql0Var3 = new ql0(1, rd4Var19, rd4.class, "setStatusBar", "setStatusBar(Z)V", 0, (byte) 10);
                        ih1Var25.m0(ql0Var3);
                        P27 = ql0Var3;
                    }
                    vl1.f(d24, z26, (bg1) ((ah1) P27), kp0.V(d53Var, "statusBarToggle"), false, null, ih1Var25, 3072, 48);
                } else {
                    ih1Var25.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ gl0(j12 j12Var, rd4 rd4Var, int i, byte b) {
        this.o = b;
        this.p = j12Var;
        this.q = rd4Var;
    }
}
