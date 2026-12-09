package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gx1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ s32 p;

    public /* synthetic */ gx1(s32 s32Var, byte b) {
        this.o = b;
        this.p = s32Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        s32 s32Var = this.p;
        t45 t45Var = t45.a;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                vo4 vo4Var = (vo4) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                vo4Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(vo4Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    if (s32Var == null || !vo4Var.c) {
                        s32Var = null;
                    }
                    if (s32Var != null) {
                        ih1Var.d0(-214691423);
                        ux5.a(null, null, d7.I(-949401560, new gx1(s32Var, b2), ih1Var), ih1Var, 3072, 7);
                        ih1Var.q(false);
                        break;
                    } else {
                        ih1Var.d0(-214691424);
                        ih1Var.q(false);
                        break;
                    }
                }
            case 1:
                e00 e00Var = (e00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                e00Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    rk.b(kf2.p, this.p, e00Var.c(), null, ih1Var2, 6, 8);
                    break;
                }
            default:
                k61 k61Var = (k61) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                k61Var.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var3.f(k61Var) ? 4 : 2;
                }
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    if (k61Var.d) {
                        ih1Var3.d0(1253855677);
                        ux5.a(null, null, d7.I(-563852410, new my2(k61Var, s32Var, (byte) 21), ih1Var3), ih1Var3, 3072, 7);
                    } else {
                        ih1Var3.d0(214889517);
                    }
                    ih1Var3.q(false);
                    break;
                }
        }
        return t45Var;
    }
}
