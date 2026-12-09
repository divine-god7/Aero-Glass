package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class el implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ w83 p;

    public /* synthetic */ el(w83 w83Var, byte b) {
        this.o = b;
        this.p = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        g70 g70Var = yb0.a;
        t45 t45Var = t45.a;
        w83 w83Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                bk bkVar = (bk) obj;
                vy3 vy3Var = (vy3) obj2;
                bkVar.getClass();
                vy3Var.getClass();
                w83Var.setValue(new dm3(bkVar, vy3Var));
                break;
            case 1:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    String str = (String) w83Var.getValue();
                    if (str == null) {
                        str = "";
                    }
                    String str2 = str;
                    boolean f = ih1Var.f(w83Var);
                    Object P = ih1Var.P();
                    if (f || P == g70Var) {
                        P = new uc(w83Var, (byte) 24);
                        ih1Var.m0(P);
                    }
                    iz6.a(str2, (bg1) P, ho4.d(2131755967, ih1Var), null, 6, ih1Var, 24576, 8);
                    break;
                } else {
                    ih1Var.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    String str3 = (String) w83Var.getValue();
                    e70.o.getClass();
                    e70 f2 = t57.f(str3);
                    for (dm3 dm3Var : sq1.c) {
                        e70 e70Var = (e70) dm3Var.o;
                        String d = ho4.d(((Number) dm3Var.p).intValue(), ih1Var2);
                        boolean z = f2 == e70Var;
                        boolean f3 = ih1Var2.f(w83Var) | ih1Var2.d(e70Var.ordinal());
                        Object P2 = ih1Var2.P();
                        if (f3 || P2 == g70Var) {
                            P2 = new ti1(e70Var, w83Var, (byte) 7);
                            ih1Var2.m0(P2);
                        }
                        vl1.b(d, z, (zf1) P2, null, null, ih1Var2, 0, 24);
                    }
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    String str4 = (String) w83Var.getValue();
                    cw0.o.getClass();
                    cw0 i = t57.i(str4);
                    for (dm3 dm3Var2 : sq1.d) {
                        cw0 cw0Var = (cw0) dm3Var2.o;
                        String d2 = ho4.d(((Number) dm3Var2.p).intValue(), ih1Var3);
                        boolean z2 = i == cw0Var;
                        boolean f4 = ih1Var3.f(w83Var) | ih1Var3.d(cw0Var.ordinal());
                        Object P3 = ih1Var3.P();
                        if (f4 || P3 == g70Var) {
                            P3 = new ti1(cw0Var, w83Var, (byte) 8);
                            ih1Var3.m0(P3);
                        }
                        vl1.b(d2, z2, (zf1) P3, null, null, ih1Var3, 0, 24);
                    }
                    break;
                } else {
                    ih1Var3.X();
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    Object P4 = ih1Var4.P();
                    if (P4 == g70Var) {
                        P4 = new uw1(w83Var, (byte) 9);
                        ih1Var4.m0(P4);
                    }
                    sx2.b((bg1) P4, ih1Var4, 6);
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
            case 5:
                zf1 zf1Var = (zf1) obj2;
                ((uk) obj).getClass();
                zf1Var.getClass();
                w83Var.setValue(zf1Var);
                break;
            case 6:
                af1 af1Var = (af1) obj;
                vy3 vy3Var2 = (vy3) obj2;
                af1Var.getClass();
                vy3Var2.getClass();
                w83Var.setValue(new dm3(af1Var, vy3Var2));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                p12 p12Var = (p12) obj;
                p12Var.getClass();
                ((pg1) w83Var.getValue()).f(p12Var, (p12) obj2);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                String str5 = (String) obj;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                str5.getClass();
                ((pg1) w83Var.getValue()).f(str5, bool);
                break;
            default:
                p12 p12Var2 = (p12) obj;
                vy3 vy3Var3 = (vy3) obj2;
                p12Var2.getClass();
                vy3Var3.getClass();
                w83Var.setValue(new dm3(p12Var2, vy3Var3));
                break;
        }
        return t45Var;
    }
}
