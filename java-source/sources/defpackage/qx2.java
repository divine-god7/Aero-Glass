package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qx2 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ ju2 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ bg1 r;

    public /* synthetic */ qx2(ju2 ju2Var, boolean z, bg1 bg1Var, int i) {
        this.p = ju2Var;
        this.q = z;
        this.r = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        int i;
        d52 g;
        byte b = this.o;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.r;
        boolean z = this.q;
        ju2 ju2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                int i2 = 0;
                int i3 = 2;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ArrayList u0 = aq.u0(new ju2[]{z ? ju2.o : null, ju2.p, ju2.q});
                    for (int size = u0.size(); i2 < size; size = size) {
                        int i4 = i2 + 1;
                        ju2 ju2Var2 = (ju2) u0.get(i2);
                        int ordinal = ju2Var2.ordinal();
                        if (ordinal == 0) {
                            i = 2131755191;
                        } else if (ordinal == 1) {
                            i = 2131755178;
                        } else if (ordinal != i3) {
                            g24.c();
                            break;
                        } else {
                            i = 2131755204;
                        }
                        String d = ho4.d(i, ih1Var);
                        int ordinal2 = ju2Var2.ordinal();
                        if (ordinal2 == 0) {
                            g = uf2.g();
                        } else if (ordinal2 == 1) {
                            g = uf2.d();
                        } else if (ordinal2 == i3) {
                            g = (d52) uf2.o.getValue();
                        } else {
                            g24.c();
                        }
                        d52 d52Var = g;
                        ab0 ab0Var = ju2Var2 == ju2Var ? gy5.e : null;
                        boolean f = ih1Var.f(bg1Var) | ih1Var.d(ju2Var2.ordinal());
                        Object P = ih1Var.P();
                        if (f || P == yb0.a) {
                            P = new ti1(bg1Var, ju2Var2, (byte) 21);
                            ih1Var.m0(P);
                        }
                        ih1 ih1Var2 = ih1Var;
                        vl1.c(d, null, null, (zf1) P, false, d52Var, 0L, null, ab0Var, ih1Var2, 0, 214);
                        i3 = i3;
                        ih1Var = ih1Var2;
                        i2 = i4;
                    }
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                sx2.a(ju2Var, z, bg1Var, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ qx2(boolean z, ju2 ju2Var, bg1 bg1Var) {
        this.q = z;
        this.p = ju2Var;
        this.r = bg1Var;
    }
}
