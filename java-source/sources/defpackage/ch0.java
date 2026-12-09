package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ch0 implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ch0(vp2 vp2Var, boolean z, be5 be5Var, tu4 tu4Var, bv4 bv4Var, kx3 kx3Var) {
        this.q = vp2Var;
        this.p = z;
        this.r = be5Var;
        this.s = tu4Var;
        this.t = bv4Var;
        this.u = kx3Var;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        jv4 jv4Var;
        ok2 ok2Var;
        ok2 ok2Var2;
        sk L;
        long t;
        h01 h01Var;
        h01 h01Var2;
        h01 h01Var3;
        h01 h01Var4;
        long j;
        byte b = this.o;
        byte b2 = 0;
        t45 t45Var = t45.a;
        Object obj2 = this.u;
        boolean z = this.p;
        Object obj3 = this.t;
        Object obj4 = this.s;
        Object obj5 = this.r;
        Object obj6 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                vp2 vp2Var = (vp2) obj6;
                tm3 tm3Var = vp2Var.o;
                be5 be5Var = (be5) obj5;
                tu4 tu4Var = (tu4) obj4;
                bv4 bv4Var = (bv4) obj3;
                kx3 kx3Var = (kx3) obj2;
                ok2 ok2Var3 = (ok2) obj;
                vp2Var.h = ok2Var3;
                rv4 d = vp2Var.d();
                if (d != null) {
                    d.b = ok2Var3;
                }
                if (z) {
                    if (vp2Var.a() == nu1.p) {
                        if (((Boolean) vp2Var.l.getValue()).booleanValue() && ((mp2) be5Var).b()) {
                            tu4Var.s();
                        } else {
                            tu4Var.m();
                        }
                        vp2Var.m.setValue(Boolean.valueOf(hi6.b(tu4Var, true)));
                        vp2Var.n.setValue(Boolean.valueOf(hi6.b(tu4Var, false)));
                        tm3Var.setValue(Boolean.valueOf(aw4.c(bv4Var.b)));
                    } else if (vp2Var.a() == nu1.q) {
                        tm3Var.setValue(Boolean.valueOf(hi6.b(tu4Var, true)));
                    }
                    vs6.f(vp2Var, bv4Var, kx3Var);
                    rv4 d2 = vp2Var.d();
                    if (d2 != null && (jv4Var = vp2Var.e) != null && vp2Var.b() && (ok2Var = d2.b) != null && ok2Var.e0() && (ok2Var2 = d2.c) != null) {
                        qv4 qv4Var = d2.a;
                        ya yaVar = new ya(ok2Var, (byte) 7);
                        vy3 g = o35.g(ok2Var.h(w70.p(ok2Var, true).f()), ok2Var.h((Float.floatToRawIntBits(r1.c) << 32) | (Float.floatToRawIntBits(r1.d) & 4294967295L)));
                        vy3 N = ok2Var.N(ok2Var2, false);
                        if (x92.j((jv4) jv4Var.a.b.get(), jv4Var)) {
                            jv4Var.b.a(bv4Var, kx3Var, qv4Var, yaVar, g, N);
                        }
                    }
                }
                return t45Var;
            case 1:
                xu1 xu1Var = (xu1) obj5;
                ha haVar = (ha) obj4;
                to4 to4Var = (to4) obj3;
                to4 to4Var2 = (to4) obj2;
                h01 h01Var5 = (h01) obj;
                float f = hm0.g0;
                h01Var5.getClass();
                float floatValue = ((Number) ((hn4) obj6).getValue()).floatValue();
                float f2 = hm0.i0;
                List list = hm0.E0;
                float f3 = hm0.h0;
                float f4 = hm0.f0;
                float f5 = 0.35f;
                if (h01Var5.getLayoutDirection() == pk2.p) {
                    long o0 = h01Var5.o0();
                    L = h01Var5.L();
                    t = L.t();
                    L.i().o();
                    try {
                        ((m04) L.o).q(-1.0f, 1.0f, o0);
                        float f6 = (floatValue + 0.25f) % 1.0f;
                        float D = h01Var5.D(f4);
                        long floatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() >> 32)) * 0.38f) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) / 2.0f) & 4294967295L);
                        int t2 = hm0.t(xu1Var);
                        int i = 0;
                        while (i < t2) {
                            float f7 = D;
                            float f8 = (f6 - 0.1f) - (i * 0.12f);
                            if (0.0f > f8 || f8 > 0.5f) {
                                h01Var4 = h01Var5;
                                j = floatToRawIntBits;
                            } else {
                                float f9 = f8 / 0.5f;
                                long j2 = floatToRawIntBits;
                                long b3 = b80.b((1.0f - f9) * 0.85f, b80.d);
                                float D2 = h01Var5.D(f3) * f9;
                                h01Var4 = h01Var5;
                                h01.a0(h01Var4, b3, D2 + (f7 / 2.0f), j2, 0.0f, to4Var2, 104);
                                j = j2;
                            }
                            i++;
                            floatToRawIntBits = j;
                            h01Var5 = h01Var4;
                            D = f7;
                        }
                        h01 h01Var6 = h01Var5;
                        float f10 = D;
                        long j3 = floatToRawIntBits;
                        float f11 = f6 < 0.1f ? 0.92f : 1.0f;
                        sk L2 = h01Var6.L();
                        long t3 = L2.t();
                        L2.i().o();
                        try {
                            ((m04) L2.o).q(f11, f11, j3);
                            long j4 = ((b80) list.get(1)).a;
                            float f12 = f10 / 2.0f;
                            hm0.k(f10, j4, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 & 4294967295L)) - f12) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j3 >> 32)) - f12) << 32), h01Var6);
                            h01 h01Var7 = h01Var6;
                            L2.i().l();
                            L2.D(t3);
                            float D3 = h01Var7.D(f2);
                            float f13 = D3 / 2.0f;
                            long floatToRawIntBits2 = (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var7.d() & 4294967295L)) / 2.0f) - f13) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var7.d() >> 32)) * 0.68f) << 32);
                            haVar.j();
                            float f14 = D3 * 0.32f;
                            haVar.h(0.0f, f14);
                            float f15 = D3 * 0.35f;
                            haVar.g(f15, f14);
                            float f16 = D3 * 0.7f;
                            haVar.g(f16, 0.0f);
                            haVar.g(f16, D3);
                            float f17 = D3 * 0.68f;
                            haVar.g(f15, f17);
                            haVar.g(0.0f, f17);
                            haVar.d();
                            float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits2 >> 32));
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (floatToRawIntBits2 & 4294967295L));
                            ((m04) h01Var7.L().o).s(intBitsToFloat, intBitsToFloat2);
                            try {
                                long j5 = b80.d;
                                h01 h01Var8 = h01Var7;
                                try {
                                    h01.E(h01Var8, haVar, b80.b(z ? 1.0f : 0.7f, j5), 0.0f, null, 60);
                                    if (z) {
                                        int i2 = 0;
                                        while (i2 < 2) {
                                            float f18 = i2;
                                            try {
                                                float sin = (((float) Math.sin(ru3.C(f18, 0.2f, f6 * 2.0f, 6.2831855f))) * 0.5f) + 0.5f;
                                                float z2 = ru3.z(f18, f5, 0.45f, D3);
                                                long floatToRawIntBits3 = (Float.floatToRawIntBits(f16 - z2) << 32) | (Float.floatToRawIntBits(f13 - z2) & 4294967295L);
                                                float f19 = z2 * 2.0f;
                                                h01.u(h01Var8, b80.b((sin * 0.7f) + 0.2f, b80.d), -40.0f, 80.0f, false, floatToRawIntBits3, (Float.floatToRawIntBits(f19) << 32) | (Float.floatToRawIntBits(f19) & 4294967295L), to4Var, 832);
                                                i2++;
                                                h01Var8 = h01Var8;
                                                f5 = 0.35f;
                                            } catch (Throwable th) {
                                                th = th;
                                                h01Var2 = h01Var8;
                                                h01Var7 = h01Var2;
                                                ((m04) h01Var7.L().o).s(-intBitsToFloat, -intBitsToFloat2);
                                                throw th;
                                            }
                                        }
                                        h01Var3 = h01Var8;
                                    } else {
                                        h01Var2 = h01Var8;
                                        float f20 = (-D3) * 0.2f;
                                        try {
                                            try {
                                                h01.H0(h01Var2, j5, (Float.floatToRawIntBits(f20) << 32) | (Float.floatToRawIntBits(1.2f * D3) & 4294967295L), (Float.floatToRawIntBits(D3 * 0.9f) << 32) | (Float.floatToRawIntBits(f20) & 4294967295L), h01Var2.D(f), 1, null, 480);
                                                h01Var3 = h01Var2;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                h01Var7 = h01Var2;
                                                ((m04) h01Var7.L().o).s(-intBitsToFloat, -intBitsToFloat2);
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            h01Var7 = h01Var2;
                                            ((m04) h01Var7.L().o).s(-intBitsToFloat, -intBitsToFloat2);
                                            throw th;
                                        }
                                    }
                                    ((m04) h01Var3.L().o).s(-intBitsToFloat, -intBitsToFloat2);
                                } catch (Throwable th4) {
                                    th = th4;
                                    h01Var7 = h01Var8;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } catch (Throwable th6) {
                            L2.i().l();
                            L2.D(t3);
                            throw th6;
                        }
                    } catch (Throwable th7) {
                        throw th7;
                    }
                } else {
                    float f21 = (floatValue + 0.25f) % 1.0f;
                    float D4 = h01Var5.D(f4);
                    long floatToRawIntBits4 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() & 4294967295L)) / 2.0f) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var5.d() >> 32)) * 0.38f) << 32);
                    int t4 = hm0.t(xu1Var);
                    int i3 = 0;
                    while (i3 < t4) {
                        float f22 = (f21 - 0.1f) - (i3 * 0.12f);
                        if (0.0f > f22 || f22 > 0.5f) {
                            h01Var = h01Var5;
                        } else {
                            float f23 = f22 / 0.5f;
                            long j6 = floatToRawIntBits4;
                            h01Var = h01Var5;
                            h01.a0(h01Var, b80.b((1.0f - f23) * 0.85f, b80.d), (h01Var5.D(f3) * f23) + (D4 / 2.0f), j6, 0.0f, to4Var2, 104);
                            floatToRawIntBits4 = j6;
                        }
                        i3++;
                        h01Var5 = h01Var;
                    }
                    h01 h01Var9 = h01Var5;
                    float f24 = f21 < 0.1f ? 0.92f : 1.0f;
                    L = h01Var9.L();
                    t = L.t();
                    L.i().o();
                    try {
                        ((m04) L.o).q(f24, f24, floatToRawIntBits4);
                        float f25 = D4 / 2.0f;
                        hm0.k(D4, ((b80) list.get(1)).a, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits4 >> 32)) - f25) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (floatToRawIntBits4 & 4294967295L)) - f25) & 4294967295L), h01Var9);
                        h01 h01Var10 = h01Var9;
                        L.i().l();
                        L.D(t);
                        float D5 = h01Var10.D(f2);
                        float f26 = D5 / 2.0f;
                        long floatToRawIntBits5 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var10.d() >> 32)) * 0.68f) << 32) | (Float.floatToRawIntBits((Float.intBitsToFloat((int) (h01Var10.d() & 4294967295L)) / 2.0f) - f26) & 4294967295L);
                        haVar.j();
                        float f27 = D5 * 0.32f;
                        haVar.h(0.0f, f27);
                        float f28 = D5 * 0.35f;
                        haVar.g(f28, f27);
                        float f29 = D5 * 0.7f;
                        haVar.g(f29, 0.0f);
                        haVar.g(f29, D5);
                        float f30 = D5 * 0.68f;
                        haVar.g(f28, f30);
                        haVar.g(0.0f, f30);
                        haVar.d();
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (floatToRawIntBits5 >> 32));
                        float intBitsToFloat4 = Float.intBitsToFloat((int) (floatToRawIntBits5 & 4294967295L));
                        ((m04) h01Var10.L().o).s(intBitsToFloat3, intBitsToFloat4);
                        try {
                            long j7 = b80.d;
                            h01 h01Var11 = h01Var10;
                            try {
                                h01.E(h01Var11, haVar, b80.b(z ? 1.0f : 0.7f, j7), 0.0f, null, 60);
                                if (z) {
                                    int i4 = 0;
                                    while (i4 < 2) {
                                        float f31 = i4;
                                        try {
                                            float sin2 = (((float) Math.sin(ru3.C(f31, 0.2f, f21 * 2.0f, 6.2831855f))) * 0.5f) + 0.5f;
                                            float z3 = ru3.z(f31, 0.35f, 0.45f, D5);
                                            try {
                                                float f32 = f29;
                                                long floatToRawIntBits6 = (Float.floatToRawIntBits(f29 - z3) << 32) | (Float.floatToRawIntBits(f26 - z3) & 4294967295L);
                                                float f33 = z3 * 2.0f;
                                                h01.u(h01Var11, b80.b((sin2 * 0.7f) + 0.2f, b80.d), -40.0f, 80.0f, false, floatToRawIntBits6, (Float.floatToRawIntBits(f33) << 32) | (Float.floatToRawIntBits(f33) & 4294967295L), to4Var, 832);
                                                i4++;
                                                f29 = f32;
                                                h01Var11 = h01Var11;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                ((m04) h01Var11.L().o).s(-intBitsToFloat3, -intBitsToFloat4);
                                                throw th;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            h01Var10 = h01Var11;
                                            h01Var11 = h01Var10;
                                            ((m04) h01Var11.L().o).s(-intBitsToFloat3, -intBitsToFloat4);
                                            throw th;
                                        }
                                    }
                                } else {
                                    h01Var10 = h01Var11;
                                    float f34 = (-D5) * 0.2f;
                                    try {
                                        h01.H0(h01Var10, j7, (Float.floatToRawIntBits(f34) << 32) | (Float.floatToRawIntBits(1.2f * D5) & 4294967295L), (Float.floatToRawIntBits(D5 * 0.9f) << 32) | (Float.floatToRawIntBits(f34) & 4294967295L), h01Var10.D(f), 1, null, 480);
                                        h01Var11 = h01Var10;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        h01Var11 = h01Var10;
                                        ((m04) h01Var11.L().o).s(-intBitsToFloat3, -intBitsToFloat4);
                                        throw th;
                                    }
                                }
                                ((m04) h01Var11.L().o).s(-intBitsToFloat3, -intBitsToFloat4);
                            } catch (Throwable th11) {
                                th = th11;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                        }
                    } finally {
                        ru3.w(L, t);
                    }
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hn4 hn4Var = (hn4) obj5;
                hn4 hn4Var2 = (hn4) obj4;
                hn4 hn4Var3 = (hn4) obj2;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                float b4 = t24Var.H.b() * dq1.c((hn4) obj6);
                kx3 j8 = dq1.j(t24Var, b4, t24Var.H.b() * dq1.d(hn4Var));
                float b5 = ((b4 / 2.0f) + (t24Var.H.b() * ((ey0) hn4Var.getValue()).o)) - j8.b;
                t24Var.p(((Number) hn4Var2.getValue()).floatValue());
                t24Var.q(((Number) hn4Var2.getValue()).floatValue());
                float b6 = t24Var.H.b() * ((Number) ((hn4) obj3).getValue()).floatValue();
                int i5 = j8.c;
                if (z) {
                    t24Var.F(ok4.a(0.5f, b5 / i5));
                    t24Var.K(-b6);
                } else {
                    t24Var.F(ok4.a(1.0f - (b5 / i5), 0.5f));
                    t24Var.I(b6);
                }
                t24Var.c(((Number) hn4Var3.getValue()).floatValue());
                t24Var.i(2);
                return t45Var;
            default:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.d(hb4Var, ((String) obj6) + ". " + ((String) obj5));
                eb4.b(hb4Var);
                eb4.c(hb4Var, (String) obj4, new re3((ym4) obj3, z, (zf1) obj2, b2));
                return t45Var;
        }
    }

    public /* synthetic */ ch0(hn4 hn4Var, xu1 xu1Var, boolean z, ha haVar, to4 to4Var, to4 to4Var2) {
        this.q = hn4Var;
        this.r = xu1Var;
        this.p = z;
        this.s = haVar;
        this.t = to4Var;
        this.u = to4Var2;
    }

    public /* synthetic */ ch0(String str, String str2, String str3, ym4 ym4Var, boolean z, zf1 zf1Var) {
        this.q = str;
        this.r = str2;
        this.s = str3;
        this.t = ym4Var;
        this.p = z;
        this.u = zf1Var;
    }

    public /* synthetic */ ch0(boolean z, hn4 hn4Var, hn4 hn4Var2, y15 y15Var, y15 y15Var2, y15 y15Var3) {
        this.p = z;
        this.q = hn4Var;
        this.r = hn4Var2;
        this.s = y15Var;
        this.t = y15Var2;
        this.u = y15Var3;
    }
}
