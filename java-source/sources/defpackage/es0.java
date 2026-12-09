package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class es0 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fu0 p;

    public /* synthetic */ es0(fu0 fu0Var, byte b) {
        this.o = b;
        this.p = fu0Var;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        fu0 fu0Var = this.p;
        a00 a00Var = (a00) obj;
        ((Integer) obj2).getClass();
        ih1 ih1Var = (ih1) obj3;
        int intValue = ((Integer) obj4).intValue();
        switch (b) {
            case u42.s /* 0 */:
                a00Var.getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 129) != 128)) {
                    ih1Var.X();
                    break;
                } else {
                    boolean f = ih1Var.f(fu0Var);
                    Object P = ih1Var.P();
                    if (f || P == g70Var) {
                        P = new js0(fu0Var, (byte) 0);
                        ih1Var.m0(P);
                    }
                    mt0.h(fu0Var, (zf1) P, null, ih1Var, 0);
                    break;
                }
            case 1:
                a00Var.getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 129) != 128)) {
                    ih1Var.X();
                    break;
                } else {
                    Object P2 = ih1Var.P();
                    if (P2 == g70Var) {
                        P2 = new f5((byte) 22);
                        ih1Var.m0(P2);
                    }
                    mt0.h(fu0Var, (zf1) P2, null, ih1Var, 48);
                    break;
                }
            default:
                a00Var.getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 129) != 128)) {
                    ih1Var.X();
                    break;
                } else {
                    Object P3 = ih1Var.P();
                    if (P3 == g70Var) {
                        P3 = new f5((byte) 27);
                        ih1Var.m0(P3);
                    }
                    mt0.h(fu0Var, (zf1) P3, null, ih1Var, 48);
                    break;
                }
        }
        return t45Var;
    }
}
