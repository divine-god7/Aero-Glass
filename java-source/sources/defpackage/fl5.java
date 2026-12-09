package defpackage;

import android.R;
import android.content.res.Resources;
import android.os.Build;
import android.view.Display;
import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class fl5 {
    public static final t11 a = new t11(new ut2((byte) 25), (byte) 1);
    public static final float b = 8.0f;
    public static final float c = 16.0f;
    public static final float d = 5.0f;
    public static final float e = 4.0f;
    public static final float f = 6.0f;
    public static final float g = 12.0f;
    public static final float h = 40.0f;
    public static final float i = 10.0f;
    public static final float j = 12.0f;
    public static final float k = 1.0f;
    public static final float l = 2.0f;
    public static final float m = 22.0f;

    public static final void a(vq1 vq1Var, ab0 ab0Var, ih1 ih1Var, int i2) {
        bg1 bg1Var;
        ih1Var.e0(661668411);
        int i3 = (ih1Var.f(vq1Var) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            pg1 pg1Var = (pg1) ih1Var.j(a);
            if (pg1Var == null) {
                ih1Var.d0(-2136068492);
                ih1Var.q(false);
                bg1Var = null;
            } else {
                ih1Var.d0(-2136068491);
                boolean f2 = ih1Var.f(pg1Var) | ((i3 & 14) == 4);
                Object P = ih1Var.P();
                if (f2 || P == yb0.a) {
                    P = new uk5(pg1Var, vq1Var, (byte) 0);
                    ih1Var.m0(P);
                }
                bg1Var = (bg1) P;
                ih1Var.q(false);
            }
            b33.a(ps1.b.a(bg1Var), ab0Var, ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new dm2(vq1Var, ab0Var, i2, (byte) 28);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final defpackage.vq1 r21, final defpackage.si1 r22, final defpackage.pg1 r23, final defpackage.g53 r24, final boolean r25, final defpackage.dy4 r26, final java.util.List r27, defpackage.gd5 r28, boolean r29, final defpackage.pg1 r30, defpackage.ih1 r31, final int r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.b(vq1, si1, pg1, g53, boolean, dy4, java.util.List, gd5, boolean, pg1, ih1, int, int, int):void");
    }

    public static final void c(final int i2, final gc5 gc5Var, final boolean z, final g53 g53Var, ih1 ih1Var, final int i3) {
        int i4;
        gc5 gc5Var2;
        ih1 ih1Var2;
        ih1Var.e0(530606589);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var.d(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= (i3 & 64) == 0 ? ih1Var.f(gc5Var) : ih1Var.h(gc5Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ih1Var.g(z) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ih1Var.f(g53Var) ? 2048 : 1024;
        }
        int i5 = i4;
        if (ih1Var.U(i5 & 1, (i5 & 1171) != 1170)) {
            final float b2 = ((tu0) ih1Var.j(qc0.h)).b();
            Display display = ((View) ih1Var.j(e7.f)).getDisplay();
            final int displayId = display != null ? display.getDisplayId() : 0;
            int i6 = i5 & 14;
            boolean z2 = i6 == 4;
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (z2 || P == obj) {
                P = ux5.x(null);
                ih1Var.m0(P);
            }
            final w83 w83Var = (w83) P;
            int i7 = i5 & 112;
            boolean f2 = (i7 == 32 || ((i5 & 64) != 0 && ih1Var.h(gc5Var))) | (i6 == 4) | ih1Var.f(w83Var);
            Object P2 = ih1Var.P();
            if (f2 || P2 == obj) {
                P2 = new rq1((Object) gc5Var, i2, (Object) w83Var, (byte) 5);
                ih1Var.m0(P2);
            }
            bg1 bg1Var = (bg1) P2;
            boolean f3 = (i6 == 4) | ih1Var.f(w83Var) | (i7 == 32 || ((i5 & 64) != 0 && ih1Var.h(gc5Var))) | ih1Var.c(b2) | ih1Var.d(displayId);
            Object P3 = ih1Var.P();
            if (f3 || P3 == obj) {
                Object obj2 = new bg1() { // from class: sk5
                    @Override // defpackage.bg1
                    public final Object k(Object obj3) {
                        b92 b92Var = (b92) obj3;
                        View view = (View) w83.this.getValue();
                        if (view != null) {
                            long j2 = b92Var.a;
                            float f4 = b2;
                            gc5Var.o(view, i2, ((int) (j2 >> 32)) / f4, ((int) (j2 & 4294967295L)) / f4, displayId);
                        }
                        return t45.a;
                    }
                };
                gc5Var2 = gc5Var;
                ih1Var.m0(obj2);
                P3 = obj2;
            } else {
                gc5Var2 = gc5Var;
            }
            g53 Q = kp0.Q(g53Var, (bg1) P3);
            ih1Var2 = ih1Var;
            b60.b(bg1Var, Q, null, ih1Var2, 0, 4);
            Object obj3 = (View) w83Var.getValue();
            Boolean valueOf = Boolean.valueOf(z);
            boolean h2 = ih1Var2.h(obj3) | (i7 == 32 || ((i5 & 64) != 0 && ih1Var2.h(gc5Var2))) | ((i5 & 896) == 256);
            Object P4 = ih1Var2.P();
            if (h2 || P4 == obj) {
                P4 = new ij1(obj3, (Object) gc5Var2, z, (byte) 7);
                ih1Var2.m0(P4);
            }
            kp0.j(obj3, valueOf, (bg1) P4, ih1Var2);
        } else {
            gc5Var2 = gc5Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            final gc5 gc5Var3 = gc5Var2;
            u.d = new pg1() { // from class: tk5
                @Override // defpackage.pg1
                public final Object f(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    fl5.c(i2, gc5Var3, z, g53Var, (ih1) obj4, e44.Z(i3 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void d(nm4 nm4Var, tl3 tl3Var, bg1 bg1Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-1183492520);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(nm4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(tl3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            w83 F = ux5.F(nm4Var, ih1Var);
            w83 F2 = ux5.F(bg1Var, ih1Var);
            boolean f2 = ih1Var.f(F) | ((i3 & 112) == 32) | ih1Var.f(F2);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new s4(tl3Var, F, F2, (ne0) null);
                ih1Var.m0(P);
            }
            kp0.n((pg1) P, ih1Var, tl3Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 8, i2, (Object) nm4Var, (Object) tl3Var, (Object) bg1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x01c2, code lost:
    
        if (r23.a.a(r13).equals(r13) != false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(defpackage.p12 r22, defpackage.gd5 r23, defpackage.ih1 r24, int r25) {
        /*
            Method dump skipped, instructions count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.e(p12, gd5, ih1, int):void");
    }

    public static final void f(final nm4 nm4Var, final tl3 tl3Var, ih1 ih1Var, final int i2) {
        int i3;
        ey3 ey3Var;
        pg1 pg1Var;
        ih1Var.e0(-1351260860);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(nm4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(tl3Var) ? 32 : 16;
        }
        final byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            Iterator it = nm4Var.b.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i4 = -1;
                    break;
                }
                p12 p12Var = (p12) it.next();
                if ((p12Var instanceof vq1) && ((vq1) p12Var).b == uq1.C) {
                    break;
                } else {
                    i4++;
                }
            }
            ot2 ot2Var = (ot2) ih1Var.j(ps1.a);
            x33 x33Var = ot2Var != null ? ot2Var.a : null;
            if (i4 < 0 || x33Var == null) {
                ey3Var = ih1Var.u();
                if (ey3Var != null) {
                    pg1Var = new pg1() { // from class: nk5
                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b3 = r4;
                            t45 t45Var = t45.a;
                            int i5 = i2;
                            tl3 tl3Var2 = tl3Var;
                            nm4 nm4Var2 = nm4Var;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case u42.s /* 0 */:
                                    fl5.f(nm4Var2, tl3Var2, ih1Var2, e44.Z(i5 | 1));
                                    break;
                                default:
                                    fl5.f(nm4Var2, tl3Var2, ih1Var2, e44.Z(i5 | 1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    ey3Var.d = pg1Var;
                }
                return;
            }
            boolean h2 = ih1Var.h(x33Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            Object obj2 = P;
            if (h2 || P == obj) {
                Object wq1Var = new wq1(x33Var, (byte) 1);
                ih1Var.m0(wq1Var);
                obj2 = wq1Var;
            }
            b33.j(x33Var, null, (bg1) obj2, ih1Var, 0);
            w83 C = o35.C(x33Var.f(), ih1Var);
            zb3 zb3Var = (zb3) C.getValue();
            Boolean valueOf = Boolean.valueOf(zb3Var != null && zb3Var.d);
            int i5 = (ih1Var.f(C) ? 1 : 0) | ((i3 & 112) == 32 ? (byte) 1 : (byte) 0) | (ih1Var.d(i4) ? 1 : 0);
            Object P2 = ih1Var.P();
            Object obj3 = P2;
            if (i5 != 0 || P2 == obj) {
                Object mmVar = new mm(tl3Var, i4, C, null);
                ih1Var.m0(mmVar);
                obj3 = mmVar;
            }
            kp0.n((pg1) obj3, ih1Var, valueOf);
        } else {
            ih1Var.X();
        }
        ey3Var = ih1Var.u();
        if (ey3Var != null) {
            pg1Var = new pg1() { // from class: nk5
                @Override // defpackage.pg1
                public final Object f(Object obj4, Object obj22) {
                    byte b3 = b2;
                    t45 t45Var = t45.a;
                    int i52 = i2;
                    tl3 tl3Var2 = tl3Var;
                    nm4 nm4Var2 = nm4Var;
                    ih1 ih1Var2 = (ih1) obj4;
                    ((Integer) obj22).getClass();
                    switch (b3) {
                        case u42.s /* 0 */:
                            fl5.f(nm4Var2, tl3Var2, ih1Var2, e44.Z(i52 | 1));
                            break;
                        default:
                            fl5.f(nm4Var2, tl3Var2, ih1Var2, e44.Z(i52 | 1));
                            break;
                    }
                    return t45Var;
                }
            };
            ey3Var.d = pg1Var;
        }
    }

    public static final void g(final int i2, final int i3, g53 g53Var, ih1 ih1Var, final int i4) {
        final g53 g53Var2;
        ih1Var.e0(-382472221);
        int i5 = (ih1Var.d(i2) ? 4 : 2) | i4 | (ih1Var.d(i3) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        if (ih1Var.U(i5 & 1, (i5 & 147) != 146)) {
            g53Var2 = g53Var;
            g53 G = u42.G(g53Var2, 0.0f, 0.0f, f, 0.0f, 11);
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = new z25((byte) 25);
                ih1Var.m0(P);
            }
            g53 a2 = va4.a(G, (bg1) P);
            y80 a3 = w80.a(new np(e, true, new kp((byte) 0)), g70.B, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U = w70.U(ih1Var, a2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a3);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            ih1Var.d0(1531677601);
            int i6 = 0;
            while (i6 < i3) {
                wz.a(b33.p(th4.k(d53.a, d), b80.b(i6 == i2 ? 1.0f : 0.4f, b80.d), q44.a), ih1Var, 0);
                i6++;
            }
            ih1Var.q(false);
            ih1Var.q(true);
        } else {
            g53Var2 = g53Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(i2, i3, g53Var2, i4) { // from class: rk5
                public final /* synthetic */ int o;
                public final /* synthetic */ int p;
                public final /* synthetic */ g53 q;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    fl5.g(this.o, this.p, this.q, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(final defpackage.nm4 r30, final defpackage.gc5 r31, final defpackage.si1 r32, final defpackage.s32 r33, final defpackage.pg1 r34, final defpackage.g53 r35, final boolean r36, final defpackage.dy4 r37, final java.util.List r38, final boolean r39, final boolean r40, boolean r41, defpackage.bg1 r42, final defpackage.pg1 r43, boolean r44, defpackage.ih1 r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.h(nm4, gc5, si1, s32, pg1, g53, boolean, dy4, java.util.List, boolean, boolean, boolean, bg1, pg1, boolean, ih1, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final defpackage.vd5 r23, final defpackage.gc5 r24, final defpackage.si1 r25, final defpackage.s32 r26, final boolean r27, final boolean r28, defpackage.dn1 r29, boolean r30, defpackage.ih1 r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.i(vd5, gc5, si1, s32, boolean, boolean, dn1, boolean, ih1, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0259, code lost:
    
        if (r5 == r2) goto L137;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(defpackage.p12 r36, final defpackage.pg1 r37, final boolean r38, defpackage.dy4 r39, final java.util.List r40, final defpackage.g53 r41, defpackage.gd5 r42, final boolean r43, final defpackage.pg1 r44, defpackage.ab0 r45, defpackage.ih1 r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.j(p12, pg1, boolean, dy4, java.util.List, g53, gd5, boolean, pg1, ab0, ih1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(final defpackage.vd5 r29, final defpackage.gc5 r30, final defpackage.si1 r31, final defpackage.s32 r32, final defpackage.pg1 r33, final defpackage.g53 r34, final boolean r35, final defpackage.dy4 r36, final java.util.List r37, final boolean r38, final boolean r39, defpackage.gd5 r40, boolean r41, final defpackage.pg1 r42, boolean r43, defpackage.ih1 r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.k(vd5, gc5, si1, s32, pg1, g53, boolean, dy4, java.util.List, boolean, boolean, gd5, boolean, pg1, boolean, ih1, int, int, int):void");
    }

    public static final void l(bk bkVar, si1 si1Var, s32 s32Var, float f2, ih1 ih1Var, int i2) {
        int i3;
        si1 si1Var2;
        s32Var.getClass();
        ih1Var.e0(1197988774);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(bkVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            si1Var2 = si1Var;
            i3 |= ih1Var.f(si1Var2) ? 32 : 16;
        } else {
            si1Var2 = si1Var;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(s32Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.c(f2) ? 2048 : 1024;
        }
        byte b2 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            d7.b(si1Var2, th4.k(d53.a, f2), new vn1(0.2237f * f2), b33.C(ih1Var), null, null, null, null, d7.I(-1209560375, new vk5(bkVar, s32Var, f2, b2), ih1Var), ih1Var, ((i3 >> 3) & 14) | 100663296, 240);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xe0((Object) bkVar, si1Var, s32Var, f2, i2, (byte) 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055 A[LOOP:0: B:11:0x004f->B:13:0x0055, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0042 -> B:10:0x0045). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m(defpackage.wq4 r5, defpackage.rs3 r6, defpackage.ax r7) {
        /*
            boolean r0 = r7 instanceof defpackage.el5
            if (r0 == 0) goto L13
            r0 = r7
            el5 r0 = (defpackage.el5) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            el5 r0 = new el5
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.t
            int r1 = r0.u
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2c
            rs3 r5 = r0.s
            wq4 r6 = r0.r
            defpackage.u42.R(r7)
            r4 = r6
            r6 = r5
            r5 = r4
            goto L45
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L33:
            defpackage.u42.R(r7)
        L36:
            r0.r = r5
            r0.s = r6
            r0.u = r2
            java.lang.Object r7 = r5.a(r6, r0)
            bi0 r1 = defpackage.bi0.o
            if (r7 != r1) goto L45
            return r1
        L45:
            qs3 r7 = (defpackage.qs3) r7
            java.util.List r1 = r7.a
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L4f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L5f
            java.lang.Object r3 = r1.next()
            xs3 r3 = (defpackage.xs3) r3
            r3.a()
            goto L4f
        L5f:
            java.util.List r7 = r7.a
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r1 = r7 instanceof java.util.Collection
            if (r1 == 0) goto L71
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L71
            goto L88
        L71:
            java.util.Iterator r7 = r7.iterator()
        L75:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L88
            java.lang.Object r1 = r7.next()
            xs3 r1 = (defpackage.xs3) r1
            boolean r1 = r1.f()
            if (r1 == 0) goto L75
            goto L36
        L88:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl5.m(wq4, rs3, ax):java.lang.Object");
    }

    public static final float n(ih1 ih1Var) {
        Resources resources = (Resources) ih1Var.j(e7.c);
        tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
        boolean f2 = ih1Var.f(resources) | ih1Var.f(tu0Var);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            P = new ey0(Build.VERSION.SDK_INT >= 31 ? tu0Var.O0(resources.getDimension(R.dimen.system_app_widget_background_radius)) : m);
            ih1Var.m0(P);
        }
        return ((ey0) P).o;
    }
}
