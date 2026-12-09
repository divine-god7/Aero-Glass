package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fl0 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ j12 p;

    public /* synthetic */ fl0(j12 j12Var, byte b) {
        this.o = b;
        this.p = j12Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        j12 j12Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = true;
                a00 a00Var = (a00) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                a00Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(a00Var) ? 4 : 2;
                }
                if ((intValue & 19) == 18) {
                    z = false;
                }
                if (!ih1Var.U(intValue & 1, z)) {
                    ih1Var.X();
                    break;
                } else {
                    hm0.e(a00Var, j12Var.y, j12Var.A, j12Var.C, j12Var.B, ih1Var, intValue & 14);
                    break;
                }
            case 1:
                boolean z2 = true;
                a00 a00Var2 = (a00) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                a00Var2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(a00Var2) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18) {
                    z2 = false;
                }
                if (!ih1Var2.U(intValue2 & 1, z2)) {
                    ih1Var2.X();
                    break;
                } else {
                    hm0.g(a00Var2, j12Var.E, j12Var.F, ih1Var2, intValue2 & 14);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = true;
                a00 a00Var3 = (a00) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                a00Var3.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ih1Var3.f(a00Var3) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18) {
                    z3 = false;
                }
                if (!ih1Var3.U(intValue3 & 1, z3)) {
                    ih1Var3.X();
                    break;
                } else {
                    hm0.h(a00Var3, j12Var.R, j12Var.S, j12Var.T, j12Var.M, j12Var.j, ih1Var3, intValue3 & 14);
                    break;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z4 = false;
                a00 a00Var4 = (a00) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                a00Var4.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= ih1Var4.f(a00Var4) ? 4 : 2;
                }
                if ((intValue4 & 19) != 18) {
                    z4 = true;
                }
                if (!ih1Var4.U(intValue4 & 1, z4)) {
                    ih1Var4.X();
                    break;
                } else {
                    mi1.a(a00Var4, new zy1(j12Var.k, j12Var.l, j12Var.m, j12Var.n), ih1Var4, intValue4 & 14);
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                boolean z5 = false;
                a00 a00Var5 = (a00) obj;
                ih1 ih1Var5 = (ih1) obj2;
                int intValue5 = ((Integer) obj3).intValue();
                a00Var5.getClass();
                if ((intValue5 & 6) == 0) {
                    intValue5 |= ih1Var5.f(a00Var5) ? 4 : 2;
                }
                if ((intValue5 & 19) != 18) {
                    z5 = true;
                }
                if (!ih1Var5.U(intValue5 & 1, z5)) {
                    ih1Var5.X();
                    break;
                } else {
                    hm0.d(a00Var5, j12Var.U, j12Var.V, j12Var.W, ih1Var5, intValue5 & 14);
                    break;
                }
            case 5:
                a00 a00Var6 = (a00) obj;
                ih1 ih1Var6 = (ih1) obj2;
                int intValue6 = ((Integer) obj3).intValue();
                a00Var6.getClass();
                if ((intValue6 & 6) == 0) {
                    intValue6 |= ih1Var6.f(a00Var6) ? 4 : 2;
                }
                if (!ih1Var6.U(intValue6 & 1, (intValue6 & 19) != 18)) {
                    ih1Var6.X();
                    break;
                } else {
                    hm0.b(a00Var6, j12Var.c, j12Var.d, j12Var.e, j12Var.b, ih1Var6, intValue6 & 14);
                    break;
                }
            case 6:
                a00 a00Var7 = (a00) obj;
                ih1 ih1Var7 = (ih1) obj2;
                int intValue7 = ((Integer) obj3).intValue();
                a00Var7.getClass();
                if ((intValue7 & 6) == 0) {
                    intValue7 |= ih1Var7.f(a00Var7) ? 4 : 2;
                }
                if (!ih1Var7.U(intValue7 & 1, (intValue7 & 19) != 18)) {
                    ih1Var7.X();
                    break;
                } else {
                    t61.b(a00Var7, j12Var.l, ih1Var7, intValue7 & 14);
                    break;
                }
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                a00 a00Var8 = (a00) obj;
                ih1 ih1Var8 = (ih1) obj2;
                int intValue8 = ((Integer) obj3).intValue();
                a00Var8.getClass();
                if ((intValue8 & 6) == 0) {
                    intValue8 |= ih1Var8.f(a00Var8) ? 4 : 2;
                }
                if (!ih1Var8.U(intValue8 & 1, (intValue8 & 19) != 18)) {
                    ih1Var8.X();
                    break;
                } else {
                    t61.f(a00Var8, j12Var.H, ih1Var8, intValue8 & 14);
                    break;
                }
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                a00 a00Var9 = (a00) obj;
                ih1 ih1Var9 = (ih1) obj2;
                int intValue9 = ((Integer) obj3).intValue();
                a00Var9.getClass();
                if ((intValue9 & 6) == 0) {
                    intValue9 |= ih1Var9.f(a00Var9) ? 4 : 2;
                }
                if (!ih1Var9.U(intValue9 & 1, (intValue9 & 19) != 18)) {
                    ih1Var9.X();
                    break;
                } else {
                    t61.k(a00Var9, j12Var.L, ih1Var9, intValue9 & 14);
                    break;
                }
            default:
                a00 a00Var10 = (a00) obj;
                ih1 ih1Var10 = (ih1) obj2;
                int intValue10 = ((Integer) obj3).intValue();
                a00Var10.getClass();
                if ((intValue10 & 6) == 0) {
                    intValue10 |= ih1Var10.f(a00Var10) ? 4 : 2;
                }
                if (!ih1Var10.U(intValue10 & 1, (intValue10 & 19) != 18)) {
                    ih1Var10.X();
                    break;
                } else {
                    t61.j(a00Var10, j12Var.N, ih1Var10, intValue10 & 14);
                    break;
                }
        }
        return t45Var;
    }
}
