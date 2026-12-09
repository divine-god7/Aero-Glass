package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zl1 implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;
    public final /* synthetic */ float r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ zl1(float f, float f2, md1 md1Var, s32 s32Var, float f3) {
        this.p = f;
        this.q = f2;
        this.s = md1Var;
        this.t = s32Var;
        this.r = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        d53 d53Var;
        zf1 zf1Var;
        float f;
        byte b = this.o;
        Object obj4 = this.t;
        Object obj5 = this.s;
        byte b2 = 0;
        switch (b) {
            case u42.s /* 0 */:
                final float[] fArr = (float[]) obj5;
                pm3 pm3Var = (pm3) obj4;
                k33 k33Var = (k33) obj;
                d33 d33Var = (d33) obj2;
                final od0 od0Var = (od0) obj3;
                k33Var.getClass();
                d33Var.getClass();
                float h = od0.h(od0Var.a);
                long j = od0Var.a;
                float g = od0.g(j);
                final float f2 = this.p;
                final float f3 = this.q;
                final float f4 = this.r;
                dm3 b3 = fm1.b(fArr, f2, f3, f4, h, g);
                vy3 vy3Var = (vy3) b3.o;
                pm3Var.i(((Number) b3.p).floatValue());
                int W = b33.W(vy3Var.c - vy3Var.a);
                if (W < 1) {
                    W = 1;
                }
                int W2 = b33.W(vy3Var.d - vy3Var.b);
                if (W2 < 1) {
                    W2 = 1;
                }
                if (!((W >= 0) & (W2 >= 0))) {
                    j72.a("width and height must be >= 0");
                }
                final ar3 e = d33Var.e(pd0.h(W, W, W2, W2));
                return k33Var.z0(od0.h(j), od0.g(j), t31.o, new bg1() { // from class: bm1
                    @Override // defpackage.bg1
                    public final Object k(Object obj6) {
                        zq3 zq3Var = (zq3) obj6;
                        zq3Var.getClass();
                        long j2 = od0.this.a;
                        vy3 vy3Var2 = (vy3) fm1.b(fArr, f2, f3, f4, od0.h(j2), od0.g(j2)).o;
                        zq3.i(zq3Var, e, b33.W(vy3Var2.a), b33.W(vy3Var2.b));
                        return t45.a;
                    }
                });
            default:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                md1 md1Var = (md1) obj5;
                s32 s32Var = (s32) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    d53 d53Var2 = d53.a;
                    g53 C = u42.C(d53Var2, this.p);
                    kp kpVar = new kp((byte) 0);
                    float f5 = this.q;
                    y80 a = w80.a(new np(f5, true, kpVar), g70.B, ih1Var, 0);
                    d53 d53Var3 = d53Var2;
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, C);
                    sb0.d.getClass();
                    ih1Var.g0();
                    boolean z = ih1Var.S;
                    zf1 zf1Var2 = gl2.g0;
                    if (z) {
                        ih1Var.k(zf1Var2);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var4, ih1Var, a);
                    lo4.d(eb0Var3, ih1Var, l);
                    ru3.u(hashCode, ih1Var, eb0Var2, ih1Var);
                    lo4.d(eb0Var, ih1Var, U);
                    ih1Var.d0(-1821993615);
                    ArrayList o0 = v70.o0(v70.K0(md1Var.c, 9), 3);
                    int size = o0.size();
                    int i = 0;
                    ih1 ih1Var2 = ih1Var;
                    while (i < size) {
                        Object obj6 = o0.get(i);
                        i++;
                        List<p12> list = (List) obj6;
                        u44 a2 = t44.a(new np(f5, true, new kp(b2)), g70.y, ih1Var2, 0);
                        int hashCode2 = Long.hashCode(ih1Var2.T);
                        to3 l2 = ih1Var2.l();
                        float f6 = f5;
                        d53 d53Var4 = d53Var3;
                        ArrayList arrayList = o0;
                        g53 U2 = w70.U(ih1Var2, d53Var4);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        int i2 = size;
                        if (ih1Var2.S) {
                            ih1Var2.k(zf1Var2);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var4, ih1Var2, a2);
                        lo4.d(eb0Var3, ih1Var2, l2);
                        ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
                        lo4.d(eb0Var, ih1Var2, U2);
                        ih1Var2.d0(1287273656);
                        ih1 ih1Var3 = ih1Var2;
                        for (p12 p12Var : list) {
                            boolean z2 = p12Var instanceof ao;
                            float f7 = this.r;
                            if (z2) {
                                ih1Var3.d0(1734332585);
                                f = f6;
                                d53Var = d53Var4;
                                zf1Var = zf1Var2;
                                rk.a(((ao) p12Var).b, s32Var, null, f7, false, ih1Var3, 0, 20);
                                ih1Var3.q(false);
                            } else {
                                d53Var = d53Var4;
                                zf1Var = zf1Var2;
                                f = f6;
                                if (p12Var instanceof w61) {
                                    ih1Var3.d0(1734335378);
                                    ih1 ih1Var4 = ih1Var3;
                                    rk.b(((w61) p12Var).b, s32Var, f7, null, ih1Var4, 0, 8);
                                    ih1Var3 = ih1Var4;
                                    ih1Var3.q(false);
                                } else if (p12Var instanceof zg4) {
                                    ih1Var3.d0(1734338650);
                                    zg4 zg4Var = (zg4) p12Var;
                                    bk bkVar = zg4Var.d;
                                    if (bkVar == null) {
                                        bkVar = new bk(li5.p(zg4Var), zg4Var.c, null, 0.0f, 0L, null, 0L, 1020);
                                    }
                                    rk.a(bkVar, s32Var, null, f7, false, ih1Var3, 0, 20);
                                    ih1Var3.q(false);
                                } else {
                                    if (!(p12Var instanceof md1) && !(p12Var instanceof vd5) && !(p12Var instanceof vq1) && !(p12Var instanceof nm4)) {
                                        throw ge.e(1734331274, ih1Var3, false);
                                    }
                                    ih1Var3.d0(1734348422);
                                    ih1Var3.q(false);
                                }
                            }
                            f6 = f;
                            d53Var4 = d53Var;
                            zf1Var2 = zf1Var;
                            ih1Var3 = ih1Var3;
                        }
                        d53 d53Var5 = d53Var4;
                        ih1Var3.q(false);
                        ih1Var3.q(true);
                        o0 = arrayList;
                        size = i2;
                        f5 = f6;
                        b2 = 0;
                        d53Var3 = d53Var5;
                        ih1Var2 = ih1Var3;
                    }
                    ih1Var2.q(b2);
                    ih1Var2.q(true);
                } else {
                    ih1Var.X();
                }
                return t45.a;
        }
    }

    public /* synthetic */ zl1(float[] fArr, float f, float f2, float f3, pm3 pm3Var) {
        this.s = fArr;
        this.p = f;
        this.q = f2;
        this.r = f3;
        this.t = pm3Var;
    }
}
