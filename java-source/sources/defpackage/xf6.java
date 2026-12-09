package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xf6 {
    public static final void a(final String str, final String str2, final si1 si1Var, final nu nuVar, String str3, ih1 ih1Var, final int i, final int i2) {
        int i3;
        final String str4;
        ih1Var.e0(1201576717);
        int i4 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.f(str2) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.f(nuVar) ? 2048 : 1024);
        int i5 = i2 & 16;
        if (i5 != 0) {
            i3 = i4 | 24576;
        } else {
            i3 = i4 | (ih1Var.f(str3) ? 16384 : 8192);
        }
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            String str5 = i5 != 0 ? null : str3;
            float f = ip1.a;
            e(si1Var, 20.0f, 0.0f, d7.I(-1975719955, new b(nuVar, str2, str, str5, (byte) 27), ih1Var), ih1Var, ((i3 >> 6) & 14) | 3072, 4);
            str4 = str5;
        } else {
            ih1Var.X();
            str4 = str3;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1(str, str2, si1Var, nuVar, str4, i, i2) { // from class: al4
                public final /* synthetic */ String o;
                public final /* synthetic */ String p;
                public final /* synthetic */ si1 q;
                public final /* synthetic */ nu r;
                public final /* synthetic */ String s;
                public final /* synthetic */ byte t;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.t = i2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    xf6.a(this.o, this.p, this.q, this.r, this.s, (ih1) obj, Z, this.t);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final defpackage.bk r9, final defpackage.d52 r10, final defpackage.s32 r11, float r12, defpackage.ih1 r13, final int r14, final int r15) {
        /*
            r1 = -1599537050(0xffffffffa0a90066, float:-2.8629977E-19)
            r13.e0(r1)
            boolean r1 = r13.f(r9)
            if (r1 == 0) goto Le
            r1 = 4
            goto Lf
        Le:
            r1 = 2
        Lf:
            r1 = r1 | r14
            boolean r2 = r13.f(r10)
            if (r2 == 0) goto L19
            r2 = 32
            goto L1b
        L19:
            r2 = 16
        L1b:
            r1 = r1 | r2
            boolean r2 = r13.f(r11)
            if (r2 == 0) goto L25
            r2 = 256(0x100, float:3.59E-43)
            goto L27
        L25:
            r2 = 128(0x80, float:1.794E-43)
        L27:
            r1 = r1 | r2
            r2 = r15 & 8
            if (r2 != 0) goto L35
            boolean r4 = r13.c(r12)
            if (r4 == 0) goto L35
            r4 = 2048(0x800, float:2.87E-42)
            goto L37
        L35:
            r4 = 1024(0x400, float:1.435E-42)
        L37:
            r1 = r1 | r4
            r4 = r1 & 1171(0x493, float:1.641E-42)
            r6 = 1170(0x492, float:1.64E-42)
            r8 = 0
            if (r4 == r6) goto L41
            r4 = 1
            goto L42
        L41:
            r4 = r8
        L42:
            r6 = r1 & 1
            boolean r4 = r13.U(r6, r4)
            if (r4 == 0) goto La8
            r13.Z()
            r4 = r14 & 1
            if (r4 == 0) goto L63
            boolean r4 = r13.B()
            if (r4 == 0) goto L58
            goto L63
        L58:
            r13.X()
            r4 = r15 & 8
            if (r4 == 0) goto L61
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
        L61:
            r2 = r12
            goto L6d
        L63:
            r4 = r15 & 8
            if (r4 == 0) goto L61
            float r2 = defpackage.ip1.a
            r1 = r1 & (-7169(0xffffffffffffe3ff, float:NaN))
            r2 = 1104150528(0x41d00000, float:26.0)
        L6d:
            r13.r()
            if (r9 == 0) goto L92
            r4 = 443191846(0x1a6a9226, float:4.8508124E-23)
            r13.d0(r4)
            r4 = r1 & 14
            int r6 = r1 >> 3
            r6 = r6 & 112(0x70, float:1.57E-43)
            r4 = r4 | r6
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r6 = r4 | r1
            r7 = 20
            r3 = r2
            r2 = 0
            r4 = 0
            r0 = r9
            r1 = r11
            r5 = r13
            defpackage.rk.a(r0, r1, r2, r3, r4, r5, r6, r7)
        L8e:
            r13.q(r8)
            goto La6
        L92:
            r3 = r2
            r0 = 443193048(0x1a6a96d8, float:4.8511916E-23)
            r13.d0(r0)
            int r0 = r1 >> 3
            r0 = r0 & 14
            int r1 = r1 >> 6
            r1 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r1
            g(r10, r3, r13, r0, r8)
            goto L8e
        La6:
            r4 = r3
            goto Lac
        La8:
            r13.X()
            r4 = r12
        Lac:
            ey3 r7 = r13.u()
            if (r7 == 0) goto Lbe
            fl4 r0 = new fl4
            r1 = r9
            r2 = r10
            r3 = r11
            r5 = r14
            r6 = r15
            r0.<init>(r2, r3, r4, r5, r6)
            r7.d = r0
        Lbe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf6.b(bk, d52, s32, float, ih1, int, int):void");
    }

    public static final void c(final bk bkVar, final float f, final s32 s32Var, final nu nuVar, final boolean z, ih1 ih1Var, final int i) {
        zf1 zf1Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-87168542);
        int i2 = i | (ih1Var2.f(bkVar) ? 4 : 2) | (ih1Var2.c(f) ? 32 : 16) | (ih1Var2.f(s32Var) ? 256 : 128) | (ih1Var2.f(nuVar) ? 2048 : 1024) | (ih1Var2.g(z) ? 16384 : 8192);
        if (ih1Var2.U(i2 & 1, (i2 & 9363) != 9362)) {
            Object P = ih1Var2.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = ux5.x(vy3.e);
                ih1Var2.m0(P);
            }
            w83 w83Var = (w83) P;
            Object P2 = ih1Var2.P();
            if (P2 == obj) {
                P2 = ru3.e(ih1Var2);
            }
            u73 u73Var = (u73) P2;
            d53 d53Var = d53.a;
            g53 m = th4.m(d53Var, f);
            t34 t34Var = new t34(0);
            pg1 pg1Var = (pg1) nuVar.j;
            if (pg1Var == null) {
                ih1Var2.d0(1617792632);
                ih1Var2.q(false);
                zf1Var = null;
            } else {
                ih1Var2.d0(1617792633);
                boolean f2 = ((i2 & 14) == 4) | ih1Var2.f(pg1Var);
                Object P3 = ih1Var2.P();
                if (f2 || P3 == obj) {
                    P3 = new yl(pg1Var, bkVar, w83Var, (byte) 6);
                    ih1Var2.m0(P3);
                }
                zf1Var = (zf1) P3;
                ih1Var2.q(false);
            }
            zf1 zf1Var2 = zf1Var;
            int i3 = i2 & 7168;
            int i4 = i2 & 14;
            boolean z2 = (i3 == 2048) | (i4 == 4);
            Object P4 = ih1Var2.P();
            if (z2 || P4 == obj) {
                P4 = new il4(nuVar, bkVar, w83Var, (byte) 0);
                ih1Var2.m0(P4);
            }
            g53 r = e44.r(m, u73Var, false, t34Var, zf1Var2, (zf1) P4, 428);
            boolean z3 = (i3 == 2048) | (i4 == 4);
            Object P5 = ih1Var2.P();
            byte b = 10;
            if (z3 || P5 == obj) {
                P5 = new cy2(bkVar, nuVar, w83Var, b);
                ih1Var2.m0(P5);
            }
            g53 a = va4.a(r, (bg1) P5);
            y80 a2 = w80.a(new np(4.0f, true, new kp((byte) 0)), g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, a);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a2);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            g53 p = z ? d7.p(d53Var, new gl(f, (byte) 10)) : d53Var;
            Object P6 = ih1Var2.P();
            if (P6 == obj) {
                P6 = new he4(w83Var, (byte) 6);
                ih1Var2.m0(P6);
            }
            rk.a(bkVar, s32Var, o35.O(d7.F(p, (bg1) P6), u73Var), f, false, ih1Var2, i4 | ((i2 >> 3) & 112) | ((i2 << 6) & 7168), 16);
            nv4.b(bkVar.b, th4.m(d53Var, f + 16.0f), 0L, 0L, 0L, new vs4(3), 0L, 2, false, 1, 0, uo.k, ih1Var, 0, 24960, 109564);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1(f, s32Var, nuVar, z, i) { // from class: kl4
                public final /* synthetic */ float p;
                public final /* synthetic */ s32 q;
                public final /* synthetic */ nu r;
                public final /* synthetic */ boolean s;

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(1);
                    xf6.c(bk.this, this.p, this.q, this.r, this.s, (ih1) obj2, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void d(List list, si1 si1Var, s32 s32Var, nu nuVar, boolean z, ih1 ih1Var, int i) {
        boolean z2;
        ih1Var.e0(-307159610);
        int i2 = i | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.f(s32Var) ? 256 : 128) | (ih1Var.f(nuVar) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            z2 = z;
            e(si1Var, 0.0f, 14.0f, d7.I(-19108634, new ll0(list, s32Var, nuVar, z2), ih1Var), ih1Var, ((i2 >> 3) & 14) | 3456, 2);
        } else {
            z2 = z;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new af0(list, si1Var, s32Var, nuVar, z2, i);
        }
    }

    public static final void e(final si1 si1Var, float f, float f2, final ab0 ab0Var, ih1 ih1Var, final int i, final int i2) {
        si1 si1Var2;
        int i3;
        final float f3;
        float f4;
        final float f5;
        final float f6;
        int i4;
        final float f7;
        int i5;
        int i6;
        ih1Var.e0(-926747692);
        if ((i & 6) == 0) {
            si1Var2 = si1Var;
            i3 = (ih1Var.f(si1Var2) ? 4 : 2) | i;
        } else {
            si1Var2 = si1Var;
            i3 = i;
        }
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                f3 = f;
                if (ih1Var.c(f3)) {
                    i6 = 32;
                    i3 |= i6;
                }
            } else {
                f3 = f;
            }
            i6 = 16;
            i3 |= i6;
        } else {
            f3 = f;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                f4 = f2;
                if (ih1Var.c(f4)) {
                    i5 = 256;
                    i3 |= i5;
                }
            } else {
                f4 = f2;
            }
            i5 = 128;
            i3 |= i5;
        } else {
            f4 = f2;
        }
        if ((i & 3072) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                if ((i2 & 2) != 0) {
                    float f8 = ip1.a;
                    i3 &= -113;
                    f3 = 16.0f;
                }
                if ((i2 & 4) != 0) {
                    i4 = i3 & (-897);
                    f7 = f3;
                    ih1Var.r();
                    g53 d = th4.d(d53.a, 1.0f);
                    float f9 = ip1.a;
                    int i7 = (i4 & 14) | 102236208;
                    d7.b(si1Var2, d, new vn1(32.0f), b33.S(ih1Var), null, null, ri1.q, null, d7.I(-2110187183, new qg1() { // from class: dl4
                        @Override // defpackage.qg1
                        public final Object e(Object obj, Object obj2, Object obj3) {
                            ih1 ih1Var2 = (ih1) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            ((a00) obj).getClass();
                            if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                                g53 d2 = th4.d(d53.a, 1.0f);
                                float f10 = f3;
                                g53 F = u42.F(d2, f10, f10, f10, f7);
                                i33 c = wz.c(g70.p, false);
                                int hashCode = Long.hashCode(ih1Var2.T);
                                to3 l = ih1Var2.l();
                                g53 U = w70.U(ih1Var2, F);
                                sb0.d.getClass();
                                ih1Var2.g0();
                                if (ih1Var2.S) {
                                    ih1Var2.k(gl2.g0);
                                } else {
                                    ih1Var2.p0();
                                }
                                lo4.d(c53.t, ih1Var2, c);
                                lo4.d(c53.s, ih1Var2, l);
                                lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                                lo4.c(ih1Var2);
                                lo4.d(c53.r, ih1Var2, U);
                                ab0Var.f(ih1Var2, 0);
                                ih1Var2.q(true);
                            } else {
                                ih1Var2.X();
                            }
                            return t45.a;
                        }
                    }, ih1Var), ih1Var, i7, 176);
                    float f10 = f3;
                    f6 = f7;
                    f5 = f10;
                }
            } else {
                ih1Var.X();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            float f11 = f4;
            i4 = i3;
            f7 = f11;
            ih1Var.r();
            g53 d2 = th4.d(d53.a, 1.0f);
            float f92 = ip1.a;
            int i72 = (i4 & 14) | 102236208;
            d7.b(si1Var2, d2, new vn1(32.0f), b33.S(ih1Var), null, null, ri1.q, null, d7.I(-2110187183, new qg1() { // from class: dl4
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((a00) obj).getClass();
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        g53 d22 = th4.d(d53.a, 1.0f);
                        float f102 = f3;
                        g53 F = u42.F(d22, f102, f102, f102, f7);
                        i33 c = wz.c(g70.p, false);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, F);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(gl2.g0);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(c53.t, ih1Var2, c);
                        lo4.d(c53.s, ih1Var2, l);
                        lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                        lo4.c(ih1Var2);
                        lo4.d(c53.r, ih1Var2, U);
                        ab0Var.f(ih1Var2, 0);
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, i72, 176);
            float f102 = f3;
            f6 = f7;
            f5 = f102;
        } else {
            ih1Var.X();
            f5 = f3;
            f6 = f4;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: el4
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    xf6.e(si1.this, f5, f6, ab0Var, (ih1) obj, e44.Z(i | 1), i2);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x02ab, code lost:
    
        if (r6 == r3) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(java.lang.String r57, defpackage.bg1 r58, defpackage.zf1 r59, java.lang.String r60, defpackage.qc1 r61, boolean r62, defpackage.ih1 r63, int r64) {
        /*
            Method dump skipped, instructions count: 939
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf6.f(java.lang.String, bg1, zf1, java.lang.String, qc1, boolean, ih1, int):void");
    }

    public static final void g(final d52 d52Var, final float f, ih1 ih1Var, final int i, final int i2) {
        int i3;
        ih1Var.e0(-192418697);
        if ((i & 6) == 0) {
            i3 = (ih1Var.f(d52Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && ih1Var.c(f)) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var.Z();
            if ((i & 1) != 0 && !ih1Var.B()) {
                ih1Var.X();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
            } else if ((i2 & 2) != 0) {
                float f2 = ip1.a;
                i3 &= -113;
                f = 26.0f;
            }
            ih1Var.r();
            d53 d53Var = d53.a;
            g53 p = b33.p(th4.k(d53Var, f), b80.b(0.22f, b80.d), q44.a(0.2413793f * f));
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, p);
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
            r32.a(d52Var, null, th4.k(d53Var, 0.62068963f * f), 0L, ih1Var, (i3 & 14) | 48, 8);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: vk4
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(i | 1);
                    xf6.g(d52.this, f, (ih1) obj, Z, i2);
                    return t45.a;
                }
            };
        }
    }

    public static final void h(g53 g53Var, ih1 ih1Var, int i) {
        ih1Var.e0(613497120);
        if (ih1Var.U(i & 1, (i & 3) != 2)) {
            wz.a(b33.p(th4.e(g53Var, 1.0f), b80.b(0.2f, b80.d), e44.c), ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q61(g53Var, i, (byte) 3);
        }
    }

    public static final void i(String str, ih1 ih1Var, int i) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1425958134);
        int i2 = i | (ih1Var2.f(str) ? 4 : 2);
        if (ih1Var2.U(i2 & 1, (i2 & 3) != 2)) {
            List K = ko4.K(str, new char[]{' '}, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : K) {
                if (!ko4.C((String) obj)) {
                    arrayList.add(obj);
                }
            }
            List K0 = v70.K0(arrayList, 2);
            Object P = ih1Var2.P();
            if (P == yb0.a) {
                P = new c84((byte) 15);
                ih1Var2.m0(P);
            }
            String A0 = v70.A0(K0, "", null, null, (bg1) P, 30);
            float f = ip1.a;
            g53 p = b33.p(th4.k(d53.a, 26.0f), b80.b(0.22f, b80.d), q44.a);
            i33 c = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, p);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            nv4.b(A0, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 0, 0, 131070);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ir1(str, i, (byte) 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final java.lang.String r45, final defpackage.zf1 r46, defpackage.g53 r47, java.lang.String r48, boolean r49, boolean r50, boolean r51, java.lang.String r52, defpackage.qg1 r53, defpackage.zf1 r54, final defpackage.ab0 r55, defpackage.ih1 r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf6.j(java.lang.String, zf1, g53, java.lang.String, boolean, boolean, boolean, java.lang.String, qg1, zf1, ab0, ih1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(java.lang.String r25, boolean r26, defpackage.ab0 r27, defpackage.ih1 r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf6.k(java.lang.String, boolean, ab0, ih1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final defpackage.bm4 r25, final defpackage.si1 r26, final defpackage.s32 r27, final defpackage.bg1 r28, defpackage.g53 r29, final defpackage.nu r30, defpackage.yf r31, defpackage.vy3 r32, boolean r33, boolean r34, defpackage.ih1 r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xf6.l(bm4, si1, s32, bg1, g53, nu, yf, vy3, boolean, boolean, ih1, int, int):void");
    }

    public static final void m(ol4 ol4Var, final si1 si1Var, final bg1 bg1Var, final bg1 bg1Var2, final bg1 bg1Var3, final bg1 bg1Var4, final zf1 zf1Var, ih1 ih1Var, int i) {
        int i2;
        bg1Var.getClass();
        bg1Var2.getClass();
        bg1Var3.getClass();
        bg1Var4.getClass();
        zf1Var.getClass();
        ih1Var.e0(-1096788112);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var.f(ol4Var) : ih1Var.h(ol4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(bg1Var2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var.h(bg1Var3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ih1Var.h(bg1Var4) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 1048576 : 524288;
        }
        if (ih1Var.U(i2 & 1, (599187 & i2) != 599186)) {
            final Context context = (Context) ih1Var.j(e7.b);
            b33.e(ol4Var, null, false, d7.I(-1280295097, new rg1() { // from class: wk4
                @Override // defpackage.rg1
                public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i3;
                    Object obj5;
                    final byte b;
                    Object obj6;
                    String str;
                    Object obj7;
                    yf yfVar = (yf) obj;
                    final ol4 ol4Var2 = (ol4) obj2;
                    ih1 ih1Var2 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    yfVar.getClass();
                    ol4Var2.getClass();
                    if ((intValue & 6) == 0) {
                        i3 = ((intValue & 8) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 4 : 2) | intValue;
                    } else {
                        i3 = intValue;
                    }
                    if ((intValue & 48) == 0) {
                        i3 |= (intValue & 64) == 0 ? ih1Var2.f(ol4Var2) : ih1Var2.h(ol4Var2) ? 32 : 16;
                    }
                    if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
                        String d = ho4.d(2131756051, ih1Var2);
                        String d2 = ho4.d(2131756080, ih1Var2);
                        boolean j = x92.j(ol4Var2.a.a.a, context.getPackageName());
                        vy3 vy3Var = ol4Var2.b;
                        ih1Var2.d0(-2002926156);
                        s52 s52Var = ol4Var2.c;
                        ArrayList arrayList = new ArrayList(w70.s(s52Var, 10));
                        Iterator<E> it = s52Var.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            obj5 = yb0.a;
                            if (!hasNext) {
                                break;
                            }
                            sn snVar = (sn) it.next();
                            String str2 = snVar.c;
                            bg1 bg1Var5 = bg1Var2;
                            boolean f = ih1Var2.f(bg1Var5) | ih1Var2.h(snVar);
                            Object P = ih1Var2.P();
                            if (f || P == obj5) {
                                str = d2;
                                Object qiVar = new qi(bg1Var5, snVar, (byte) 2);
                                ih1Var2.m0(qiVar);
                                obj7 = qiVar;
                            } else {
                                str = d2;
                                obj7 = P;
                            }
                            zf1 zf1Var2 = (zf1) obj7;
                            bg1 bg1Var6 = bg1Var;
                            boolean f2 = ih1Var2.f(bg1Var6) | ih1Var2.h(snVar);
                            Object P2 = ih1Var2.P();
                            if (f2 || P2 == obj5) {
                                P2 = new qi(bg1Var6, snVar, (byte) 3);
                                ih1Var2.m0(P2);
                            }
                            arrayList.add(new c43(str2, zf1Var2, null, null, (zf1) P2, 28));
                            d2 = str;
                        }
                        String str3 = d2;
                        ih1Var2.q(false);
                        d52 d52Var = (d52) uf2.s.getValue();
                        final bg1 bg1Var7 = bg1Var3;
                        int i4 = i3 & 112;
                        boolean f3 = ih1Var2.f(bg1Var7) | (i4 == 32 || ((i3 & 64) != 0 && ih1Var2.h(ol4Var2)));
                        Object P3 = ih1Var2.P();
                        if (f3 || P3 == obj5) {
                            b = 0;
                            Object obj8 = new zf1() { // from class: jl4
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b2 = b;
                                    t45 t45Var = t45.a;
                                    ol4 ol4Var3 = ol4Var2;
                                    bg1 bg1Var8 = bg1Var7;
                                    switch (b2) {
                                        case u42.s /* 0 */:
                                            bg1Var8.k(ol4Var3.a);
                                            break;
                                        default:
                                            bg1Var8.k(ol4Var3.a);
                                            break;
                                    }
                                    return t45Var;
                                }
                            };
                            ih1Var2.m0(obj8);
                            obj6 = obj8;
                        } else {
                            b = 0;
                            obj6 = P3;
                        }
                        ArrayList G0 = v70.G0(arrayList, new c43(d, null, d52Var, null, (zf1) obj6, 26));
                        d52 d52Var2 = (d52) uf2.r.getValue();
                        final bg1 bg1Var8 = bg1Var4;
                        int i5 = (ih1Var2.f(bg1Var8) ? 1 : 0) | ((i4 == 32 || ((i3 & 64) != 0 && ih1Var2.h(ol4Var2))) ? (byte) 1 : b);
                        Object P4 = ih1Var2.P();
                        Object obj9 = P4;
                        if (i5 != 0 || P4 == obj5) {
                            final byte b2 = 1;
                            Object obj10 = new zf1() { // from class: jl4
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b22 = b2;
                                    t45 t45Var = t45.a;
                                    ol4 ol4Var3 = ol4Var2;
                                    bg1 bg1Var82 = bg1Var8;
                                    switch (b22) {
                                        case u42.s /* 0 */:
                                            bg1Var82.k(ol4Var3.a);
                                            break;
                                        default:
                                            bg1Var82.k(ol4Var3.a);
                                            break;
                                    }
                                    return t45Var;
                                }
                            };
                            ih1Var2.m0(obj10);
                            obj9 = obj10;
                        }
                        c43 c43Var = new c43(str3, null, d52Var2, null, (zf1) obj9, 18);
                        if (j) {
                            c43Var = null;
                        }
                        fm1.c(vy3Var, o35.Y(v70.F0(G0, w70.S(c43Var))), si1Var, zf1Var, null, kp0.V(d53.a, "spotlightMenu"), 0.0f, yfVar, false, false, ih1Var2, ((i3 << 21) & 29360128) | 196608, 848);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3080 | (i2 & 14), 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new wj(ol4Var, si1Var, bg1Var, bg1Var2, bg1Var3, bg1Var4, zf1Var, i);
        }
    }

    public static final void n(String str, bg1 bg1Var, zf1 zf1Var, si1 si1Var, yf yfVar, vy3 vy3Var, boolean z, g53 g53Var, boolean z2, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        int i2;
        boolean z3;
        Object c;
        qc1 qc1Var;
        qm3 qm3Var;
        lm4 c0;
        y15 c2;
        bg1 bg1Var2;
        float f;
        Object obj;
        qm3 qm3Var2;
        boolean z4;
        g53 g53Var2;
        boolean z5;
        ih1Var.e0(-1357572399);
        int i3 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.h(bg1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.f(si1Var) ? 2048 : 1024) | (ih1Var.f(yfVar) ? 16384 : 8192) | (ih1Var.f(vy3Var) ? 131072 : 65536) | (ih1Var.g(z) ? 1048576 : 524288) | (ih1Var.f(g53Var) ? 8388608 : 4194304) | (ih1Var.g(z2) ? 67108864 : 33554432);
        if (ih1Var.U(i3 & 1, (38347923 & i3) != 38347922)) {
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (P == obj2) {
                P = new qc1();
                ih1Var.m0(P);
            }
            qc1 qc1Var2 = (qc1) P;
            Boolean valueOf = Boolean.valueOf(z2);
            boolean z6 = (i3 & 234881024) == 67108864;
            Object P2 = ih1Var.P();
            ne0 ne0Var = null;
            if (z6 || P2 == obj2) {
                P2 = new im(z2, qc1Var2, ne0Var, (byte) 1);
                ih1Var.m0(P2);
            }
            kp0.n((pg1) P2, ih1Var, valueOf);
            Object P3 = ih1Var.P();
            if (P3 == obj2) {
                P3 = ru3.f(0, ih1Var);
            }
            qm3 qm3Var3 = (qm3) P3;
            boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            a25 c3 = yfVar != null ? yfVar.c() : null;
            if (c3 == null) {
                ih1Var.d0(-2026649769);
                ih1Var.q(false);
                i2 = i3;
                qc1Var = qc1Var2;
                qm3Var = qm3Var3;
                c2 = null;
            } else {
                ih1Var.d0(1043002858);
                if (c3.g()) {
                    i2 = i3;
                    z3 = false;
                    ih1Var.d0(1666827533);
                    ih1Var.q(false);
                    c = c3.c();
                } else {
                    ih1Var.d0(1666573488);
                    boolean f2 = ih1Var.f(c3);
                    c = ih1Var.P();
                    if (f2 || c == obj2) {
                        xi4 x = x92.x();
                        if (x != null) {
                            i2 = i3;
                            bg1Var2 = x.e();
                        } else {
                            i2 = i3;
                            bg1Var2 = null;
                        }
                        xi4 I = x92.I(x);
                        try {
                            Object c4 = c3.c();
                            x92.Z(x, I, bg1Var2);
                            ih1Var.m0(c4);
                            c = c4;
                        } catch (Throwable th) {
                            x92.Z(x, I, bg1Var2);
                            throw th;
                        }
                    } else {
                        i2 = i3;
                    }
                    z3 = false;
                    ih1Var.q(false);
                }
                d41 d41Var = (d41) c;
                ih1Var.d0(-501070628);
                d41 d41Var2 = d41.p;
                float f3 = d41Var == d41Var2 ? 1.0f : 0.0f;
                ih1Var.q(z3);
                Float valueOf2 = Float.valueOf(f3);
                boolean f4 = ih1Var.f(c3);
                Object P4 = ih1Var.P();
                if (f4 || P4 == obj2) {
                    P4 = mj4.b(new em1(c3, (byte) 26));
                    ih1Var.m0(P4);
                }
                d41 d41Var3 = (d41) ((hn4) P4).getValue();
                ih1Var.d0(-501070628);
                float f5 = d41Var3 == d41Var2 ? 1.0f : 0.0f;
                ih1Var.q(false);
                Float valueOf3 = Float.valueOf(f5);
                boolean f6 = ih1Var.f(c3);
                Object P5 = ih1Var.P();
                if (f6 || P5 == obj2) {
                    qc1Var = qc1Var2;
                    P5 = mj4.b(new em1(c3, (byte) 27));
                    ih1Var.m0(P5);
                } else {
                    qc1Var = qc1Var2;
                }
                w15 w15Var = (w15) ((hn4) P5).getValue();
                w15Var.getClass();
                ih1Var.d0(-767840978);
                if (w15Var.d() == d41Var2) {
                    c0 = to.e();
                    qm3Var = qm3Var3;
                } else {
                    qk0 qk0Var = to.a;
                    qm3Var = qm3Var3;
                    c0 = or4.c0(1.0f, 256.0f, null, 4);
                }
                ih1Var.q(false);
                c2 = pk4.c(c3, valueOf2, valueOf3, c0, ih1Var);
                ih1Var.q(false);
            }
            boolean f7 = ih1Var.f(c2);
            Object P6 = ih1Var.P();
            if (f7 || P6 == obj2) {
                P6 = new pa4(c2, (byte) 2);
                ih1Var.m0(P6);
            }
            zf1 zf1Var2 = (zf1) P6;
            boolean z7 = (i2 & 57344) == 16384;
            Object P7 = ih1Var.P();
            if (z7 || P7 == obj2) {
                P7 = new vf3(yfVar, (byte) 10);
                ih1Var.m0(P7);
            }
            zf1 zf1Var3 = (zf1) P7;
            Object obj3 = (y84) ih1Var.j(z84.a);
            boolean f8 = ih1Var.f(zf1Var2) | ih1Var.f(obj3);
            Object P8 = ih1Var.P();
            if (f8 || P8 == obj2) {
                P8 = new pj4((Object) zf1Var2, obj3, (ne0) null, (byte) 1);
                ih1Var.m0(P8);
            }
            kp0.o(obj3, c2, (pg1) P8, ih1Var);
            boolean f9 = ih1Var.f(obj3);
            Object P9 = ih1Var.P();
            if (f9 || P9 == obj2) {
                P9 = new fa4(obj3, (byte) 3);
                ih1Var.m0(P9);
            }
            kp0.i(obj3, (bg1) P9, ih1Var);
            boolean z8 = (booleanValue || vy3Var == null || vy3Var.equals(vy3.e)) ? false : true;
            boolean z9 = z8 && !z;
            String d = ho4.d(2131756071, ih1Var);
            WeakHashMap weakHashMap = lf5.w;
            me meVar = wn4.c(ih1Var).c;
            if (meVar.e().d > 0) {
                float f10 = ip1.a;
                f = 8.0f;
            } else {
                float f11 = ip1.a;
                f = 36.0f;
            }
            g53 e = th4.e(th4.d(u42.E(g53Var, ((ey0) te.a(f, to.e(), "inset", ih1Var, 384).getValue()).o, 0.0f, 2), 1.0f), 48.0f);
            i33 c5 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, e);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c5);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            int i4 = i2 & 3670016;
            boolean g = ih1Var.g(z8) | (i4 == 1048576) | ih1Var.f(zf1Var3) | ((i2 & 458752) == 131072) | ih1Var.f(zf1Var2);
            Object P10 = ih1Var.P();
            if (g || P10 == obj2) {
                obj = obj2;
                qm3Var2 = qm3Var;
                z4 = false;
                Object ie3Var = new ie3(z8, z, zf1Var3, vy3Var, zf1Var2, qm3Var2);
                zf1Var2 = zf1Var2;
                ih1Var.m0(ie3Var);
                P10 = ie3Var;
            } else {
                obj = obj2;
                qm3Var2 = qm3Var;
                z4 = false;
            }
            g53 z10 = u42.z(d53.a, (qg1) P10);
            boolean g2 = ih1Var.g(booleanValue) | ih1Var.f(zf1Var2);
            if (i4 == 1048576) {
                z4 = true;
            }
            boolean f12 = g2 | z4 | ih1Var.f(zf1Var3) | ih1Var.g(z9);
            Object P11 = ih1Var.P();
            if (f12 || P11 == obj) {
                g53Var2 = z10;
                boolean z11 = z9;
                Object tl0Var = new tl0(booleanValue, zf1Var2, z, zf1Var3, z11);
                z5 = z11;
                ih1Var.m0(tl0Var);
                P11 = tl0Var;
            } else {
                z5 = z9;
                g53Var2 = z10;
            }
            ih1Var2 = ih1Var;
            d7.b(si1Var, kp0.V(n63.C(g53Var2, (bg1) P11), "spotlightField"), un1.a, b33.C(ih1Var), null, null, ri1.q, null, d7.I(-1897789074, new qf0(z5, zf1Var2, d, qm3Var2, str, bg1Var, zf1Var, qc1Var, z2), ih1Var), ih1Var2, ((i2 >> 9) & 14) | 102236544, 176);
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ll4(str, bg1Var, zf1Var, si1Var, yfVar, vy3Var, z, g53Var, z2, i);
        }
    }

    public static final void o(dm3 dm3Var, si1 si1Var, bg1 bg1Var, zf1 zf1Var, ih1 ih1Var, int i) {
        int i2;
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(-2035972184);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(dm3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(bg1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.h(zf1Var) ? 2048 : 1024;
        }
        byte b = 1;
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            b33.e(dm3Var, null, false, d7.I(-2026523210, new v32(bg1Var, si1Var, zf1Var, b), ih1Var), ih1Var, (i2 & 14) | 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new xa0((Object) dm3Var, (Object) si1Var, (Object) bg1Var, (Object) zf1Var, i, (byte) 4);
        }
    }

    public static final vy3 p(vy3 vy3Var, vy3 vy3Var2, float f) {
        vy3Var.getClass();
        float x = b33.x(f, 0.0f, 1.0f);
        float pow = 1.0f - ((float) Math.pow(1.0f - x, 1.5d));
        long c = a43.c(vy3Var.c(), vy3Var2.c(), x);
        int i = (int) (c >> 32);
        float b = x47.b(vy3Var.c - vy3Var.a, vy3Var2.c - vy3Var2.a, pow) / 2.0f;
        int i2 = (int) (c & 4294967295L);
        float b2 = x47.b(vy3Var.d - vy3Var.b, vy3Var2.d - vy3Var2.b, pow) / 2.0f;
        return new vy3(Float.intBitsToFloat(i) - b, Float.intBitsToFloat(i2) - b2, Float.intBitsToFloat(i) + b, Float.intBitsToFloat(i2) + b2);
    }

    public static mp4 q(Bitmap bitmap) {
        int i = 16;
        int width = (bitmap.getWidth() + 15) / 16;
        int height = (bitmap.getHeight() + 15) / 16;
        float[] fArr = new float[width * height];
        int[] iArr = new int[bitmap.getWidth() * 16];
        int i2 = 0;
        while (i2 < height) {
            int i3 = i2 * 16;
            int min = Math.min(i, bitmap.getHeight() - i3);
            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, i3, bitmap.getWidth(), min);
            int i4 = 0;
            while (i4 < width) {
                int i5 = i4 * 16;
                int min2 = Math.min(i, bitmap.getWidth() - i5);
                long j = 0;
                for (int i6 = 0; i6 < min; i6++) {
                    int i7 = i5;
                    while (i7 < i5 + min2) {
                        j += iArr[(bitmap.getWidth() * i6) + i7] >>> 24;
                        i7++;
                        i4 = i4;
                    }
                }
                int i8 = i4;
                fArr[(i2 * width) + i8] = j / ((min2 * 255.0f) * min);
                i4 = i8 + 1;
                i = 16;
            }
            i2++;
            i = 16;
        }
        return new mp4(bitmap.getWidth(), bitmap.getHeight(), fArr);
    }
}
