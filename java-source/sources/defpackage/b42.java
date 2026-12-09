package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class b42 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ b42(boolean z, bg1 bg1Var, int i) {
        this.o = (byte) 2;
        this.p = z;
        this.q = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        d53 d53Var = d53.a;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    vl1.f(ho4.d(2131755616, ih1Var), this.p, this.q, kp0.V(d53Var, "iconPacksGlassEdge"), false, null, ih1Var, 3072, 48);
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    vl1.f(ho4.d(2131755715, ih1Var2), this.p, this.q, kp0.V(d53Var, "shareAnalytics"), false, null, ih1Var2, 3072, 48);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                re4.b(this.p, this.q, (ih1) obj, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    vl1.f(ho4.d(2131755668, ih1Var3), this.p, this.q, kp0.V(d53Var, "settingsLockScreen"), false, null, ih1Var3, 3072, 48);
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (!ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    ih1Var4.X();
                    break;
                } else {
                    vl1.f(ho4.d(2131755673, ih1Var4), this.p, this.q, kp0.V(d53Var, "lockScreenDepth"), false, null, ih1Var4, 3072, 48);
                    break;
                }
            default:
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (!ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    ih1Var5.X();
                    break;
                } else {
                    vl1.f(ho4.d(2131755669, ih1Var5), this.p, this.q, kp0.V(d53Var, "lockScreenAdaptive"), false, null, ih1Var5, 3072, 48);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ b42(byte b, bg1 bg1Var, boolean z) {
        this.o = b;
        this.p = z;
        this.q = bg1Var;
    }
}
