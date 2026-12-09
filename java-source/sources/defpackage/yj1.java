package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yj1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ si1 p;
    public final /* synthetic */ al1 q;

    public /* synthetic */ yj1(al1 al1Var, si1 si1Var) {
        this.o = (byte) 0;
        this.q = al1Var;
        this.p = si1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        final al1 al1Var = this.q;
        final byte b2 = 1;
        Object[] objArr = 0;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    boolean z = ((dl1) al1Var.n.getValue()) == dl1.p;
                    String d = ho4.d(2131756138, ih1Var);
                    boolean f = ih1Var.f(al1Var) | ih1Var.g(z);
                    Object P = ih1Var.P();
                    if (f || P == g70Var) {
                        P = new bd0(al1Var, z, (byte) 2);
                        ih1Var.m0(P);
                    }
                    zk1.f(this.p, d, z, (zf1) P, ih1Var, 0);
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    String d2 = ho4.d(2131756157, ih1Var2);
                    boolean b3 = al1Var.b();
                    boolean f2 = ih1Var2.f(al1Var);
                    Object P2 = ih1Var2.P();
                    if (f2 || P2 == g70Var) {
                        P2 = new zf1() { // from class: ak1
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b4 = b2;
                                t45 t45Var2 = t45.a;
                                al1 al1Var2 = al1Var;
                                switch (b4) {
                                    case u42.s /* 0 */:
                                        al1Var2.r.setValue(Boolean.valueOf(!al1Var2.a()));
                                        break;
                                    default:
                                        al1Var2.s.setValue(Boolean.valueOf(!al1Var2.b()));
                                        break;
                                }
                                return t45Var2;
                            }
                        };
                        ih1Var2.m0(P2);
                    }
                    zk1.f(this.p, d2, b3, (zf1) P2, ih1Var2, 0);
                    break;
                }
            default:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    String d3 = ho4.d(2131756143, ih1Var3);
                    boolean a = al1Var.a();
                    boolean f3 = ih1Var3.f(al1Var);
                    Object P3 = ih1Var3.P();
                    if (f3 || P3 == g70Var) {
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        P3 = new zf1() { // from class: ak1
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b4 = objArr2;
                                t45 t45Var2 = t45.a;
                                al1 al1Var2 = al1Var;
                                switch (b4) {
                                    case u42.s /* 0 */:
                                        al1Var2.r.setValue(Boolean.valueOf(!al1Var2.a()));
                                        break;
                                    default:
                                        al1Var2.s.setValue(Boolean.valueOf(!al1Var2.b()));
                                        break;
                                }
                                return t45Var2;
                            }
                        };
                        ih1Var3.m0(P3);
                    }
                    zk1.f(this.p, d3, a, (zf1) P3, ih1Var3, 0);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ yj1(si1 si1Var, al1 al1Var, byte b) {
        this.o = b;
        this.p = si1Var;
        this.q = al1Var;
    }
}
