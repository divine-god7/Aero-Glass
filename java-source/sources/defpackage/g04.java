package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class g04 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ArrayList p;
    public final /* synthetic */ ab0 q;

    public /* synthetic */ g04(ArrayList arrayList, ab0 ab0Var, byte b) {
        this.o = b;
        this.p = arrayList;
        this.q = ab0Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        t45 t45Var = t45.a;
        ab0 ab0Var = this.q;
        ArrayList arrayList = this.p;
        e00 e00Var = (e00) obj;
        ih1 ih1Var = (ih1) obj2;
        int intValue = ((Integer) obj3).intValue();
        switch (b) {
            case u42.s /* 0 */:
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else if (ey0.a(e00Var.c(), e00Var.b() * 1.3f) < 0) {
                    if (ey0.a(e00Var.b(), j04.j) < 0) {
                        ih1Var.d0(1177955494);
                        j04.h(arrayList, ab0Var, ih1Var, 48);
                        ih1Var.q(false);
                        break;
                    } else {
                        ih1Var.d0(1177954022);
                        j04.g(arrayList, ab0Var, ih1Var, 48);
                        ih1Var.q(false);
                        break;
                    }
                } else {
                    ih1Var.d0(1177951568);
                    j04.i(arrayList, e00Var.b(), ab0Var, ih1Var, 384);
                    ih1Var.q(false);
                    break;
                }
            case 1:
                float f = j04.g;
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    int b2 = (int) (((e00Var.b() + j04.t) - ((j04.q + f) / 2.0f)) / f);
                    if (b2 < 0) {
                        b2 = 0;
                    }
                    int i = b2 + 1;
                    g53 o = th4.o();
                    y80 a = w80.a(x92.b, g70.B, ih1Var, 0);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, o);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    ih1Var.d0(-1196032614);
                    Iterator it = v70.K0(arrayList, i).iterator();
                    while (it.hasNext()) {
                        ab0Var.n((i62) it.next(), new ey0(f), ih1Var, 48);
                    }
                    ih1Var.q(false);
                    ih1Var.q(true);
                    break;
                }
            default:
                float f2 = j04.m;
                e00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    int b3 = (int) (e00Var.b() / f2);
                    if (b3 < 1) {
                        b3 = 1;
                    }
                    g53 o2 = th4.o();
                    y80 a2 = w80.a(x92.b, g70.B, ih1Var, 0);
                    int hashCode2 = Long.hashCode(ih1Var.T);
                    to3 l2 = ih1Var.l();
                    g53 U2 = w70.U(ih1Var, o2);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a2);
                    lo4.d(c53.s, ih1Var, l2);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U2);
                    ih1Var.d0(-199615518);
                    Iterator it2 = v70.K0(arrayList, b3).iterator();
                    while (it2.hasNext()) {
                        ab0Var.n((i62) it2.next(), new ey0(f2), ih1Var, 48);
                    }
                    ih1Var.q(false);
                    ih1Var.q(true);
                    break;
                }
        }
        return t45Var;
    }
}
