package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class j60 implements qg1 {
    public final /* synthetic */ byte o = 3;
    public final /* synthetic */ w83 p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ j60(y4 y4Var, zf1 zf1Var, ai0 ai0Var, pg1 pg1Var, zf1 zf1Var2, si1 si1Var, w83 w83Var) {
        this.r = y4Var;
        this.s = zf1Var;
        this.t = ai0Var;
        this.u = pg1Var;
        this.v = zf1Var2;
        this.q = si1Var;
        this.p = w83Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        boolean z;
        g53 a;
        boolean z2;
        cu1 cu1Var;
        qm3 qm3Var;
        String str;
        zf1 zf1Var;
        byte b = this.o;
        w83 w83Var = this.p;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        Object obj4 = this.v;
        Object obj5 = this.u;
        Object obj6 = this.t;
        Object obj7 = this.s;
        Object obj8 = this.q;
        Object obj9 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                si1 si1Var = (si1) obj8;
                bk bkVar = (bk) obj9;
                bg1 bg1Var = (bg1) obj7;
                List list = (List) obj6;
                String str2 = (String) obj5;
                s32 s32Var = (s32) obj4;
                z80 z80Var = (z80) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                z80Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(z80Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    String str3 = (String) w83Var.getValue();
                    boolean f = ih1Var.f(w83Var);
                    Object P = ih1Var.P();
                    if (f || P == g70Var) {
                        P = new uc(w83Var, (byte) 11);
                        ih1Var.m0(P);
                    }
                    dz6.a(str3, (bg1) P, ho4.d(2131755163, ih1Var), ho4.d(2131755159, ih1Var), si1Var, null, null, null, true, null, false, false, ih1Var, 100663296, 3808);
                    if (bkVar.j != null) {
                        ih1Var.d0(-479164011);
                        z = false;
                        vl1.d(null, null, null, 0.0f, d7.I(987661933, new l60(bg1Var, false ? 1 : 0), ih1Var), ih1Var, 24576, 15);
                        ih1Var.q(false);
                    } else {
                        z = false;
                        ih1Var.d0(-478988148);
                        ih1Var.q(false);
                    }
                    a = z80Var.a(d53.a, true);
                    g53 d = th4.d(a, 1.0f);
                    i33 c = wz.c(g70.p, z);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, d);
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
                    if (list != null) {
                        if (!list.isEmpty()) {
                            ih1Var.d0(-277129404);
                            yt1 yt1Var = new yt1(64.0f);
                            g53 V = kp0.V(th4.c, "chooseIconGrid");
                            np npVar = new np(18.0f, true, new kp((byte) 0));
                            np npVar2 = new np(18.0f, true, new kp((byte) 0));
                            boolean h = ih1Var.h(list) | ih1Var.f(str2) | ih1Var.f(s32Var) | ih1Var.f(bg1Var);
                            Object P2 = ih1Var.P();
                            if (h || P2 == g70Var) {
                                P2 = new ne(list, str2, s32Var, bg1Var);
                                ih1Var.m0(P2);
                            }
                            h27.a(yt1Var, V, null, null, npVar, npVar2, null, false, null, (bg1) P2, ih1Var, 1769520, 924);
                            ih1Var.q(false);
                            z2 = true;
                            ih1Var.q(z2);
                            break;
                        } else {
                            ih1Var.d0(-277133258);
                            nm3.b(ho4.d(2131755161, ih1Var), ih1Var, 0);
                            ih1Var.q(false);
                        }
                    } else {
                        ih1Var.d0(-277136519);
                        nm3.b(ho4.d(2131755160, ih1Var), ih1Var, 0);
                        ih1Var.q(false);
                    }
                    z2 = true;
                    ih1Var.q(z2);
                }
            case 1:
                r12 r12Var = (r12) obj8;
                cu1 cu1Var2 = (cu1) obj9;
                qg1 qg1Var = (qg1) obj7;
                pg1 pg1Var = (pg1) obj6;
                w83 w83Var2 = (w83) obj5;
                qm3 qm3Var2 = (qm3) obj4;
                yf yfVar = (yf) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= (intValue2 & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    si1 a2 = r12Var.a();
                    r40 r40Var = (r40) w83Var2.getValue();
                    w83 w83Var3 = this.p;
                    boolean f2 = ih1Var2.f(w83Var3) | ih1Var2.f(qg1Var) | ih1Var2.f(cu1Var2);
                    Object P3 = ih1Var2.P();
                    if (f2 || P3 == g70Var) {
                        P3 = new l9((Object) qg1Var, (Object) cu1Var2, (Object) w83Var3, (Object) w83Var2, (Object) qm3Var2, (byte) 7);
                        cu1Var = cu1Var2;
                        qm3Var = qm3Var2;
                        ih1Var2.m0(P3);
                    } else {
                        cu1Var = cu1Var2;
                        qm3Var = qm3Var2;
                    }
                    bg1 bg1Var2 = (bg1) P3;
                    boolean f3 = ih1Var2.f(w83Var3);
                    Object P4 = ih1Var2.P();
                    Object obj10 = P4;
                    if (f3 || P4 == g70Var) {
                        tc tcVar = new tc(w83Var3, (byte) 29);
                        ih1Var2.m0(tcVar);
                        obj10 = tcVar;
                    }
                    zf1 zf1Var2 = (zf1) obj10;
                    boolean f4 = ih1Var2.f(w83Var3) | ih1Var2.f(pg1Var);
                    Object P5 = ih1Var2.P();
                    Object obj11 = P5;
                    if (f4 || P5 == g70Var) {
                        rd rdVar = new rd((Object) pg1Var, (Object) w83Var3, (Object) qm3Var, (byte) 20);
                        ih1Var2.m0(rdVar);
                        obj11 = rdVar;
                    }
                    on6.a(a2, cu1Var, r40Var, bg1Var2, zf1Var2, null, (bg1) obj11, yfVar, null, ih1Var2, (intValue2 << 21) & 29360128);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                y4 y4Var = (y4) obj9;
                zf1 zf1Var3 = (zf1) obj7;
                ai0 ai0Var = (ai0) obj6;
                pg1 pg1Var2 = (pg1) obj5;
                zf1 zf1Var4 = (zf1) obj4;
                si1 si1Var2 = (si1) obj8;
                yf yfVar2 = (yf) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                yfVar2.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= (intValue3 & 8) == 0 ? ih1Var3.f(yfVar2) : ih1Var3.h(yfVar2) ? 4 : 2;
                }
                int i = intValue3;
                if (!ih1Var3.U(i & 1, (i & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    String d2 = ho4.d(2131756247, ih1Var3);
                    String d3 = ho4.d(2131756244, ih1Var3);
                    String d4 = ho4.d(2131756246, ih1Var3);
                    boolean h2 = ih1Var3.h(y4Var) | ih1Var3.f(zf1Var3) | ih1Var3.h(ai0Var);
                    Object P6 = ih1Var3.P();
                    w83 w83Var4 = this.p;
                    if (h2 || P6 == g70Var) {
                        str = d4;
                        j5 j5Var = new j5(y4Var, zf1Var3, ai0Var, w83Var4, (byte) 14);
                        ih1Var3.m0(j5Var);
                        P6 = j5Var;
                    } else {
                        str = d4;
                    }
                    g4 g4Var = new g4(str, false, (zf1) P6, 6);
                    String d5 = ho4.d(2131756245, ih1Var3);
                    boolean f5 = ih1Var3.f(pg1Var2);
                    Object P7 = ih1Var3.P();
                    if (f5 || P7 == g70Var) {
                        P7 = new ko3(pg1Var2, w83Var4, (byte) 0);
                        ih1Var3.m0(P7);
                    }
                    b26.b(d2, w70.R(g4Var, new g4(d5, false, (zf1) P7, 6), new g4(ho4.d(2131756243, ih1Var3), false, zf1Var4, 4)), si1Var2, zf1Var4, null, d3, yfVar2, ih1Var3, (i << 18) & 3670016, 16);
                    break;
                }
            default:
                jk5 jk5Var = (jk5) obj9;
                si1 si1Var3 = (si1) obj8;
                qa5 qa5Var = (qa5) obj7;
                hn4 hn4Var = (hn4) obj6;
                w83 w83Var5 = (w83) obj5;
                w83 w83Var6 = (w83) obj4;
                yf yfVar3 = (yf) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                yfVar3.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= (intValue4 & 8) == 0 ? ih1Var4.f(yfVar3) : ih1Var4.h(yfVar3) ? 4 : 2;
                }
                int i2 = intValue4;
                if (!ih1Var4.U(i2 & 1, (i2 & 19) != 18)) {
                    ih1Var4.X();
                    break;
                } else {
                    j12 j12Var = (j12) hn4Var.getValue();
                    l14 l14Var = jk5Var.e;
                    boolean h3 = ih1Var4.h(jk5Var);
                    Object P8 = ih1Var4.P();
                    if (h3 || P8 == g70Var) {
                        P8 = new qt4(1, jk5Var, jk5.class, "setIconAppearance", "setIconAppearance(Lcom/siddastic/launcher/core/glass/IconAppearance;)V", 0, (byte) 5);
                        ih1Var4.m0(P8);
                    }
                    bg1 bg1Var3 = (bg1) ((ah1) P8);
                    boolean h4 = ih1Var4.h(jk5Var);
                    Object P9 = ih1Var4.P();
                    if (h4 || P9 == g70Var) {
                        P9 = new qt4(1, jk5Var, jk5.class, "setIconTone", "setIconTone(Lcom/siddastic/launcher/core/glass/IconTone;)V", 0, (byte) 6);
                        ih1Var4.m0(P9);
                    }
                    bg1 bg1Var4 = (bg1) ((ah1) P9);
                    boolean h5 = ih1Var4.h(jk5Var);
                    Object P10 = ih1Var4.P();
                    if (h5 || P10 == g70Var) {
                        P10 = new qt4(1, jk5Var, jk5.class, "setIconTint", "setIconTint(Ljava/lang/Integer;)V", 0, (byte) 7);
                        ih1Var4.m0(P10);
                    }
                    bg1 bg1Var5 = (bg1) ((ah1) P10);
                    boolean f6 = ih1Var4.f(w83Var);
                    Object P11 = ih1Var4.P();
                    if (f6 || P11 == g70Var) {
                        P11 = new n95(w83Var, (byte) 24);
                        ih1Var4.m0(P11);
                    }
                    zf1 zf1Var5 = (zf1) P11;
                    Integer num = (Integer) w83Var5.getValue();
                    if (qa5Var == null) {
                        ih1Var4.d0(-1697862061);
                        ih1Var4.q(false);
                        zf1Var = null;
                    } else {
                        ih1Var4.d0(-1697862060);
                        boolean f7 = ih1Var4.f(w83Var) | ih1Var4.f(w83Var6);
                        Object P12 = ih1Var4.P();
                        if (f7 || P12 == g70Var) {
                            P12 = new pf0(w83Var, w83Var6, (byte) 6);
                            ih1Var4.m0(P12);
                        }
                        zf1Var = (zf1) P12;
                        ih1Var4.q(false);
                    }
                    wm0.c(j12Var, l14Var, si1Var3, bg1Var3, bg1Var4, bg1Var5, zf1Var5, null, yfVar3, num, zf1Var, ih1Var4, (i2 << 24) & 234881024);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ j60(r12 r12Var, cu1 cu1Var, w83 w83Var, qg1 qg1Var, pg1 pg1Var, w83 w83Var2, qm3 qm3Var) {
        this.q = r12Var;
        this.r = cu1Var;
        this.p = w83Var;
        this.s = qg1Var;
        this.t = pg1Var;
        this.u = w83Var2;
        this.v = qm3Var;
    }

    public /* synthetic */ j60(w83 w83Var, si1 si1Var, bk bkVar, bg1 bg1Var, List list, String str, s32 s32Var) {
        this.p = w83Var;
        this.q = si1Var;
        this.r = bkVar;
        this.s = bg1Var;
        this.t = list;
        this.u = str;
        this.v = s32Var;
    }

    public /* synthetic */ j60(jk5 jk5Var, si1 si1Var, w83 w83Var, qa5 qa5Var, hn4 hn4Var, w83 w83Var2, w83 w83Var3) {
        this.r = jk5Var;
        this.q = si1Var;
        this.p = w83Var;
        this.s = qa5Var;
        this.t = hn4Var;
        this.u = w83Var2;
        this.v = w83Var3;
    }
}
