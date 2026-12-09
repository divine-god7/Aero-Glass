package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wi implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ lg1 u;

    public /* synthetic */ wi(s52 s52Var, boolean z, rp3 rp3Var, s32 s32Var, pg1 pg1Var, pg1 pg1Var2) {
        this.q = s52Var;
        this.p = z;
        this.r = rp3Var;
        this.s = s32Var;
        this.t = pg1Var;
        this.u = pg1Var2;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        float f;
        byte b = this.o;
        t45 t45Var = t45.a;
        d53 d53Var = d53.a;
        lg1 lg1Var = this.u;
        Object obj4 = this.t;
        Object obj5 = this.s;
        Object obj6 = this.r;
        Object obj7 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                s52 s52Var = (s52) obj7;
                rp3 rp3Var = (rp3) obj6;
                s32 s32Var = (s32) obj5;
                pg1 pg1Var = (pg1) obj4;
                pg1 pg1Var2 = (pg1) lg1Var;
                e00 e00Var = (e00) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                gy gyVar = g70.y;
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    int c = (int) (e00Var.c() / 80.0f);
                    if (c < 1) {
                        c = 1;
                    }
                    List<bk> K0 = v70.K0(s52Var, c);
                    boolean z = this.p;
                    sf2 sf2Var = gl2.g0;
                    if (z) {
                        ih1Var.d0(-619454151);
                        float f2 = 0.0f;
                        if (c > 1) {
                            float c2 = e00Var.c();
                            n80 n80Var = rk.a;
                            f = 56.0f;
                            f2 = ((ey0) b33.v(new ey0((c2 - (c * 56.0f)) / (c - 1)), new ey0(0.0f))).o;
                        } else {
                            f = 56.0f;
                        }
                        u44 a = t44.a(new np(f2, true, new kp((byte) 0)), gyVar, ih1Var, 0);
                        int hashCode = Long.hashCode(ih1Var.T);
                        to3 l = ih1Var.l();
                        g53 U = w70.U(ih1Var, d53Var);
                        sb0.d.getClass();
                        ih1Var.g0();
                        if (ih1Var.S) {
                            ih1Var.k(sf2Var);
                        } else {
                            ih1Var.p0();
                        }
                        lo4.d(eb0Var4, ih1Var, a);
                        lo4.d(eb0Var3, ih1Var, l);
                        ru3.u(hashCode, ih1Var, eb0Var2, ih1Var);
                        lo4.d(eb0Var, ih1Var, U);
                        ih1Var.d0(-968880771);
                        for (bk bkVar : K0) {
                            n80 n80Var2 = rk.a;
                            g53 m = th4.m(d53Var, f);
                            i33 c3 = wz.c(g70.q, false);
                            t45 t45Var2 = t45Var;
                            d53 d53Var2 = d53Var;
                            int hashCode2 = Long.hashCode(ih1Var.T);
                            to3 l2 = ih1Var.l();
                            g53 U2 = w70.U(ih1Var, m);
                            sb0.d.getClass();
                            ih1Var.g0();
                            if (ih1Var.S) {
                                ih1Var.k(sf2Var);
                            } else {
                                ih1Var.p0();
                            }
                            lo4.d(eb0Var4, ih1Var, c3);
                            lo4.d(eb0Var3, ih1Var, l2);
                            ru3.u(hashCode2, ih1Var, eb0Var2, ih1Var);
                            lo4.d(eb0Var, ih1Var, U2);
                            float f3 = 56.0f + f2;
                            ih1 ih1Var2 = ih1Var;
                            mj.a(bkVar, (fw3) rp3Var.get(Long.valueOf(bkVar.a.c)), false, s32Var, pg1Var, pg1Var2, new sh4(f3, 0.0f, f3, 0.0f, false, 10), ih1Var2, 384, 0);
                            ih1Var2.q(true);
                            ih1Var = ih1Var2;
                            f = 56.0f;
                            t45Var = t45Var2;
                            d53Var = d53Var2;
                        }
                        t45 t45Var3 = t45Var;
                        ge.n(ih1Var, false, true, false);
                        break;
                    } else {
                        ih1Var.d0(-618613865);
                        g53 d = th4.d(d53Var, 1.0f);
                        u44 a2 = t44.a(x92.a, gyVar, ih1Var, 0);
                        int hashCode3 = Long.hashCode(ih1Var.T);
                        to3 l3 = ih1Var.l();
                        g53 U3 = w70.U(ih1Var, d);
                        sb0.d.getClass();
                        ih1Var.g0();
                        if (ih1Var.S) {
                            ih1Var.k(sf2Var);
                        } else {
                            ih1Var.p0();
                        }
                        lo4.d(eb0Var4, ih1Var, a2);
                        lo4.d(eb0Var3, ih1Var, l3);
                        ru3.u(hashCode3, ih1Var, eb0Var2, ih1Var);
                        lo4.d(eb0Var, ih1Var, U3);
                        ih1Var.d0(250035643);
                        Iterator it = K0.iterator();
                        while (it.hasNext()) {
                            bk bkVar2 = (bk) it.next();
                            wl2 wl2Var = new wl2(1.0f, true);
                            i33 c4 = wz.c(g70.p, false);
                            d53 d53Var3 = d53Var;
                            int i = c;
                            int hashCode4 = Long.hashCode(ih1Var.T);
                            to3 l4 = ih1Var.l();
                            g53 U4 = w70.U(ih1Var, wl2Var);
                            sb0.d.getClass();
                            ih1Var.g0();
                            Iterator it2 = it;
                            if (ih1Var.S) {
                                ih1Var.k(sf2Var);
                            } else {
                                ih1Var.p0();
                            }
                            lo4.d(eb0Var4, ih1Var, c4);
                            lo4.d(eb0Var3, ih1Var, l4);
                            ru3.u(hashCode4, ih1Var, eb0Var2, ih1Var);
                            lo4.d(eb0Var, ih1Var, U4);
                            d53Var = d53Var3;
                            mj.a(bkVar2, (fw3) rp3Var.get(Long.valueOf(bkVar2.a.c)), false, s32Var, pg1Var, pg1Var2, th4.d(d53Var, 1.0f), ih1Var, 1573248, 0);
                            ih1Var.q(true);
                            it = it2;
                            c = i;
                        }
                        ih1Var.q(false);
                        ih1Var.d0(250050445);
                        int size = c - K0.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ik4.a(ih1Var, new wl2(1.0f, true));
                        }
                        ge.n(ih1Var, false, true, false);
                        break;
                    }
                } else {
                    ih1Var.X();
                    break;
                }
            default:
                String str = (String) obj7;
                String str2 = (String) obj6;
                d52 d52Var = (d52) obj5;
                String str3 = (String) obj4;
                zf1 zf1Var = (zf1) lg1Var;
                a00 a00Var = (a00) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var3.f(a00Var) ? 4 : 2;
                }
                if (ih1Var3.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ym1.d(str, str2, d52Var, this.p, ih1Var3, 0);
                    ym1.b(str3, zf1Var, a00Var.a(d53Var, g70.r), ih1Var3, 0);
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ wi(String str, String str2, d52 d52Var, boolean z, String str3, zf1 zf1Var) {
        this.q = str;
        this.r = str2;
        this.s = d52Var;
        this.p = z;
        this.t = str3;
        this.u = zf1Var;
    }
}
