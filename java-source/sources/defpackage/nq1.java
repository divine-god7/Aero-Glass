package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nq1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ c04 p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ nq1(c04 c04Var, bg1 bg1Var) {
        this.o = (byte) 0;
        this.p = c04Var;
        this.q = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.q;
        c04 c04Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                byte b2 = 0;
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.d0(751842303);
                    ArrayList arrayList = c04Var.a;
                    int size = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (true) {
                        g70 g70Var = yb0.a;
                        if (i2 < size) {
                            Object obj3 = arrayList.get(i2);
                            int i3 = i2 + 1;
                            int i4 = i + 1;
                            if (i < 0) {
                                w70.g0();
                                throw null;
                            }
                            b04 b04Var = (b04) obj3;
                            if (b04Var.b) {
                                ih1Var.d0(-1571910256);
                                ih1Var.q(false);
                            } else {
                                ih1Var.d0(-1572181258);
                                String str = b04Var.a;
                                boolean f = ih1Var.f(bg1Var) | ih1Var.f(c04Var) | ih1Var.d(i);
                                Object P = ih1Var.P();
                                if (f || P == g70Var) {
                                    P = new rq1(bg1Var, c04Var, i, b2);
                                    ih1Var.m0(P);
                                }
                                iz6.a(str, (bg1) P, ho4.d(2131755975, ih1Var), null, 0, ih1Var, 0, 24);
                                ih1Var.q(false);
                            }
                            i2 = i3;
                            i = i4;
                        } else {
                            ih1Var.q(false);
                            String d = ho4.d(2131755971, ih1Var);
                            boolean f2 = ih1Var.f(bg1Var) | ih1Var.f(c04Var);
                            Object P2 = ih1Var.P();
                            if (f2 || P2 == g70Var) {
                                P2 = new pq1(bg1Var, c04Var, (byte) 1);
                                ih1Var.m0(P2);
                            }
                            vl1.a(d, (zf1) P2, null, false, false, ih1Var, 0, 28);
                        }
                    }
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                ((Integer) obj2).getClass();
                sq1.c(c04Var, bg1Var, (ih1) obj, e44.Z(1));
                return t45Var;
            default:
                ((Integer) obj2).getClass();
                j04.f(c04Var, bg1Var, (ih1) obj, e44.Z(1));
                return t45Var;
        }
    }

    public /* synthetic */ nq1(c04 c04Var, bg1 bg1Var, int i, byte b) {
        this.o = b;
        this.p = c04Var;
        this.q = bg1Var;
    }
}
