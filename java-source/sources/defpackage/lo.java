package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lo implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ lo(vp2 vp2Var, qc1 qc1Var, boolean z, tu4 tu4Var, kx3 kx3Var) {
        this.o = (byte) 8;
        this.q = vp2Var;
        this.r = qc1Var;
        this.p = z;
        this.s = tu4Var;
        this.t = kx3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        float f;
        float h;
        byte b = this.o;
        boolean z = true;
        t45 t45Var = t45.a;
        Object obj2 = this.t;
        Object obj3 = this.s;
        boolean z2 = this.p;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                vy3 vy3Var = (vy3) obj5;
                re reVar = (re) obj3;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                vy3 b2 = po.b(reVar, (re) obj2, (vy3) obj4, vy3Var, z2);
                t24Var.F(ok4.a(0.0f, 0.0f));
                float f2 = b2.a;
                t24Var.I(f2);
                float f3 = b2.b;
                t24Var.K(f3);
                float f4 = b2.c - f2;
                float f5 = vy3Var.c - vy3Var.a;
                if (f5 < 1.0f) {
                    f5 = 1.0f;
                }
                t24Var.p(f4 / f5);
                float f6 = b2.d - f3;
                float f7 = vy3Var.d - vy3Var.b;
                if (f7 < 1.0f) {
                    f7 = 1.0f;
                }
                t24Var.q(f6 / f7);
                t24Var.c(b33.x(1.0f - (((Number) reVar.d()).floatValue() / 0.33f), 0.0f, 1.0f));
                break;
            case 1:
                ar3 ar3Var = (ar3) obj5;
                int i = ((kx3) obj4).b;
                hn4 hn4Var = (hn4) obj3;
                hn4 hn4Var2 = (hn4) obj2;
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                if (!z2) {
                    int W = b33.W((r13.c - ((zq3Var.b() * dq1.d(hn4Var)) - i)) - ((zq3Var.b() * dq1.c(hn4Var2)) / 2.0f));
                    int l0 = ar3Var.l0(l4.a);
                    Integer valueOf = l0 != Integer.MIN_VALUE ? Integer.valueOf(l0) : null;
                    zq3.i(zq3Var, ar3Var, W - (ar3Var.o / 2), (-zq3Var.d0(10.3f)) - (valueOf != null ? valueOf.intValue() : ar3Var.p));
                    break;
                } else {
                    zq3.i(zq3Var, ar3Var, (-zq3Var.d0(16.4f)) - ar3Var.o, b33.W(((zq3Var.b() * dq1.c(hn4Var2)) / 2.0f) + ((zq3Var.b() * dq1.d(hn4Var)) - i)) - (ar3Var.p / 2));
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                eg0 eg0Var = (eg0) obj4;
                o01 o01Var = (o01) obj3;
                hn4 hn4Var3 = (hn4) obj2;
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                float floatValue = ((Number) ((zf1) obj5).a()).floatValue();
                lm4 lm4Var = wz1.a;
                if (Build.VERSION.SDK_INT >= 31) {
                    h = 1.0f;
                    f = 1.0f;
                } else {
                    f = 1.0f;
                    h = 1.0f - eg0Var.a.h();
                }
                t24Var2.c(b33.x(floatValue, 0.0f, f) * (f - o01Var.a.h()) * ((Number) hn4Var3.getValue()).floatValue() * h);
                float b3 = z2 ? f : x47.b(1.22f, f, floatValue);
                t24Var2.p(b3);
                t24Var2.q(b3);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.d(hb4Var, (String) obj5);
                eb4.j(hb4Var, 3);
                eb4.k(hb4Var, z2);
                eb4.c(hb4Var, null, new c(obj4, obj3, obj2, (byte) 26));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.d(hb4Var2, (String) obj5);
                eb4.j(hb4Var2, 3);
                eb4.k(hb4Var2, z2);
                eb4.c(hb4Var2, null, new c(obj4, obj3, obj2, (byte) 25));
                break;
            case 5:
                ct3 ct3Var = (ct3) obj5;
                bz3 bz3Var = (bz3) obj4;
                ym4 ym4Var = (ym4) obj3;
                bz3 bz3Var2 = (bz3) obj2;
                qc3 qc3Var = (qc3) obj;
                if (!z2 ? Float.intBitsToFloat((int) (qc3Var.a >> 32)) <= ((int) (((xq4) ct3Var).M >> 32)) / 2.0f : Float.intBitsToFloat((int) (qc3Var.a >> 32)) >= ((int) (((xq4) ct3Var).M >> 32)) / 2.0f) {
                    z = false;
                }
                bz3Var.o = ((Number) ym4Var.i.e.getValue()).floatValue() >= 0.5f ? 1.0f : z ? 0.0f : -1.0f;
                bz3Var2.o = 0.0f;
                break;
            case 6:
                re reVar2 = (re) obj3;
                jd1 jd1Var = (jd1) obj4;
                long j = jd1Var.b;
                vy3 vy3Var2 = (vy3) obj5;
                w83 w83Var = (w83) obj2;
                t24 t24Var3 = (t24) obj;
                t24Var3.getClass();
                if (!z2) {
                    float floatValue2 = ((Number) reVar2.d()).floatValue();
                    float b4 = x47.b(jd1Var.c, 1.0f, floatValue2);
                    long c = a43.c(jd1Var.a, qc3.f(vy3Var2.f(), j), floatValue2);
                    t24Var3.F(ok4.a(0.0f, 0.0f));
                    t24Var3.p(b4);
                    t24Var3.q(b4);
                    t24Var3.I((Float.intBitsToFloat((int) (c >> 32)) - vy3Var2.a) - (Float.intBitsToFloat((int) (j >> 32)) * b4));
                    t24Var3.K((Float.intBitsToFloat((int) (c & 4294967295L)) - vy3Var2.b) - (Float.intBitsToFloat((int) (j & 4294967295L)) * b4));
                }
                t24Var3.c((!((Boolean) w83Var.getValue()).booleanValue() || z2) ? b33.x((((Number) reVar2.d()).floatValue() - 0.35f) / 0.65f, 0.0f, 1.0f) : 1.0f);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                vy3 vy3Var3 = (vy3) obj5;
                vy3 vy3Var4 = (vy3) obj4;
                zf1 zf1Var = (zf1) obj3;
                ar3 ar3Var2 = (ar3) obj2;
                zq3 zq3Var2 = (zq3) obj;
                zq3Var2.getClass();
                ok2 c2 = zq3Var2.c();
                qc3 qc3Var2 = c2 != null ? new qc3(c2.j(0L)) : null;
                if (z2 && qc3Var2 != null) {
                    vy3Var4 = xf6.p(vy3Var3.k(qc3Var2.a ^ (-9223372034707292160L)), vy3Var4, ((Number) zf1Var.a()).floatValue());
                }
                zq3.i(zq3Var2, ar3Var2, b33.W(vy3Var4.a), b33.W(vy3Var4.b));
                break;
            default:
                vp2 vp2Var = (vp2) obj5;
                qc1 qc1Var = (qc1) obj4;
                tu4 tu4Var = (tu4) obj3;
                kx3 kx3Var = (kx3) obj2;
                qc3 qc3Var3 = (qc3) obj;
                if (vp2Var.b()) {
                    yj4 yj4Var = vp2Var.c;
                    if (yj4Var != null) {
                        ((qr0) yj4Var).b();
                    }
                } else {
                    qc1.b(qc1Var);
                }
                if (vp2Var.b() && z2) {
                    if (vp2Var.a() == nu1.p) {
                        tu4Var.d(qc3Var3);
                        break;
                    } else {
                        rv4 d = vp2Var.d();
                        if (d != null) {
                            long j2 = qc3Var3.a;
                            q72 q72Var = vp2Var.d;
                            yg0 yg0Var = vp2Var.v;
                            int b5 = d.b(true, j2);
                            kx3Var.b(b5);
                            yg0Var.k(bv4.a((bv4) q72Var.p, null, im4.a(b5, b5), 5));
                            if (vp2Var.a.a.p.length() > 0) {
                                vp2Var.k.setValue(nu1.q);
                                break;
                            }
                        }
                    }
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ lo(re reVar, re reVar2, vy3 vy3Var, vy3 vy3Var2, boolean z) {
        this.o = (byte) 0;
        this.q = vy3Var;
        this.s = reVar;
        this.p = z;
        this.r = vy3Var2;
        this.t = reVar2;
    }

    public /* synthetic */ lo(zf1 zf1Var, eg0 eg0Var, o01 o01Var, boolean z, hn4 hn4Var) {
        this.o = (byte) 2;
        this.q = zf1Var;
        this.r = eg0Var;
        this.s = o01Var;
        this.p = z;
        this.t = hn4Var;
    }

    public /* synthetic */ lo(byte b, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.o = b;
        this.p = z;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
        this.t = obj4;
    }

    public /* synthetic */ lo(String str, boolean z, bg1 bg1Var, cz2 cz2Var, Enum r5, byte b) {
        this.o = b;
        this.q = str;
        this.p = z;
        this.r = bg1Var;
        this.s = cz2Var;
        this.t = r5;
    }

    public /* synthetic */ lo(boolean z, re reVar, jd1 jd1Var, vy3 vy3Var, w83 w83Var) {
        this.o = (byte) 6;
        this.p = z;
        this.s = reVar;
        this.r = jd1Var;
        this.q = vy3Var;
        this.t = w83Var;
    }
}
