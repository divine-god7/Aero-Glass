package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class tu6 {
    public static ru6 a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(si1 si1Var, zf1 zf1Var, g53 g53Var, yy0 yy0Var, bg1 bg1Var, bg1 bg1Var2, o01 o01Var, pg1 pg1Var, g11 g11Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        g11 g11Var2;
        int i2;
        ih1 ih1Var2;
        int i3;
        g53 g53Var3;
        final g11 g11Var3;
        Object saVar;
        Context context;
        iq3 iq3Var;
        bg1 bg1Var3;
        ih1 ih1Var3;
        g11 g11Var4;
        g70 g70Var;
        w83 w83Var;
        w83 w83Var2;
        boolean z;
        Object neVar;
        w83 w83Var3;
        boolean z2;
        l14 l14Var;
        boolean z3;
        Object vf0Var;
        b32 b32Var;
        String str;
        w83 w83Var4;
        bg1 bg1Var4;
        w83 w83Var5;
        int i4;
        w83 w83Var6;
        final g11 g11Var5;
        boolean z4;
        g11 g11Var6;
        g11 g11Var7;
        ih1 ih1Var4 = ih1Var;
        zf1Var.getClass();
        ih1Var4.e0(1367939585);
        int i5 = i | (ih1Var4.f(si1Var) ? 4 : 2) | (ih1Var4.h(zf1Var) ? 32 : 16) | 384 | (ih1Var4.h(bg1Var) ? 16384 : 8192) | (ih1Var4.h(bg1Var2) ? 131072 : 65536) | (ih1Var4.h(pg1Var) ? 8388608 : 4194304) | 33554432;
        if (ih1Var4.U(i5 & 1, (38347923 & i5) != 38347922)) {
            ih1Var4.Z();
            if ((i & 1) == 0 || ih1Var4.B()) {
                i85 a2 = bu2.a(ih1Var4);
                if (a2 == null) {
                    kp.w("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                i2 = 0;
                c85 k = tn4.k(fz3.a(g11.class), a2, null, x92.Q(wn4.h(a2), ih1Var4), wn4.g(a2), ih1Var4);
                ih1Var2 = ih1Var4;
                i3 = i5 & (-234881025);
                g53Var3 = d53.a;
                g11Var3 = (g11) k;
            } else {
                ih1Var4.X();
                g11Var3 = g11Var;
                i3 = i5 & (-234881025);
                i2 = 0;
                ih1Var2 = ih1Var4;
                g53Var3 = g53Var;
            }
            ih1Var2.r();
            w83 l = u42.l(g11Var3.m, ih1Var2, i2, 7);
            w83 l2 = u42.l(g11Var3.n, ih1Var2, i2, 7);
            w83 l3 = u42.l(g11Var3.i, ih1Var2, i2, 7);
            w83 l4 = u42.l(g11Var3.f, ih1Var2, i2, 7);
            w83 l5 = u42.l(g11Var3.g, ih1Var2, i2, 7);
            bg1 U = kp0.U(ih1Var2);
            Context context2 = (Context) ih1Var2.j(e7.b);
            b32 b32Var2 = (b32) ih1Var2.j(rj1.a);
            y4 y4Var = (y4) ih1Var2.j(g5.a);
            String d = ho4.d(2131755324, ih1Var2);
            Object P = ih1Var2.P();
            bg1 bg1Var5 = null;
            g70 g70Var2 = yb0.a;
            if (P == g70Var2) {
                P = ux5.x(null);
                ih1Var2.m0(P);
            }
            w83 w83Var7 = (w83) P;
            Object P2 = ih1Var2.P();
            if (P2 == g70Var2) {
                P2 = ux5.x(Boolean.FALSE);
                ih1Var2.m0(P2);
            }
            w83 w83Var8 = (w83) P2;
            w83 F = ux5.F(bg1Var, ih1Var2);
            boolean h = ih1Var2.h(g11Var3) | ih1Var2.f(F);
            Object P3 = ih1Var2.P();
            if (h || P3 == g70Var2) {
                P3 = new kk3(g11Var3, F, (byte) 17);
                ih1Var2.m0(P3);
            }
            iq3 T = b33.T(yy0Var, (pg1) P3, ih1Var2, 6);
            boolean h2 = ih1Var2.h(g11Var3);
            Object P4 = ih1Var2.P();
            if (h2 || P4 == g70Var2) {
                final byte b = 2;
                P4 = new bg1() { // from class: p01
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        byte b2 = b;
                        t45 t45Var = t45.a;
                        g11 g11Var8 = g11Var3;
                        switch (b2) {
                            case u42.s /* 0 */:
                                bk bkVar = (bk) obj;
                                bkVar.getClass();
                                pj pjVar = new pj(bkVar);
                                g11Var8.X();
                                kn4 kn4Var = g11Var8.h;
                                kn4Var.getClass();
                                kn4Var.k(null, pjVar);
                                return t45Var;
                            case 1:
                                bk bkVar2 = (bk) obj;
                                bkVar2.getClass();
                                oj ojVar = new oj(bkVar2);
                                g11Var8.X();
                                kn4 kn4Var2 = g11Var8.h;
                                kn4Var2.getClass();
                                kn4Var2.k(null, ojVar);
                                return t45Var;
                            default:
                                ((ex0) obj).getClass();
                                return new va(g11Var8, (byte) 5);
                        }
                    }
                };
                ih1Var2.m0(P4);
            }
            kp0.i(g11Var3, (bg1) P4, ih1Var2);
            int i6 = i3 & 112;
            boolean f = ih1Var2.f(l3) | ih1Var2.h(g11Var3) | ih1Var2.f(l2) | ih1Var2.f(l) | (i6 == 32);
            Object P5 = ih1Var2.P();
            if (f || P5 == g70Var2) {
                context = context2;
                iq3Var = T;
                bg1Var3 = U;
                ih1Var3 = ih1Var2;
                g11Var4 = g11Var3;
                g70Var = g70Var2;
                saVar = new sa(g11Var4, zf1Var, l3, l2, l, (byte) 1);
                w83Var = l3;
                w83Var2 = l2;
                ih1Var3.m0(saVar);
            } else {
                context = context2;
                iq3Var = T;
                w83Var = l3;
                bg1Var3 = U;
                g70Var = g70Var2;
                saVar = P5;
                ih1Var3 = ih1Var2;
                g11Var4 = g11Var3;
                w83Var2 = l2;
            }
            n63.a(false, (zf1) saVar, ih1Var3, 0, 1);
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l6 = ih1Var3.l();
            g53 U2 = w70.U(ih1Var3, g53Var3);
            sb0.d.getClass();
            ih1Var3.g0();
            g53 g53Var4 = g53Var3;
            if (ih1Var3.S) {
                ih1Var3.k(gl2.g0);
            } else {
                ih1Var3.p0();
            }
            lo4.d(c53.t, ih1Var3, c);
            lo4.d(c53.s, ih1Var3, l6);
            lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
            lo4.c(ih1Var3);
            lo4.d(c53.r, ih1Var3, U2);
            s01 s01Var = (s01) l.getValue();
            l14 l14Var2 = g11Var4.b;
            boolean booleanValue = ((Boolean) l4.getValue()).booleanValue();
            boolean booleanValue2 = ((Boolean) l5.getValue()).booleanValue();
            boolean h3 = ih1Var3.h(g11Var4);
            Object P6 = ih1Var3.P();
            if (h3 || P6 == g70Var) {
                P6 = new ql0(1, g11Var4, g11.class, "onTabSelect", "onTabSelect(Lcom/siddastic/launcher/feature/drawer/DrawerTab;)V", 0, (byte) 3);
                ih1Var3.m0(P6);
            }
            ah1 ah1Var = (ah1) P6;
            boolean h4 = ih1Var3.h(g11Var4);
            Object P7 = ih1Var3.P();
            if (h4 || P7 == g70Var) {
                P7 = new ql0(1, g11Var4, g11.class, "setProfilePaused", "setProfilePaused(Z)V", 0, (byte) 6);
                ih1Var3.m0(P7);
            }
            ah1 ah1Var2 = (ah1) P7;
            boolean h5 = ih1Var3.h(g11Var4);
            Object P8 = ih1Var3.P();
            if (h5 || P8 == g70Var) {
                P8 = new je(0, g11Var4, g11.class, "dismissMenu", "dismissMenu()V", 0, (byte) 10);
                ih1Var3.m0(P8);
            }
            ah1 ah1Var3 = (ah1) P8;
            if (bg1Var2 == null) {
                ih1Var3.d0(-1910686);
                ih1Var3.q(false);
                z = false;
            } else {
                ih1Var3.d0(-1910685);
                boolean h6 = ih1Var3.h(g11Var4) | ih1Var3.f(bg1Var2);
                Object P9 = ih1Var3.P();
                if (h6 || P9 == g70Var) {
                    P9 = new m(g11Var4, bg1Var2, (byte) 24);
                    ih1Var3.m0(P9);
                }
                bg1Var5 = (bg1) P9;
                z = false;
                ih1Var3.q(false);
            }
            bg1 bg1Var6 = bg1Var5;
            gn gnVar = (gn) w83Var2.getValue();
            boolean booleanValue3 = ((Boolean) w83Var8.getValue()).booleanValue();
            boolean h7 = ((i3 & 29360128) == 8388608 ? true : z) | ih1Var3.h(g11Var4);
            Object P10 = ih1Var3.P();
            if (h7 || P10 == g70Var) {
                w83Var3 = w83Var7;
                z2 = z;
                l14Var = l14Var2;
                z3 = true;
                g11 g11Var8 = g11Var4;
                neVar = new ne(pg1Var, g11Var8, w83Var8, w83Var3, (byte) 7);
                g11Var4 = g11Var8;
                ih1Var3.m0(neVar);
            } else {
                l14Var = l14Var2;
                z2 = z;
                neVar = P10;
                z3 = true;
                w83Var3 = w83Var7;
            }
            bg1 bg1Var7 = (bg1) neVar;
            bg1 bg1Var8 = (bg1) ah1Var;
            boolean h8 = ih1Var3.h(g11Var4) | ih1Var3.f(bg1Var3) | ih1Var3.h(y4Var) | (i6 == 32 ? z3 : z2) | ih1Var3.f(b32Var2) | ih1Var3.f(d);
            Object P11 = ih1Var3.P();
            if (h8 || P11 == g70Var) {
                b32Var = b32Var2;
                w83 w83Var9 = w83Var2;
                str = d;
                w83Var4 = w83Var9;
                bg1Var4 = bg1Var3;
                w83Var5 = w83Var3;
                i4 = 16384;
                vf0Var = new vf0((Object) g11Var4, (Object) bg1Var4, (Object) y4Var, (Object) zf1Var, (Object) b32Var, (Object) str, (byte) 1);
                ih1Var3.m0(vf0Var);
            } else {
                w83 w83Var10 = w83Var2;
                str = d;
                w83Var4 = w83Var10;
                vf0Var = P11;
                b32Var = b32Var2;
                i4 = 16384;
                bg1Var4 = bg1Var3;
                w83Var5 = w83Var3;
            }
            pg1 pg1Var2 = (pg1) vf0Var;
            iq3 iq3Var2 = iq3Var;
            boolean h9 = ih1Var3.h(g11Var4) | ((i3 & 57344) == i4) | ih1Var3.f(iq3Var2);
            Object P12 = ih1Var3.P();
            if (h9 || P12 == g70Var) {
                P12 = new kl((Object) g11Var4, (Object) bg1Var, (Object) iq3Var2, (byte) 12);
                ih1Var3.m0(P12);
            }
            pg1 pg1Var3 = (pg1) P12;
            bg1 bg1Var9 = (bg1) ah1Var2;
            zf1 zf1Var2 = (zf1) ah1Var3;
            boolean f2 = ih1Var3.f(w83Var4) | ih1Var3.h(g11Var4) | (i6 == 32) | ih1Var3.f(b32Var) | ih1Var3.f(str) | ih1Var3.f(bg1Var4);
            Object P13 = ih1Var3.P();
            if (f2 || P13 == g70Var) {
                w83 w83Var11 = w83Var4;
                ol olVar = new ol(g11Var4, bg1Var4, w83Var11, zf1Var, b32Var, str, (byte) 1);
                w83Var6 = w83Var11;
                ih1Var3.m0(olVar);
                P13 = olVar;
            } else {
                w83Var6 = w83Var4;
            }
            bg1 bg1Var10 = (bg1) P13;
            boolean h10 = (i6 == 32) | ih1Var3.h(g11Var4) | ih1Var3.f(b32Var) | ih1Var3.f(str) | ih1Var3.f(w83Var6);
            Object P14 = ih1Var3.P();
            if (h10 || P14 == g70Var) {
                P14 = new l9((Object) g11Var4, (Object) w83Var6, (Object) zf1Var, (Object) b32Var, (Object) str, (byte) 6);
                g11Var5 = g11Var4;
                ih1Var3.m0(P14);
            } else {
                g11Var5 = g11Var4;
            }
            bg1 bg1Var11 = (bg1) P14;
            Context context3 = context;
            boolean h11 = ih1Var3.h(context3) | ih1Var3.h(g11Var5);
            Object P15 = ih1Var3.P();
            if (h11 || P15 == g70Var) {
                P15 = new m(context3, g11Var5, (byte) 23);
                ih1Var3.m0(P15);
            }
            bg1 bg1Var12 = (bg1) P15;
            boolean h12 = ih1Var3.h(g11Var5);
            Object P16 = ih1Var3.P();
            if (h12 || P16 == g70Var) {
                final byte b2 = 0;
                P16 = new bg1() { // from class: p01
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        byte b22 = b2;
                        t45 t45Var = t45.a;
                        g11 g11Var82 = g11Var5;
                        switch (b22) {
                            case u42.s /* 0 */:
                                bk bkVar = (bk) obj;
                                bkVar.getClass();
                                pj pjVar = new pj(bkVar);
                                g11Var82.X();
                                kn4 kn4Var = g11Var82.h;
                                kn4Var.getClass();
                                kn4Var.k(null, pjVar);
                                return t45Var;
                            case 1:
                                bk bkVar2 = (bk) obj;
                                bkVar2.getClass();
                                oj ojVar = new oj(bkVar2);
                                g11Var82.X();
                                kn4 kn4Var2 = g11Var82.h;
                                kn4Var2.getClass();
                                kn4Var2.k(null, ojVar);
                                return t45Var;
                            default:
                                ((ex0) obj).getClass();
                                return new va(g11Var82, (byte) 5);
                        }
                    }
                };
                ih1Var3.m0(P16);
            }
            bg1 bg1Var13 = (bg1) P16;
            boolean h13 = ih1Var3.h(g11Var5);
            Object P17 = ih1Var3.P();
            if (h13 || P17 == g70Var) {
                z4 = true;
                final char c2 = 1 == true ? 1 : 0;
                P17 = new bg1() { // from class: p01
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        byte b22 = c2;
                        t45 t45Var = t45.a;
                        g11 g11Var82 = g11Var5;
                        switch (b22) {
                            case u42.s /* 0 */:
                                bk bkVar = (bk) obj;
                                bkVar.getClass();
                                pj pjVar = new pj(bkVar);
                                g11Var82.X();
                                kn4 kn4Var = g11Var82.h;
                                kn4Var.getClass();
                                kn4Var.k(null, pjVar);
                                return t45Var;
                            case 1:
                                bk bkVar2 = (bk) obj;
                                bkVar2.getClass();
                                oj ojVar = new oj(bkVar2);
                                g11Var82.X();
                                kn4 kn4Var2 = g11Var82.h;
                                kn4Var2.getClass();
                                kn4Var2.k(null, ojVar);
                                return t45Var;
                            default:
                                ((ex0) obj).getClass();
                                return new va(g11Var82, (byte) 5);
                        }
                    }
                };
                ih1Var3.m0(P17);
            } else {
                z4 = true;
            }
            bg1 bg1Var14 = (bg1) P17;
            boolean h14 = ih1Var3.h(g11Var5);
            Object P18 = ih1Var3.P();
            if (h14 || P18 == g70Var) {
                P18 = new pw2(g11Var5, (byte) 5);
                ih1Var3.m0(P18);
            }
            pg1 pg1Var4 = (pg1) P18;
            Object P19 = ih1Var3.P();
            if (P19 == g70Var) {
                P19 = new uc(w83Var5, (byte) 13);
                ih1Var3.m0(P19);
            }
            int i7 = (i3 << 3) & 112;
            ih1 ih1Var5 = ih1Var3;
            boolean z5 = z4;
            mj.b(s01Var, si1Var, l14Var, bg1Var7, bg1Var8, pg1Var2, pg1Var3, bg1Var9, null, zf1Var2, bg1Var10, bg1Var11, bg1Var12, bg1Var13, bg1Var14, pg1Var4, booleanValue, bg1Var6, gnVar, o01Var, booleanValue2, (bg1) P19, booleanValue3, ih1Var5, i7, 805306368);
            qj qjVar = (qj) w83Var.getValue();
            l14 l14Var3 = g11Var5.b;
            boolean h15 = ih1Var5.h(g11Var5);
            Object P20 = ih1Var5.P();
            if (h15 || P20 == g70Var) {
                g11 g11Var9 = g11Var5;
                P20 = new ql0(1, g11Var9, g11.class, "rename", "rename(Ljava/lang/String;)V", 0, (byte) 4);
                g11Var6 = g11Var9;
                ih1Var5.m0(P20);
            } else {
                g11Var6 = g11Var5;
            }
            bg1 bg1Var15 = (bg1) ((ah1) P20);
            boolean h16 = ih1Var5.h(g11Var6);
            Object P21 = ih1Var5.P();
            if (h16 || P21 == g70Var) {
                P21 = new je(0, g11Var6, g11.class, "hide", "hide()V", 0, (byte) 8);
                ih1Var5.m0(P21);
            }
            zf1 zf1Var3 = (zf1) ((ah1) P21);
            boolean h17 = ih1Var5.h(g11Var6);
            Object P22 = ih1Var5.P();
            if (h17 || P22 == g70Var) {
                P22 = new je(0, g11Var6, g11.class, "cancelEdit", "cancelEdit()V", 0, (byte) 9);
                ih1Var5.m0(P22);
            }
            zf1 zf1Var4 = (zf1) ((ah1) P22);
            boolean h18 = ih1Var5.h(g11Var6);
            Object P23 = ih1Var5.P();
            if (h18 || P23 == g70Var) {
                g11Var7 = g11Var6;
                P23 = new ql0(1, g11Var7, g11.class, "chooseIcon", "chooseIcon(Ljava/lang/String;)V", 0, (byte) 5);
                ih1Var5.m0(P23);
            } else {
                g11Var7 = g11Var6;
            }
            w70.a(qjVar, si1Var, l14Var3, bg1Var15, zf1Var3, zf1Var4, (bg1) ((ah1) P23), ih1Var5, i7);
            ih1Var4 = ih1Var5;
            ih1Var4.q(z5);
            g11Var2 = g11Var7;
            g53Var2 = g53Var4;
        } else {
            ih1Var4.X();
            g53Var2 = g53Var;
            g11Var2 = g11Var;
        }
        ey3 u = ih1Var4.u();
        if (u != null) {
            u.d = new q01(si1Var, zf1Var, g53Var2, yy0Var, bg1Var, bg1Var2, o01Var, pg1Var, g11Var2, i);
        }
    }

    public static final void b(g11 g11Var, zf1 zf1Var, b32 b32Var, String str, me2 me2Var) {
        if (me2Var == me2.o || me2Var == me2.r) {
            g11Var.Y();
            zf1Var.a();
        } else if (b32Var != null) {
            b32Var.a(str, true);
        }
    }
}
