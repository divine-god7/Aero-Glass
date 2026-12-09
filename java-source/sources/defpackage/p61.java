package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class p61 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ j12 p;
    public final /* synthetic */ rd4 q;

    public /* synthetic */ p61(j12 j12Var, rd4 rd4Var, byte b) {
        this.o = b;
        this.p = j12Var;
        this.q = rd4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        g70 g70Var = yb0.a;
        rd4 rd4Var = this.q;
        t45 t45Var = t45.a;
        j12 j12Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                mw6.f(j12Var, rd4Var, (ih1) obj, e44.Z(1));
                break;
            case 1:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String d = ho4.d(2131755702, ih1Var);
                    boolean z = j12Var.D;
                    rd4 rd4Var2 = this.q;
                    boolean h = ih1Var.h(rd4Var2);
                    Object P = ih1Var.P();
                    if (h || P == g70Var) {
                        P = new ql0(1, rd4Var2, rd4.class, "setReduceMotion", "setReduceMotion(Z)V", 0, (byte) 28);
                        ih1Var.m0(P);
                    }
                    vl1.f(d, z, (bg1) ((ah1) P), null, false, null, ih1Var, 0, 56);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                re4.a(j12Var, rd4Var, (ih1) obj, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    for (dm3 dm3Var : re4.g) {
                        f70 f70Var = (f70) dm3Var.o;
                        String d2 = ho4.d(((Number) dm3Var.p).intValue(), ih1Var2);
                        boolean z2 = j12Var.J == f70Var;
                        boolean d3 = ih1Var2.d(f70Var.ordinal()) | ih1Var2.h(j12Var) | ih1Var2.h(rd4Var);
                        Object P2 = ih1Var2.P();
                        if (d3 || P2 == g70Var) {
                            P2 = new sf3(f70Var, j12Var, rd4Var, (byte) 5);
                            ih1Var2.m0(P2);
                        }
                        vl1.b(d2, z2, (zf1) P2, null, null, ih1Var2, 0, 24);
                    }
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                re4.h(j12Var, rd4Var, (ih1) obj, e44.Z(1));
                break;
            case 5:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    for (dm3 dm3Var2 : re4.h) {
                        ss4 ss4Var = (ss4) dm3Var2.o;
                        String d4 = ho4.d(((Number) dm3Var2.p).intValue(), ih1Var3);
                        boolean z3 = j12Var.K == ss4Var;
                        boolean d5 = ih1Var3.d(ss4Var.ordinal()) | ih1Var3.h(j12Var) | ih1Var3.h(rd4Var);
                        Object P3 = ih1Var3.P();
                        if (d5 || P3 == g70Var) {
                            P3 = new sf3(ss4Var, j12Var, rd4Var, (byte) 3);
                            ih1Var3.m0(P3);
                        }
                        vl1.b(d4, z3, (zf1) P3, null, null, ih1Var3, 0, 24);
                    }
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                re4.r(j12Var, rd4Var, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ p61(j12 j12Var, rd4 rd4Var, int i, byte b) {
        this.o = b;
        this.p = j12Var;
        this.q = rd4Var;
    }
}
