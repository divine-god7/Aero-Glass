package defpackage;

import android.graphics.ColorMatrixColorFilter;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class rk {
    public static final n80 a;
    public static final float b;

    static {
        float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        fArr[4] = 0.0f;
        fArr[5] = 0.0f;
        fArr[6] = 1.0f;
        fArr[7] = 0.0f;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 0.0f;
        fArr[11] = 0.0f;
        fArr[12] = 1.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 0.0f;
        fArr[16] = 0.0f;
        fArr[17] = 0.0f;
        fArr[18] = 1.0f;
        fArr[19] = 0.0f;
        fArr[0] = 0.213f;
        fArr[1] = 0.715f;
        fArr[2] = 0.072f;
        fArr[5] = 0.213f;
        fArr[6] = 0.715f;
        fArr[7] = 0.072f;
        fArr[10] = 0.213f;
        fArr[11] = 0.715f;
        fArr[12] = 0.072f;
        n80 n80Var = new n80(new ColorMatrixColorFilter(fArr));
        n80Var.b = fArr;
        a = n80Var;
        b = 1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final defpackage.bk r17, final defpackage.s32 r18, defpackage.g53 r19, float r20, boolean r21, defpackage.ih1 r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk.a(bk, s32, g53, float, boolean, ih1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(defpackage.kf2 r11, defpackage.s32 r12, float r13, defpackage.g53 r14, defpackage.ih1 r15, int r16, int r17) {
        /*
            r6 = r15
            r9 = r16
            r11.getClass()
            r12.getClass()
            r0 = 1340472576(0x4fe5fd00, float:7.7171261E9)
            r15.e0(r0)
            r0 = r9 & 6
            if (r0 != 0) goto L22
            int r0 = r11.ordinal()
            boolean r0 = r15.d(r0)
            if (r0 == 0) goto L1f
            r0 = 4
            goto L20
        L1f:
            r0 = 2
        L20:
            r0 = r0 | r9
            goto L23
        L22:
            r0 = r9
        L23:
            r1 = r9 & 48
            if (r1 != 0) goto L33
            boolean r1 = r15.f(r12)
            if (r1 == 0) goto L30
            r1 = 32
            goto L32
        L30:
            r1 = 16
        L32:
            r0 = r0 | r1
        L33:
            r1 = r9 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L43
            boolean r1 = r15.c(r13)
            if (r1 == 0) goto L40
            r1 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r1 = 128(0x80, float:1.794E-43)
        L42:
            r0 = r0 | r1
        L43:
            r1 = r17 & 8
            if (r1 == 0) goto L4b
            r0 = r0 | 3072(0xc00, float:4.305E-42)
        L49:
            r2 = r14
            goto L5c
        L4b:
            r2 = r9 & 3072(0xc00, float:4.305E-42)
            if (r2 != 0) goto L49
            r2 = r14
            boolean r3 = r15.f(r14)
            if (r3 == 0) goto L59
            r3 = 2048(0x800, float:2.87E-42)
            goto L5b
        L59:
            r3 = 1024(0x400, float:1.435E-42)
        L5b:
            r0 = r0 | r3
        L5c:
            r3 = r0 & 1171(0x493, float:1.641E-42)
            r4 = 1170(0x492, float:1.64E-42)
            r5 = 0
            r7 = 1
            if (r3 == r4) goto L66
            r3 = r7
            goto L67
        L66:
            r3 = r5
        L67:
            r0 = r0 & r7
            boolean r0 = r15.U(r0, r3)
            if (r0 == 0) goto Laa
            if (r1 == 0) goto L74
            d53 r0 = defpackage.d53.a
            r10 = r0
            goto L75
        L74:
            r10 = r2
        L75:
            int r0 = f(r11)
            float r1 = g(r13)
            n42 r2 = r12.h()
            m42 r2 = r2.d
            am3 r0 = defpackage.bx5.a(r0, r5, r15)
            g53 r3 = defpackage.th4.k(r10, r1)
            pf4 r4 = r2.a(r1)
            g53 r3 = defpackage.d7.g(r3, r4)
            jk r4 = new jk
            r4.<init>(r2, r1)
            g53 r1 = defpackage.d7.q(r3, r4)
            r7 = 24632(0x6038, float:3.4517E-41)
            r8 = 104(0x68, float:1.46E-43)
            r2 = 0
            o63 r3 = defpackage.ae0.a
            r4 = 0
            r5 = 0
            defpackage.o35.d(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r4 = r10
            goto Lae
        Laa:
            r15.X()
            r4 = r2
        Lae:
            ey3 r8 = r15.u()
            if (r8 == 0) goto Lc2
            nk r0 = new nk
            r7 = 0
            r1 = r11
            r2 = r12
            r3 = r13
            r6 = r17
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.d = r0
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rk.b(kf2, s32, float, g53, ih1, int, int):void");
    }

    public static final void c(String str, String str2, s32 s32Var, g53 g53Var, float f, ih1 ih1Var, int i) {
        float f2;
        boolean z;
        s32Var.getClass();
        ih1Var.e0(312287093);
        int i2 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.f(str2) ? 32 : 16) | (ih1Var.f(s32Var) ? 256 : 128) | (ih1Var.f(g53Var) ? 2048 : 1024) | 24576;
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            float g = g(56.0f);
            int d0 = ((tu0) ih1Var.j(qc0.h)).d0(g);
            n42 h = s32Var.h();
            Object[] objArr = {str, str2, Integer.valueOf(d0), s32Var, h};
            boolean d = ((i2 & 112) == 32) | ((i2 & 14) == 4) | ((i2 & 896) == 256) | ih1Var.d(d0);
            Object P = ih1Var.P();
            if (d || P == yb0.a) {
                pk pkVar = new pk(d0, s32Var, str, str2, null, (byte) 0);
                ih1Var.m0(pkVar);
                P = pkVar;
            }
            w83 S = or4.S(null, objArr, (pg1) P, ih1Var);
            g53 k = th4.k(g53Var, g);
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, k);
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
            z8 z8Var = (z8) S.getValue();
            if (z8Var == null) {
                ih1Var.d0(854199596);
                wz.a(b33.p(th4.c, b80.b(0.14f, ((b80) ih1Var.j(vd0.a)).a), h.d.a(g)), ih1Var, 0);
                ih1Var.q(false);
                z = true;
            } else {
                ih1Var.d0(854422455);
                g53 g53Var2 = th4.c;
                m42 m42Var = h.d;
                if (h.i) {
                    g53Var2 = d7.q(g53Var2, new jk(m42Var, g));
                }
                z = true;
                o35.e(z8Var, g53Var2, null, 0.0f, null, ih1Var, 48, 248);
                ih1Var.q(false);
            }
            ih1Var.q(z);
            f2 = 56.0f;
        } else {
            ih1Var.X();
            f2 = f;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new lk(str, str2, s32Var, g53Var, f2, i);
        }
    }

    public static final void d(String str, bk bkVar, s32 s32Var, g53 g53Var, float f, ih1 ih1Var, int i) {
        int i2;
        ih1 ih1Var2;
        g53 g53Var2;
        Object[] objArr;
        s32Var.getClass();
        ih1Var.e0(-835309317);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(bkVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(s32Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= ih1Var.c(f) ? 16384 : 8192;
        }
        int i4 = i3;
        if (ih1Var.U(i4 & 1, (i4 & 9363) != 9362)) {
            float g = g(f);
            int d0 = ((tu0) ih1Var.j(qc0.h)).d0(g);
            n42 h = s32Var.h();
            Object[] objArr2 = {str, bkVar, Integer.valueOf(d0), s32Var, h};
            boolean d = ((i4 & 14) == 4) | ih1Var.d(d0) | ((i4 & 896) == 256) | ((i4 & 112) == 32);
            Object P = ih1Var.P();
            if (d || P == yb0.a) {
                objArr = objArr2;
                pk pkVar = new pk(d0, s32Var, str, bkVar, null, (byte) 1);
                ih1Var.m0(pkVar);
                P = pkVar;
            } else {
                objArr = objArr2;
            }
            w83 S = or4.S(null, objArr, (pg1) P, ih1Var);
            d53 d53Var = d53.a;
            g53 k = th4.k(d53Var, g);
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, k);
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
            z8 z8Var = (z8) S.getValue();
            if (z8Var == null) {
                ih1Var.d0(-937483547);
                int i5 = i4 >> 3;
                ih1Var2 = ih1Var;
                a(bkVar, s32Var, null, g, true, ih1Var2, (i5 & 14) | 24576 | (i5 & 112), 4);
                ih1Var2.q(false);
            } else {
                ih1Var2 = ih1Var;
                ih1Var2.d0(-937401955);
                g53 g53Var3 = th4.c;
                m42 m42Var = h.d;
                if (h.i) {
                    g53Var3 = d7.q(g53Var3, new jk(m42Var, g));
                }
                o35.e(z8Var, g53Var3, null, 0.0f, null, ih1Var2, 48, 248);
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new mk(str, bkVar, s32Var, g53Var2, f, i, (byte) 1);
        }
    }

    public static final void e(xg4 xg4Var, bk bkVar, s32 s32Var, g53 g53Var, float f, ih1 ih1Var, int i) {
        int i2;
        g53 g53Var2;
        d53 d53Var;
        s32Var.getClass();
        ih1Var.e0(-533852678);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(xg4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(bkVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(s32Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= ih1Var.c(f) ? 16384 : 8192;
        }
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            float g = g(f);
            int d0 = ((tu0) ih1Var.j(qc0.h)).d0(g);
            n42 h = s32Var.h();
            Object[] objArr = {xg4Var, Integer.valueOf(d0), s32Var, h};
            boolean d = ((i3 & 896) == 256) | ih1Var.d(d0) | ((i3 & 14) == 4);
            Object P = ih1Var.P();
            if (d || P == yb0.a) {
                P = new qk(d0, s32Var, xg4Var, null);
                ih1Var.m0(P);
            }
            z8 z8Var = (z8) or4.S(null, objArr, (pg1) P, ih1Var).getValue();
            int i4 = i3;
            d53 d53Var2 = d53.a;
            if (z8Var == null) {
                ih1Var.d0(259232660);
                a(bkVar, s32Var, d53Var2, g, false, ih1Var, (i4 >> 3) & 1022, 16);
                d53Var = d53Var2;
                ih1Var.q(false);
            } else {
                d53Var = d53Var2;
                ih1Var.d0(259294412);
                g53 k = th4.k(d53Var, g);
                m42 m42Var = h.d;
                if (h.i) {
                    k = d7.q(k, new jk(m42Var, g));
                }
                o35.e(z8Var, k, null, 0.0f, null, ih1Var, 48, 248);
                ih1Var.q(false);
            }
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new mk(xg4Var, bkVar, s32Var, g53Var2, f, i, (byte) 0);
        }
    }

    public static final int f(kf2 kf2Var) {
        kf2Var.getClass();
        int ordinal = kf2Var.ordinal();
        if (ordinal == 0) {
            return 2131165292;
        }
        if (ordinal == 1) {
            return 2131165293;
        }
        if (ordinal == 2) {
            return 2131165291;
        }
        if (ordinal == 3) {
            return 2131165294;
        }
        kp.r();
        return 0;
    }

    public static final float g(float f) {
        return ((ey0) b33.v(new ey0(f), new ey0(0.0f))).o;
    }
}
