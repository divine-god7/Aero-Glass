package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class px4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ px4(Object obj, Object obj2, Object obj3, g53 g53Var, int i, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        g70 g70Var = yb0.a;
        byte b2 = 5;
        t45 t45Var = t45.a;
        Object obj3 = this.s;
        Object obj4 = this.r;
        Object obj5 = this.q;
        Object obj6 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ai0 ai0Var = (ai0) obj6;
                dx4 dx4Var = (dx4) obj5;
                y4 y4Var = (y4) obj4;
                w83 w83Var = (w83) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    String d = ho4.d(2131755748, ih1Var);
                    boolean z = ((rx4) w83Var.getValue()).f == null;
                    g53 V = kp0.V(d53.a, "settingsThemesRemove");
                    boolean h = ih1Var.h(ai0Var) | ih1Var.h(dx4Var) | ih1Var.h(y4Var);
                    Object P = ih1Var.P();
                    if (h || P == g70Var) {
                        P = new sf3(ai0Var, dx4Var, y4Var);
                        ih1Var.m0(P);
                    }
                    vl1.a(d, (zf1) P, V, z, true, ih1Var, 24960, 0);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                dh6.a((l40) obj6, (rx4) obj5, (zf1) obj4, (g53) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                gu0 gu0Var = (gu0) obj6;
                zf1 zf1Var = (zf1) obj5;
                g53 g53Var = (g53) obj4;
                os0 os0Var = (os0) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    Object P2 = ih1Var2.P();
                    if (P2 == g70Var) {
                        P2 = new gv4(b2);
                        ih1Var2.m0(P2);
                    }
                    ou0.a(gu0Var, zf1Var, va4.a(g53Var, (bg1) P2), d7.I(-1054238451, new fr1(os0Var, (byte) 17), ih1Var2), ih1Var2, 3072);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                ih6.h((String) obj6, (bg1) obj5, (uz4) obj4, (g53) obj3, (ih1) obj, e44.Z(3073));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                ng5.b((a01) obj6, (zz0) obj5, (si1) obj4, (g53) obj3, (ih1) obj, e44.Z(49));
                break;
            case 5:
                jk5 jk5Var = (jk5) obj6;
                ld1 ld1Var = (ld1) obj5;
                zf1 zf1Var2 = (zf1) obj4;
                zf1 zf1Var3 = (zf1) obj3;
                p12 p12Var = (p12) obj;
                fy4 fy4Var = (fy4) obj2;
                p12Var.getClass();
                fy4Var.getClass();
                ld1Var.getClass();
                if (!((vj5) jk5Var.s.o.getValue()).e) {
                    kp0.M(x92.D(jk5Var), null, new o9(jk5Var, p12Var, fy4Var, ld1Var, null, (byte) 19), 3);
                }
                int ordinal = fy4Var.ordinal();
                if (ordinal == 4) {
                    zf1Var2.a();
                    break;
                } else if (ordinal != 5) {
                    zf1Var3.a();
                    break;
                }
                break;
            default:
                bg1 bg1Var = (bg1) obj4;
                pg1 pg1Var = (pg1) obj3;
                vy3 vy3Var = (vy3) obj2;
                ((p12) obj).getClass();
                vy3Var.getClass();
                p12 p12Var2 = (p12) v70.x0(((tl3) obj5).d.b.h(), ((nm4) obj6).b);
                if (p12Var2 != null) {
                    p12 p12Var3 = ((Boolean) bg1Var.k(p12Var2)).booleanValue() ? p12Var2 : null;
                    if (p12Var3 != null) {
                        pg1Var.f(p12Var3, vy3Var);
                        break;
                    }
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ px4(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }
}
