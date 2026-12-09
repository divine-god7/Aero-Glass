package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class px2 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ cz2 p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ px2(cz2 cz2Var, bg1 bg1Var) {
        this.p = cz2Var;
        this.q = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        uq1 uq1Var;
        d52 d52Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.q;
        cz2 cz2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i = 1;
                int i2 = 2;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    Iterator it = sz2.r.iterator();
                    while (it.hasNext()) {
                        sz2 sz2Var = (sz2) it.next();
                        boolean contains = cz2Var.g.contains(sz2Var);
                        int ordinal = sz2Var.ordinal();
                        if (ordinal == 0) {
                            uq1Var = uq1.u;
                        } else if (ordinal == i) {
                            uq1Var = uq1.x;
                        } else if (ordinal == i2) {
                            uq1Var = uq1.t;
                        } else if (ordinal != 3) {
                            g24.c();
                            break;
                        } else {
                            uq1Var = uq1.D;
                        }
                        String U = ps1.U(uq1Var, ih1Var);
                        int ordinal2 = sz2Var.ordinal();
                        if (ordinal2 == 0) {
                            d52Var = (d52) uf2.J0.getValue();
                        } else if (ordinal2 == i) {
                            d52Var = uf2.b();
                        } else if (ordinal2 == i2) {
                            d52Var = uf2.p();
                        } else if (ordinal2 == 3) {
                            d52Var = uf2.q();
                        } else {
                            g24.c();
                        }
                        ab0 ab0Var = contains ? gy5.d : null;
                        boolean g = ih1Var.g(contains) | ih1Var.f(bg1Var) | ih1Var.h(cz2Var) | ih1Var.d(sz2Var.ordinal());
                        Object P = ih1Var.P();
                        if (g || P == yb0.a) {
                            P = new hx2(contains, bg1Var, cz2Var, sz2Var);
                            ih1Var.m0(P);
                        }
                        vl1.c(U, null, null, (zf1) P, false, d52Var, 0L, null, ab0Var, ih1Var, 0, 214);
                        i2 = i2;
                        i = i;
                    }
                    break;
                }
                break;
            default:
                ((Integer) obj2).getClass();
                sx2.f(cz2Var, bg1Var, (ih1) obj, e44.Z(49));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ px2(cz2 cz2Var, bg1 bg1Var, int i) {
        this.p = cz2Var;
        this.q = bg1Var;
    }
}
