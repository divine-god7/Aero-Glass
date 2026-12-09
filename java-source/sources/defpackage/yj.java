package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yj implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ yj(String str, bg1 bg1Var, int i) {
        this.o = (byte) 2;
        this.p = str;
        this.q = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        Object obj3 = yb0.a;
        t45 t45Var = t45.a;
        bg1 bg1Var = this.q;
        String str = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String e = ho4.e(2131755232, new Object[]{str}, ih1Var);
                    boolean f = ih1Var.f(bg1Var);
                    Object P = ih1Var.P();
                    if (f || P == obj3) {
                        P = new hi(bg1Var, (byte) 3);
                        ih1Var.m0(P);
                    }
                    vl1.a(e, (zf1) P, null, false, false, ih1Var, 0, 28);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    String d = ho4.d(2131755655, ih1Var2);
                    boolean z = str == null;
                    boolean f2 = ih1Var2.f(bg1Var);
                    Object P2 = ih1Var2.P();
                    if (f2 || P2 == obj3) {
                        P2 = new hi(bg1Var, (byte) 11);
                        ih1Var2.m0(P2);
                    }
                    vl1.b(d, z, (zf1) P2, null, null, ih1Var2, 0, 24);
                    for (vk vkVar : xk.a) {
                        String str2 = vkVar.b;
                        boolean j = x92.j(str, vkVar.a);
                        boolean f3 = ih1Var2.f(bg1Var) | ih1Var2.h(vkVar);
                        Object P3 = ih1Var2.P();
                        if (f3 || P3 == obj3) {
                            P3 = new ae3(bg1Var, vkVar, (byte) 1);
                            ih1Var2.m0(P3);
                        }
                        vl1.b(str2, j, (zf1) P3, null, null, ih1Var2, 0, 24);
                    }
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                re4.k(str, bg1Var, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ yj(String str, bg1 bg1Var, byte b) {
        this.o = b;
        this.p = str;
        this.q = bg1Var;
    }
}
