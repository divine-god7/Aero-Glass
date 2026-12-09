package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vk5 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ vk5(d52 d52Var, float f, qm3 qm3Var) {
        this.o = (byte) 1;
        this.q = d52Var;
        this.p = f;
        this.r = qm3Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        int i = 0;
        float f = this.p;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                bk bkVar = (bk) obj5;
                s32 s32Var = (s32) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    c81 c81Var = th4.c;
                    i33 c = wz.c(g70.t, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, c81Var);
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
                    if (bkVar == null) {
                        ih1Var.d0(-1891787842);
                    } else {
                        ih1Var.d0(-1891787841);
                        rk.a(bkVar, s32Var, null, f * 0.6f, false, ih1Var, 0, 20);
                    }
                    ih1Var.q(false);
                    ih1Var.q(true);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                d52 d52Var = (d52) obj5;
                qm3 qm3Var = (qm3) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    r32.a(d52Var, null, cr4.b(th4.k(d53Var, f * 0.4f), Integer.valueOf(qm3Var.h())), 0L, ih1Var2, 48, 8);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                d52 d52Var2 = (d52) obj5;
                fu0 fu0Var = (fu0) obj4;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 17) != 16)) {
                    r32.a(d52Var2, null, th4.k(d53Var, f * 0.48f * fu0Var.a), 0L, ih1Var3, 48, 8);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                s52 s52Var = (s52) obj5;
                Integer num = (Integer) obj4;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 17) != 16)) {
                    nv4.b((String) s52Var.get(num.intValue()), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, zl5.b(iw4.a(uo.b, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), f), ih1Var4, 0, 0, 131070);
                } else {
                    ih1Var4.X();
                }
                return t45Var;
            default:
                List list = (List) obj5;
                ym4 ym4Var = (ym4) obj4;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                ((ub1) obj).getClass();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 17) != 16)) {
                    for (Object obj6 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            w70.g0();
                            throw null;
                        }
                        String str = (String) obj6;
                        if (i < w70.G(list)) {
                            str = str + " ";
                        }
                        iw4 a = iw4.a(uo.f, 0L, 0L, qe1.u, null, 0L, rf3.d, 0L, null, 0, 16769019);
                        long b2 = b80.b(0.88f, b80.d);
                        boolean f2 = ih1Var5.f(ym4Var) | ih1Var5.d(i) | ih1Var5.c(f);
                        Object P = ih1Var5.P();
                        if (f2 || P == yb0.a) {
                            P = new ot0(ym4Var, i, f, (byte) 2);
                            ih1Var5.m0(P);
                        }
                        ih1 ih1Var6 = ih1Var5;
                        nv4.b(str, n63.C(d53Var, (bg1) P), b2, 0L, 0L, null, 0L, 0, false, 0, 0, a, ih1Var6, 384, 0, 131064);
                        i = i2;
                        ih1Var5 = ih1Var6;
                    }
                } else {
                    ih1Var5.X();
                }
                return t45Var;
        }
    }

    public /* synthetic */ vk5(Object obj, Object obj2, float f, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = f;
    }
}
