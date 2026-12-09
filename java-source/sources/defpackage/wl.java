package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wl implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ gq2 p;
    public final /* synthetic */ s32 q;
    public final /* synthetic */ q72 r;
    public final /* synthetic */ pg1 s;
    public final /* synthetic */ String t;
    public final /* synthetic */ pg1 u;
    public final /* synthetic */ w83 v;

    public /* synthetic */ wl(gq2 gq2Var, s32 s32Var, q72 q72Var, pg1 pg1Var, String str, pg1 pg1Var2, w83 w83Var, byte b) {
        this.o = b;
        this.p = gq2Var;
        this.q = s32Var;
        this.r = q72Var;
        this.s = pg1Var;
        this.t = str;
        this.u = pg1Var2;
        this.v = w83Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        float f;
        gq2 gq2Var;
        s32 s32Var;
        List list;
        boolean z;
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                boolean z2 = false;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if ((intValue & 17) != 16) {
                    z2 = true;
                }
                if (!ih1Var.U(intValue & 1, z2)) {
                    ih1Var.X();
                    break;
                } else {
                    ux5.a(u42.C(th4.c, 12.0f), null, d7.I(-1679743791, new wl(this.p, this.q, this.r, this.s, this.t, this.u, this.v, (byte) 1), ih1Var), ih1Var, 3078, 6);
                    break;
                }
            default:
                eb0 eb0Var = c53.r;
                eb0 eb0Var2 = c53.u;
                eb0 eb0Var3 = c53.s;
                eb0 eb0Var4 = c53.t;
                e00 e00Var = (e00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    float c = (e00Var.c() - 12.0f) / 2.0f;
                    gq2 gq2Var2 = this.p;
                    mq2 mq2Var = gq2Var2.a;
                    s52 s52Var = gq2Var2.b;
                    boolean j = x92.j(mq2Var, jq2.a);
                    s32 s32Var2 = this.q;
                    if (!j) {
                        ih1Var2.d0(-583060015);
                        ih1Var2.q(false);
                        List K0 = s52Var.size() <= 4 ? s52Var : v70.K0(s52Var, 3);
                        List r0 = s52Var.size() <= 4 ? s31.o : v70.r0(s52Var, 3);
                        y80 a = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l = ih1Var2.l();
                        d53 d53Var = d53.a;
                        g53 U = w70.U(ih1Var2, d53Var);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        List list2 = r0;
                        boolean z3 = ih1Var2.S;
                        sf2 sf2Var = gl2.g0;
                        if (z3) {
                            ih1Var2.k(sf2Var);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var4, ih1Var2, a);
                        lo4.d(eb0Var3, ih1Var2, l);
                        lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode));
                        lo4.c(ih1Var2);
                        lo4.d(eb0Var, ih1Var2, U);
                        ih1Var2.d0(-1933678000);
                        int i = 0;
                        while (i < 2) {
                            int i2 = i;
                            t45 t45Var2 = t45Var;
                            u44 a2 = t44.a(new np(12.0f, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
                            gq2 gq2Var3 = gq2Var2;
                            s32 s32Var3 = s32Var2;
                            int hashCode2 = Long.hashCode(ih1Var2.T);
                            to3 l2 = ih1Var2.l();
                            g53 U2 = w70.U(ih1Var2, d53Var);
                            sb0.d.getClass();
                            ih1Var2.g0();
                            gq2 gq2Var4 = gq2Var3;
                            if (ih1Var2.S) {
                                ih1Var2.k(sf2Var);
                            } else {
                                ih1Var2.p0();
                            }
                            lo4.d(eb0Var4, ih1Var2, a2);
                            lo4.d(eb0Var3, ih1Var2, l2);
                            lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode2));
                            lo4.c(ih1Var2);
                            lo4.d(eb0Var, ih1Var2, U2);
                            ih1Var2.d0(317491983);
                            int i3 = 0;
                            while (i3 < 2) {
                                int i4 = (i2 * 2) + i3;
                                g53 k = th4.k(d53Var, c);
                                i33 c2 = wz.c(g70.t, false);
                                d53 d53Var2 = d53Var;
                                List list3 = K0;
                                int hashCode3 = Long.hashCode(ih1Var2.T);
                                to3 l3 = ih1Var2.l();
                                g53 U3 = w70.U(ih1Var2, k);
                                sb0.d.getClass();
                                ih1Var2.g0();
                                int i5 = i3;
                                if (ih1Var2.S) {
                                    ih1Var2.k(sf2Var);
                                } else {
                                    ih1Var2.p0();
                                }
                                lo4.d(eb0Var4, ih1Var2, c2);
                                lo4.d(eb0Var3, ih1Var2, l3);
                                lo4.d(eb0Var2, ih1Var2, Integer.valueOf(hashCode3));
                                lo4.c(ih1Var2);
                                lo4.d(eb0Var, ih1Var2, U3);
                                if (i4 < list3.size()) {
                                    ih1Var2.d0(906328442);
                                    s32 s32Var4 = s32Var3;
                                    f = c;
                                    gq2Var = gq2Var4;
                                    qm.j((bk) list3.get(i4), s32Var4, f, this.s, ih1Var2, 0);
                                    ih1Var2.q(false);
                                    s32Var = s32Var4;
                                    list = list2;
                                    z = true;
                                } else {
                                    s32 s32Var5 = s32Var3;
                                    f = c;
                                    gq2Var = gq2Var4;
                                    if (i4 != 3 || list2.isEmpty()) {
                                        s32Var = s32Var5;
                                        list = list2;
                                        ih1Var2.d0(-1968313003);
                                        ih1Var2.q(false);
                                    } else {
                                        ih1Var2.d0(906334126);
                                        pg1 pg1Var = this.u;
                                        boolean f2 = ih1Var2.f(pg1Var) | ih1Var2.f(gq2Var);
                                        Object P = ih1Var2.P();
                                        if (f2 || P == yb0.a) {
                                            P = new c((Object) pg1Var, (Object) gq2Var, (Object) this.v, (byte) 6);
                                            ih1Var2.m0(P);
                                        }
                                        zf1 zf1Var = (zf1) P;
                                        list = list2;
                                        ih1 ih1Var3 = ih1Var2;
                                        qm.k(list, s32Var5, f, this.t, zf1Var, ih1Var3, 0);
                                        s32Var = s32Var5;
                                        ih1Var2 = ih1Var3;
                                        ih1Var2.q(false);
                                    }
                                    z = true;
                                }
                                ih1Var2.q(z);
                                gq2Var4 = gq2Var;
                                c = f;
                                s32Var3 = s32Var;
                                i3 = i5 + 1;
                                d53Var = d53Var2;
                                K0 = list3;
                                list2 = list;
                            }
                            ih1Var2.q(false);
                            ih1Var2.q(true);
                            gq2Var2 = gq2Var4;
                            i = i2 + 1;
                            list2 = list2;
                            c = c;
                            s32Var2 = s32Var3;
                            d53Var = d53Var;
                            K0 = K0;
                            t45Var = t45Var2;
                        }
                        t45 t45Var3 = t45Var;
                        ih1Var2.q(false);
                        ih1Var2.q(true);
                        break;
                    } else {
                        ih1Var2.d0(-583194555);
                        qm.b(gq2Var2.c, s32Var2, c, this.r, ih1Var2, 0);
                        ih1Var2.q(false);
                        break;
                    }
                }
                break;
        }
        return t45Var;
    }
}
