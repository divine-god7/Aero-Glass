package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class fm1 {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final lm4 j;
    public static final lm4 k;
    public static final float l;

    static {
        float f2 = ip1.a;
        a = 250.0f;
        b = 8.0f;
        c = 10.0f;
        d = 28.0f;
        e = 24.0f;
        f = 28.0f;
        g = 64.0f;
        h = 9.0f;
        i = 50.0f;
        j = or4.c0(0.72f, 520.0f, null, 4);
        k = or4.c0(1.0f, 700.0f, null, 4);
        l = 8.0f;
    }

    public static final void a(float f2, float[] fArr, si1 si1Var, g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i2) {
        ab0 ab0Var2;
        Object zl1Var;
        eb0 eb0Var;
        eb0 eb0Var2;
        g53 g53Var2;
        final float f3;
        final float f4 = f2;
        final float[] fArr2 = fArr;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-231349864);
        int i3 = i2 | (ih1Var2.c(f4) ? 4 : 2) | (ih1Var2.h(fArr2) ? 32 : 16) | (ih1Var2.f(si1Var) ? 256 : 128) | (ih1Var2.f(g53Var) ? 2048 : 1024);
        if (ih1Var2.U(i3 & 1, (i3 & 9363) != 9362)) {
            tu0 tu0Var = (tu0) ih1Var2.j(qc0.h);
            float D = tu0Var.D(i);
            float f5 = ip1.a;
            final float D2 = tu0Var.D(34.0f);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new pm3(D2);
                ih1Var2.m0(P);
            }
            pm3 pm3Var = (pm3) P;
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object P2 = ih1Var2.P();
            if (z || P2 == g70Var) {
                P2 = new gl(f4, (byte) 5);
                ih1Var2.m0(P2);
            }
            g53 C = n63.C(g53Var, (bg1) P2);
            hy hyVar = g70.p;
            i33 c2 = wz.c(hyVar, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, C);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var3 = c53.t;
            lo4.d(eb0Var3, ih1Var2, c2);
            eb0 eb0Var4 = c53.s;
            lo4.d(eb0Var4, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var5 = c53.u;
            lo4.d(eb0Var5, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var6 = c53.r;
            lo4.d(eb0Var6, ih1Var2, U);
            b00 b00Var = b00.a;
            d53 d53Var = d53.a;
            g53 b2 = b00Var.b(d53Var);
            boolean h2 = ih1Var2.h(fArr2) | ih1Var2.c(D) | (i4 == 4) | ih1Var2.c(D2);
            Object P3 = ih1Var2.P();
            if (h2 || P3 == g70Var) {
                eb0Var = eb0Var3;
                eb0Var2 = eb0Var4;
                g53Var2 = b2;
                zl1Var = new zl1(fArr, D, f2, D2, pm3Var);
                fArr2 = fArr;
                f4 = f2;
                f3 = D;
                ih1Var2.m0(zl1Var);
            } else {
                eb0Var2 = eb0Var4;
                g53Var2 = b2;
                f3 = D;
                zl1Var = P3;
                eb0Var = eb0Var3;
                f4 = f2;
            }
            eb0 eb0Var7 = eb0Var2;
            eb0 eb0Var8 = eb0Var;
            d7.b(si1Var, u42.z(g53Var2, (qg1) zl1Var), new vn1(tu0Var.O0(pm3Var.h()), b33.x(f4 * f4, 0.0f, 1.0f) * 0.6f), b33.Z(ih1Var), null, null, b33.d0(ih1Var), null, tx5.a, ih1Var, ((i3 >> 6) & 14) | 100663296, 176);
            ih1Var2 = ih1Var;
            boolean h3 = ih1Var2.h(fArr2) | ih1Var2.c(f3) | (i4 == 4) | ih1Var2.c(D2);
            Object P4 = ih1Var2.P();
            if (h3 || P4 == g70Var) {
                P4 = new bg1() { // from class: am1
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        t24 t24Var = (t24) obj;
                        t24Var.getClass();
                        float intBitsToFloat = Float.intBitsToFloat((int) (t24Var.F >> 32));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (t24Var.F & 4294967295L));
                        float[] fArr3 = fArr2;
                        float f6 = f3;
                        float f7 = f4;
                        dm3 b3 = fm1.b(fArr3, f6, f7, D2, intBitsToFloat, intBitsToFloat2);
                        vy3 vy3Var = (vy3) b3.o;
                        float floatValue = ((Number) b3.p).floatValue();
                        t24Var.h(true);
                        t24Var.t(new o11(vy3Var, floatValue));
                        t24Var.c(b33.x((f7 - 0.15f) / 0.49999997f, 0.0f, 1.0f));
                        float b4 = t24Var.H.b() * fm1.l * b33.x(1.0f - f7, 0.0f, 1.0f);
                        t24Var.j(b4 > 0.5f ? new qy(b4, b4, 3) : null);
                        return t45.a;
                    }
                };
                ih1Var2.m0(P4);
            }
            g53 C2 = n63.C(d53Var, (bg1) P4);
            i33 c3 = wz.c(hyVar, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var8, ih1Var2, c3);
            lo4.d(eb0Var7, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var5, ih1Var2);
            lo4.d(eb0Var6, ih1Var2, U2);
            ab0Var2 = ab0Var;
            b33.a(vd0.a.a(new b80(b33.d0(ih1Var2) == ri1.q ? yi1.a : yi1.b)), d7.I(703985868, new be4(ab0Var2, (byte) 6), ih1Var2), ih1Var2, 56);
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ab0Var2 = ab0Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new lk(f4, fArr2, si1Var, g53Var, ab0Var2, i2);
        }
    }

    public static final dm3 b(float[] fArr, float f2, float f3, float f4, float f5, float f6) {
        float f7 = fArr[0] * f5;
        float f8 = fArr[1] * f6;
        float f9 = f2 / 2.0f;
        vy3 vy3Var = new vy3(x47.b(f7 - f9, 0.0f, f3), x47.b(f8 - f9, 0.0f, f3), x47.b(f7 + f9, f5, f3), x47.b(f8 + f9, f6, f3));
        float d2 = vy3Var.d() / 2.0f;
        float b2 = x47.b(d2, f4, b33.x(f3 * f3, 0.0f, 1.0f));
        if (b2 <= d2) {
            d2 = b2;
        }
        return new dm3(vy3Var, Float.valueOf(d2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0525 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05b4  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x047b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x050d  */
    /* JADX WARN: Type inference failed for: r11v53 */
    /* JADX WARN: Type inference failed for: r11v54, types: [y15] */
    /* JADX WARN: Type inference failed for: r11v56 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12, types: [bg1] */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r36v0, types: [ih1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25, types: [int] */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final defpackage.vy3 r26, final defpackage.s52 r27, final defpackage.si1 r28, final defpackage.zf1 r29, defpackage.g53 r30, defpackage.g53 r31, float r32, final defpackage.yf r33, boolean r34, boolean r35, defpackage.ih1 r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1478
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fm1.c(vy3, s52, si1, zf1, g53, g53, float, yf, boolean, boolean, ih1, int, int):void");
    }

    public static final void d(c43 c43Var, boolean z, ih1 ih1Var, int i2) {
        long j2;
        long j3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1401040065);
        int i3 = i2 | (ih1Var2.f(c43Var) ? 4 : 2) | (ih1Var2.g(z) ? 32 : 16);
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            if (c43Var.d) {
                ih1Var2.d0(-2074735158);
                j2 = ml1.a(ih1Var2).f;
            } else {
                ih1Var2.d0(-2074734042);
                j2 = ((b80) ih1Var2.j(vd0.a)).a;
            }
            ih1Var2.q(false);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var2.m0(P);
            }
            w83 w83Var = (w83) P;
            d53 d53Var = d53.a;
            g53 d2 = th4.d(d53Var, 1.0f);
            float f2 = ip1.a;
            g53 g2 = th4.g(d2, 42.0f, 0.0f, 2);
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = new uc(w83Var, (byte) 16);
                ih1Var2.m0(P2);
            }
            g53 F = d7.F(g2, (bg1) P2);
            t34 t34Var = new t34(0);
            zf1 zf1Var = c43Var.b;
            boolean z2 = (i3 & 14) == 4;
            Object P3 = ih1Var2.P();
            if (z2 || P3 == g70Var) {
                P3 = new ti1(c43Var, w83Var, (byte) 4);
                ih1Var2.m0(P3);
            }
            g53 s = e44.s(F, t34Var, zf1Var, (zf1) P3);
            i33 c2 = wz.c(g70.s, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, s);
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
            d52 d52Var = c43Var.c;
            if (d52Var == null) {
                ih1Var2.d0(2145092949);
                ih1Var2.q(false);
                j3 = j2;
            } else {
                ih1Var2.d0(2145092950);
                j3 = j2;
                r32.a(d52Var, null, th4.k(u42.G(d53Var, d, 0.0f, 0.0f, 0.0f, 14), e), j3, ih1Var2, 432, 0);
                ih1Var2.q(false);
            }
            String str = c43Var.a;
            iw4 iw4Var = uo.f;
            float f3 = f;
            float f4 = z ? g : f3;
            float f5 = h;
            nv4.b(str, u42.F(d53Var, f4, f5, f3, f5), j3, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 0, 0, 131064);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new rz4(c43Var, z, i2, (byte) 4);
        }
    }
}
