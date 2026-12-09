package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j46 {
    public final /* synthetic */ byte a = 2;

    public static final void a(final mi5 mi5Var, final cu1 cu1Var, final r40 r40Var, final si1 si1Var, final s32 s32Var, ih1 ih1Var, int i) {
        ih1Var.e0(1846465314);
        int i2 = i | (ih1Var.f(mi5Var) ? 4 : 2) | (ih1Var.f(cu1Var) ? 32 : 16) | (ih1Var.f(r40Var) ? 256 : 128) | (ih1Var.f(si1Var) ? 2048 : 1024) | (ih1Var.f(s32Var) ? 16384 : 8192);
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            ih1Var.d0(631678483);
            final float L0 = ((tu0) ih1Var.j(qc0.h)).L0((int) (((mp2) ((be5) ih1Var.j(qc0.u))).a() >> 32));
            ih1Var.q(false);
            g53 C = u42.C(th4.c, 8.0f);
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = new zd3((byte) 14);
                ih1Var.m0(P);
            }
            ux5.a(va4.a(C, (bg1) P), null, d7.I(500332428, new qg1() { // from class: jk3
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    long a;
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var2.f(e00Var) ? 4 : 2;
                    }
                    boolean z = false;
                    if (ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                        float c = e00Var.c();
                        cu1 cu1Var2 = cu1.this;
                        float f = c / cu1Var2.a;
                        float b = e00Var.b() / cu1Var2.b;
                        float f2 = ((ey0) or4.J(new ey0(f), new ey0(b))).o * 0.7f;
                        r40 r40Var2 = r40Var;
                        if (r40Var2 != null) {
                            a = or4.a(r40Var2.a, r40Var2.b);
                        } else {
                            float f3 = (L0 - (li5.o * 2.0f)) / cu1Var2.a;
                            a = or4.a(f3, (b / f) * f3);
                        }
                        long j = a;
                        float min = Math.min(f / iy0.b(j), b / iy0.a(j));
                        for (dr3 dr3Var : mi5Var.b) {
                            fr3 fr3Var = dr3Var.b;
                            jk4 jk4Var = fr3Var.b;
                            p40 p40Var = fr3Var.a;
                            g53 z2 = ux5.z(d53.a, p40Var.a * f, p40Var.b * b);
                            int i3 = jk4Var.a;
                            float f4 = jk4Var.b;
                            g53 l = th4.l(z2, i3 * f, b * f4);
                            i33 c2 = wz.c(g70.t, z);
                            int hashCode = Long.hashCode(ih1Var2.T);
                            to3 l2 = ih1Var2.l();
                            g53 U = w70.U(ih1Var2, l);
                            sb0.d.getClass();
                            ih1Var2.g0();
                            if (ih1Var2.S) {
                                ih1Var2.k(gl2.g0);
                            } else {
                                ih1Var2.p0();
                            }
                            lo4.d(c53.t, ih1Var2, c2);
                            lo4.d(c53.s, ih1Var2, l2);
                            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                            lo4.c(ih1Var2);
                            lo4.d(c53.r, ih1Var2, U);
                            j46.b(dr3Var.a, or4.a(iy0.b(j) * jk4Var.a, iy0.a(j) * f4), min, f2, ((ey0) or4.J(new ey0(f), new ey0(b))).o + f2, si1Var, s32Var, ih1Var2, 0);
                            ih1Var2.q(true);
                            z = false;
                        }
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nl(mi5Var, cu1Var, r40Var, si1Var, s32Var, i);
        }
    }

    public static final void b(final p12 p12Var, final long j, final float f, final float f2, final float f3, final si1 si1Var, final s32 s32Var, ih1 ih1Var, final int i) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1138526851);
        int i2 = i | (ih1Var2.f(p12Var) ? 4 : 2) | (ih1Var2.e(j) ? 32 : 16) | (ih1Var2.c(f) ? 256 : 128) | (ih1Var2.c(f2) ? 2048 : 1024) | (ih1Var2.c(f3) ? 16384 : 8192) | (ih1Var2.f(si1Var) ? 131072 : 65536) | (ih1Var2.f(s32Var) ? 1048576 : 524288);
        byte b = 0;
        if (!ih1Var2.U(i2 & 1, (599187 & i2) != 599186)) {
            ih1Var2.X();
        } else if (p12Var instanceof vq1) {
            ih1Var2.d0(1092363663);
            int i3 = i2 >> 3;
            e(j, f, d7.I(582212092, new kk3(p12Var, si1Var, b), ih1Var2), ih1Var2, (i3 & 14) | 384 | (i3 & 112));
            ih1Var2 = ih1Var2;
            ih1Var2.q(false);
        } else if (p12Var instanceof vd5) {
            ih1Var2.d0(1092369280);
            int i4 = i2 >> 3;
            e(j, f, d7.I(-1123579917, new kl(p12Var, si1Var, s32Var), ih1Var2), ih1Var2, (i4 & 14) | 384 | (i4 & 112));
            ih1Var2 = ih1Var2;
            ih1Var2.q(false);
        } else if (p12Var instanceof nm4) {
            ih1Var2.d0(1092377367);
            nm4 nm4Var = (nm4) p12Var;
            s52 s52Var = nm4Var.b;
            int i5 = nm4Var.c;
            b((p12) ((i5 < 0 || i5 >= s52Var.size()) ? (p12) v70.v0(s52Var) : s52Var.get(i5)), j, f, f2, f3, si1Var, s32Var, ih1Var2, i2 & 4194288);
            ih1Var2 = ih1Var2;
            ih1Var2.q(false);
        } else if (p12Var instanceof md1) {
            ih1Var2.d0(1092385062);
            int i6 = i2 & 14;
            int i7 = i2 >> 12;
            li5.k(p12Var, si1Var, s32Var, ((md1) p12Var).d ? f3 : f2, null, null, ih1Var2, i6 | (i7 & 112) | (i7 & 896), 48);
            ih1Var2.q(false);
        } else {
            ih1Var2.d0(1092387942);
            int i8 = i2 >> 12;
            li5.k(p12Var, si1Var, s32Var, f2, null, null, ih1Var2, (i2 & 14) | (i8 & 112) | (i8 & 896) | (i2 & 7168), 48);
            ih1Var2.q(false);
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1(j, f, f2, f3, si1Var, s32Var, i) { // from class: lk3
                public final /* synthetic */ long p;
                public final /* synthetic */ float q;
                public final /* synthetic */ float r;
                public final /* synthetic */ float s;
                public final /* synthetic */ si1 t;
                public final /* synthetic */ s32 u;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    j46.b(p12.this, this.p, this.q, this.r, this.s, this.t, this.u, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final defpackage.mi5 r45, int r46, final int r47, final boolean r48, final boolean r49, final defpackage.cu1 r50, final defpackage.r40 r51, final defpackage.si1 r52, final defpackage.s32 r53, final defpackage.pg1 r54, final defpackage.bg1 r55, final defpackage.zf1 r56, final defpackage.zf1 r57, final defpackage.zf1 r58, defpackage.ih1 r59, final int r60) {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j46.c(mi5, int, int, boolean, boolean, cu1, r40, si1, s32, pg1, bg1, zf1, zf1, zf1, ih1, int):void");
    }

    public static final void d(final s52 s52Var, final int i, final cu1 cu1Var, final si1 si1Var, final s32 s32Var, zf1 zf1Var, final bg1 bg1Var, final pg1 pg1Var, final bg1 bg1Var2, zf1 zf1Var2, g53 g53Var, final r40 r40Var, ih1 ih1Var, int i2) {
        g53 g53Var2;
        yt1 yt1Var;
        np npVar;
        np npVar2;
        wl2 wl2Var;
        ih1 ih1Var2 = ih1Var;
        s52Var.getClass();
        cu1Var.getClass();
        s32Var.getClass();
        zf1Var.getClass();
        bg1Var.getClass();
        pg1Var.getClass();
        bg1Var2.getClass();
        zf1Var2.getClass();
        ih1Var2.e0(1002554098);
        int i3 = i2 | (ih1Var2.f(s52Var) ? 4 : 2) | (ih1Var2.d(i) ? 32 : 16) | (ih1Var2.f(cu1Var) ? 256 : 128) | (ih1Var2.f(si1Var) ? 2048 : 1024) | (ih1Var2.f(s32Var) ? 16384 : 8192) | (ih1Var2.h(zf1Var) ? 131072 : 65536) | (ih1Var2.h(bg1Var) ? 1048576 : 524288) | (ih1Var2.h(pg1Var) ? 8388608 : 4194304) | (ih1Var2.h(bg1Var2) ? 67108864 : 33554432) | (ih1Var2.h(zf1Var2) ? 536870912 : 268435456);
        int i4 = 6 | (ih1Var2.f(r40Var) ? ' ' : (char) 16);
        int i5 = i3 & 306783379;
        byte b = 0;
        if (ih1Var2.U(i3 & 1, (i5 == 306783378 && (i4 & 19) == 18) ? false : true)) {
            n63.a(false, zf1Var2, ih1Var2, (i3 >> 24) & 112, 1);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(null);
                ih1Var2.m0(P);
            }
            final w83 w83Var = (w83) P;
            g53 p = b33.p(th4.c, b80.b(0.35f, b80.b), e44.c);
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = fj.o;
                ih1Var2.m0(P2);
            }
            g53 V = kp0.V(u42.E(or4.Z(tq4.a(p, t45.a, (PointerInputEventHandler) P2)), 16.0f, 0.0f, 2), "homePageManager");
            y80 a = w80.a(new np(12.0f, true, new kp(b)), g70.B, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, V);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            d53 d53Var = d53.a;
            g53 G = u42.G(th4.d(d53Var, 1.0f), 0.0f, 8.0f, 0.0f, 0.0f, 13);
            u44 a2 = t44.a(x92.a, g70.z, ih1Var2, 48);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, G);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a2);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            nv4.b(ho4.d(2131755525, ih1Var2), new wl2(1.0f, true), b80.d, 0L, 0L, null, 0L, 0, false, 0, 0, uo.d, ih1Var, 384, 0, 131064);
            hj1.b(zf1Var, si1Var, ho4.d(2131755515, ih1Var), null, false, null, my5.a, ih1Var, ((i3 >> 15) & 14) | 1572864 | ((i3 >> 6) & 112), 56);
            ik4.a(ih1Var, th4.m(d53Var, 8.0f));
            hj1.c(si1Var, null, zf1Var2, null, false, my5.b, ih1Var, ((i3 >> 9) & 14) | 196608 | ((i3 >> 21) & 896), 26);
            ih1Var.q(true);
            yt1 yt1Var2 = new yt1(150.0f);
            np npVar3 = new np(16.0f, true, new kp(r9));
            np npVar4 = new np(16.0f, true, new kp(r9));
            wl2 wl2Var2 = new wl2(1.0f, true);
            int i6 = ((i3 & 14) == 4 ? (char) 1 : (char) 0) | ((i3 & 112) == 32 ? (char) 1 : (char) 0) | ((i3 & 896) == 256 ? 1 : 0) | ((i4 & 112) == 32 ? 1 : 0) | ((i3 & 7168) == 2048 ? 1 : 0) | ((57344 & i3) == 16384 ? 1 : 0) | ((29360128 & i3) == 8388608 ? 1 : 0) | ((234881024 & i3) == 67108864 ? 1 : 0) | ((3670016 & i3) == 1048576 ? (byte) 1 : (byte) 0);
            Object P3 = ih1Var.P();
            if (i6 != 0 || P3 == g70Var) {
                yt1Var = yt1Var2;
                npVar = npVar3;
                npVar2 = npVar4;
                wl2Var = wl2Var2;
                bg1 bg1Var3 = new bg1() { // from class: ik3
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        gm2 gm2Var = (gm2) obj;
                        gm2Var.getClass();
                        nk3 nk3Var = new nk3((byte) 0);
                        s52 s52Var2 = s52.this;
                        gm2Var.d0(s52Var2.size(), new na(nk3Var, s52Var2, (byte) 9), new jj(s52Var2, (byte) 7), new ab0(-1942245546, true, new uk3(s52Var2, s52Var2, i, cu1Var, r40Var, si1Var, s32Var, pg1Var, bg1Var2, bg1Var, w83Var)));
                        return t45.a;
                    }
                };
                ih1Var.m0(bg1Var3);
                P3 = bg1Var3;
            } else {
                yt1Var = yt1Var2;
                npVar = npVar3;
                npVar2 = npVar4;
                wl2Var = wl2Var2;
            }
            ih1Var2 = ih1Var;
            h27.a(yt1Var, wl2Var, null, null, npVar2, npVar, null, false, null, (bg1) P3, ih1Var2, 1769472, 924);
            ih1Var2.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new km0(s52Var, i, cu1Var, si1Var, s32Var, zf1Var, bg1Var, pg1Var, bg1Var2, zf1Var2, g53Var2, r40Var, i2);
        }
    }

    public static final void e(final long j, final float f, final ab0 ab0Var, ih1 ih1Var, final int i) {
        int i2;
        ih1Var.e0(-781201460);
        if ((i & 6) == 0) {
            i2 = (ih1Var.e(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.c(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new lf0(j, f);
                ih1Var.m0(P);
            }
            g53 z2 = u42.z(d53.a, (qg1) P);
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, z2);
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
            ab0Var.f(ih1Var, Integer.valueOf((i2 >> 6) & 14));
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: mk3
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    j46.e(j, f, ab0Var, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public int hashCode() {
        switch (this.a) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        switch (this.a) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                String c = fz3.a(getClass()).c();
                c.getClass();
                return c;
            default:
                return super.toString();
        }
    }
}
