package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ml0 implements pg1 {
    public final /* synthetic */ byte o = 2;
    public final /* synthetic */ j12 p;
    public final /* synthetic */ bg1 q;
    public final /* synthetic */ boolean r;

    public /* synthetic */ ml0(bg1 bg1Var, boolean z, j12 j12Var) {
        this.q = bg1Var;
        this.r = z;
        this.p = j12Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        ih1 ih1Var;
        byte b = this.o;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        j12 j12Var = this.p;
        boolean z = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var2 = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var2.U(1 & intValue, (intValue & 3) != 2)) {
                    bg1 bg1Var = this.q;
                    if (z) {
                        ih1Var2.d0(-1268018439);
                        re4.o(wd4.r, (d52) uf2.C.getValue(), re4.u, bg1Var, kp0.V(d53Var, "settingsThemes"), null, ih1Var2, 24582, 32);
                        ih1Var = ih1Var2;
                        ih1Var.q(false);
                    } else {
                        ih1Var = ih1Var2;
                        ih1Var.d0(-1267797409);
                        ih1Var.q(false);
                    }
                    d52 p = uf2.p();
                    long j = re4.m;
                    Iterator it = re4.c.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            dm3 dm3Var = (dm3) it.next();
                            if (((ww4) dm3Var.o) == j12Var.w) {
                                ih1 ih1Var3 = ih1Var;
                                re4.o(wd4.s, p, j, bg1Var, null, ho4.d(((Number) dm3Var.p).intValue(), ih1Var), ih1Var3, 6, 16);
                                re4.o(wd4.t, uf2.n(), re4.n, bg1Var, null, null, ih1Var3, 6, 48);
                                d52 o = uf2.o();
                                long j2 = re4.s;
                                for (dm3 dm3Var2 : re4.j) {
                                    if (((xu1) dm3Var2.o) == j12Var.E) {
                                        re4.o(wd4.v, o, j2, bg1Var, null, ho4.d(((Number) dm3Var2.p).intValue(), ih1Var), ih1Var, 6, 16);
                                        break;
                                    }
                                }
                                kp.g("Collection contains no element matching the predicate.");
                            }
                        } else {
                            kp.g("Collection contains no element matching the predicate.");
                        }
                    }
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                rl0.c(j12Var, this.q, z, (ih1) obj, e44.Z(1));
                break;
            default:
                ih1 ih1Var4 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var4.U(1 & intValue2, (intValue2 & 3) != 2)) {
                    d52 i = uf2.i();
                    long j3 = re4.p;
                    wd4 wd4Var = wd4.F;
                    bg1 bg1Var2 = this.q;
                    re4.o(wd4Var, i, j3, bg1Var2, null, null, ih1Var4, 6, 48);
                    d52 d52Var = (d52) uf2.y.getValue();
                    long j4 = re4.v;
                    Iterator it2 = re4.f.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            dm3 dm3Var3 = (dm3) it2.next();
                            if (((fb2) dm3Var3.o) == j12Var.H) {
                                re4.o(wd4.G, d52Var, j4, bg1Var2, kp0.V(d53Var, "settingsIsland"), ho4.d(((Number) dm3Var3.p).intValue(), ih1Var4), ih1Var4, 24582, 0);
                                if (z) {
                                    ih1Var4.d0(-1633205997);
                                    d52 d52Var2 = (d52) uf2.f0.getValue();
                                    long j5 = re4.t;
                                    re4.o(wd4.H, d52Var2, j5, bg1Var2, kp0.V(d53Var, "settingsStatusBar"), ho4.d(j12Var.N ? 2131755694 : 2131755693, ih1Var4), ih1Var4, 24582, 0);
                                    ih1Var4.q(false);
                                } else {
                                    ih1Var4.d0(-1632942373);
                                    ih1Var4.q(false);
                                }
                                re4.o(wd4.K, (d52) uf2.g.getValue(), re4.m, bg1Var2, null, null, ih1Var4, 6, 48);
                                re4.o(wd4.I, uf2.o(), re4.s, bg1Var2, null, ho4.d(j12Var.L ? 2131755694 : 2131755693, ih1Var4), ih1Var4, 6, 16);
                                d52 d52Var3 = (d52) uf2.x.getValue();
                                long j6 = re4.t;
                                for (dm3 dm3Var4 : re4.i) {
                                    if (((o50) dm3Var4.o) == j12Var.I) {
                                        re4.o(wd4.J, d52Var3, j6, bg1Var2, null, ho4.d(((Number) dm3Var4.p).intValue(), ih1Var4), ih1Var4, 6, 16);
                                        break;
                                    }
                                }
                                kp.g("Collection contains no element matching the predicate.");
                            }
                        } else {
                            kp.g("Collection contains no element matching the predicate.");
                        }
                    }
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ ml0(j12 j12Var, bg1 bg1Var, boolean z, int i) {
        this.p = j12Var;
        this.q = bg1Var;
        this.r = z;
    }

    public /* synthetic */ ml0(boolean z, bg1 bg1Var, j12 j12Var) {
        this.r = z;
        this.q = bg1Var;
        this.p = j12Var;
    }
}
