package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ce implements pg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ ce(byte b) {
        this.o = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        d53 d53Var = d53.a;
        int i = 0;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                b60.e((gl2) obj).setModifier((g53) obj2);
                break;
            case 1:
                b60.e((gl2) obj).setDensity((tu0) obj2);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                b60.e((gl2) obj).setLifecycleOwner((br2) obj2);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                b60.e((gl2) obj).setSavedStateRegistryOwner((i64) obj2);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                y75 e = b60.e((gl2) obj);
                int ordinal = ((pk2) obj2).ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        g24.c();
                        break;
                    } else {
                        i = 1;
                    }
                }
                e.setLayoutDirection(i);
                break;
            case 5:
                b60.e((gl2) obj).setUpdateBlock((bg1) obj2);
                break;
            case 6:
                b60.e((gl2) obj).setReleaseBlock((bg1) obj2);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                String str = (String) obj;
                ph0 ph0Var = (ph0) obj2;
                str.getClass();
                ph0Var.getClass();
                if (str.length() == 0) {
                    break;
                } else {
                    break;
                }
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                StringBuilder sb = (StringBuilder) obj;
                e53 e53Var = (e53) obj2;
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(e53Var);
                break;
            case 9:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                }
                break;
            case 10:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    r32.a(uf2.l(), null, th4.k(d53Var, cg0.x), 0L, ih1Var2, 432, 8);
                    break;
                } else {
                    ih1Var2.X();
                    break;
                }
            case 11:
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                }
                break;
            case w17.c /* 12 */:
                ih1 ih1Var4 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (ih1Var4.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    r32.a(uf2.f(), null, null, 0L, ih1Var4, 48, 12);
                    break;
                } else {
                    ih1Var4.X();
                    break;
                }
            case 13:
                ih1 ih1Var5 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (ih1Var5.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    r32.a(uf2.n(), null, null, 0L, ih1Var5, 48, 12);
                    break;
                } else {
                    ih1Var5.X();
                    break;
                }
            case 14:
                ih1 ih1Var6 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (!ih1Var6.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    ih1Var6.X();
                    break;
                }
                break;
            case ho4.e /* 15 */:
                ih1 ih1Var7 = (ih1) obj;
                int intValue7 = ((Integer) obj2).intValue();
                if (ih1Var7.U(intValue7 & 1, (intValue7 & 3) != 2)) {
                    r32.a(uf2.i(), null, th4.k(d53Var, qy1.c), 0L, ih1Var7, 432, 8);
                    break;
                } else {
                    ih1Var7.X();
                    break;
                }
            case 16:
                ih1 ih1Var8 = (ih1) obj;
                int intValue8 = ((Integer) obj2).intValue();
                if (ih1Var8.U(intValue8 & 1, (intValue8 & 3) != 2)) {
                    r32.a(uf2.e(), null, null, b80.d, ih1Var8, 3120, 4);
                    break;
                } else {
                    ih1Var8.X();
                    break;
                }
            case 17:
                ih1 ih1Var9 = (ih1) obj;
                int intValue9 = ((Integer) obj2).intValue();
                if (ih1Var9.U(intValue9 & 1, (intValue9 & 3) != 2)) {
                    r32.a(uf2.e(), null, null, b80.d, ih1Var9, 3120, 4);
                    break;
                } else {
                    ih1Var9.X();
                    break;
                }
            case 18:
                ih1 ih1Var10 = (ih1) obj;
                int intValue10 = ((Integer) obj2).intValue();
                if (ih1Var10.U(intValue10 & 1, (intValue10 & 3) != 2)) {
                    r32.a(uf2.l(), null, null, 0L, ih1Var10, 48, 12);
                    break;
                } else {
                    ih1Var10.X();
                    break;
                }
            case 19:
                ih1 ih1Var11 = (ih1) obj;
                int intValue11 = ((Integer) obj2).intValue();
                if (ih1Var11.U(intValue11 & 1, (intValue11 & 3) != 2)) {
                    r32.a(uf2.f(), null, null, 0L, ih1Var11, 48, 12);
                    break;
                } else {
                    ih1Var11.X();
                    break;
                }
            case 20:
                ih1 ih1Var12 = (ih1) obj;
                int intValue12 = ((Integer) obj2).intValue();
                if (ih1Var12.U(intValue12 & 1, (intValue12 & 3) != 2)) {
                    r32.a((d52) uf2.k.getValue(), null, null, 0L, ih1Var12, 48, 12);
                    break;
                } else {
                    ih1Var12.X();
                    break;
                }
            case 21:
                ih1 ih1Var13 = (ih1) obj;
                int intValue13 = ((Integer) obj2).intValue();
                if (ih1Var13.U(intValue13 & 1, (intValue13 & 3) != 2)) {
                    r32.a((d52) uf2.d0.getValue(), null, null, 0L, ih1Var13, 48, 12);
                    break;
                } else {
                    ih1Var13.X();
                    break;
                }
            case 22:
                ih1 ih1Var14 = (ih1) obj;
                int intValue14 = ((Integer) obj2).intValue();
                if (ih1Var14.U(intValue14 & 1, (intValue14 & 3) != 2)) {
                    r32.a((d52) uf2.l.getValue(), null, null, 0L, ih1Var14, 48, 12);
                    break;
                } else {
                    ih1Var14.X();
                    break;
                }
            case 23:
                ih1 ih1Var15 = (ih1) obj;
                int intValue15 = ((Integer) obj2).intValue();
                if (ih1Var15.U(intValue15 & 1, (intValue15 & 3) != 2)) {
                    re4.g(ho4.d(2131755762, ih1Var15), ho4.d(2131755760, ih1Var15), ih1Var15, 0);
                    break;
                } else {
                    ih1Var15.X();
                    break;
                }
            case 24:
                ih1 ih1Var16 = (ih1) obj;
                int intValue16 = ((Integer) obj2).intValue();
                if (ih1Var16.U(intValue16 & 1, (intValue16 & 3) != 2)) {
                    for (sb3 sb3Var : ub3.a) {
                        re4.g(sb3Var.a, ru3.o(sb3Var.c, " · ", sb3Var.d.o), ih1Var16, 0);
                    }
                    break;
                } else {
                    ih1Var16.X();
                    break;
                }
            case 25:
                ih1 ih1Var17 = (ih1) obj;
                int intValue17 = ((Integer) obj2).intValue();
                if (ih1Var17.U(intValue17 & 1, (intValue17 & 3) != 2)) {
                    for (sb3 sb3Var2 : ub3.b) {
                        re4.g(sb3Var2.a, ru3.o(sb3Var2.c, " · ", sb3Var2.d.o), ih1Var17, 0);
                    }
                    break;
                } else {
                    ih1Var17.X();
                    break;
                }
            case 26:
                ih1 ih1Var18 = (ih1) obj;
                int intValue18 = ((Integer) obj2).intValue();
                if (ih1Var18.U(intValue18 & 1, (intValue18 & 3) != 2)) {
                    r32.a((d52) uf2.m.getValue(), null, th4.k(d53Var, re4.A), ml1.a(ih1Var18).b, ih1Var18, 432, 0);
                    break;
                } else {
                    ih1Var18.X();
                    break;
                }
            case 27:
                ih1 ih1Var19 = (ih1) obj;
                int intValue19 = ((Integer) obj2).intValue();
                if (ih1Var19.U(intValue19 & 1, (intValue19 & 3) != 2)) {
                    xf6.g((d52) uf2.Y.getValue(), 0.0f, ih1Var19, 0, 2);
                    break;
                } else {
                    ih1Var19.X();
                    break;
                }
            case 28:
                ih1 ih1Var20 = (ih1) obj;
                int intValue20 = ((Integer) obj2).intValue();
                if (ih1Var20.U(intValue20 & 1, (intValue20 & 3) != 2)) {
                    xf6.g((d52) uf2.c0.getValue(), 0.0f, ih1Var20, 0, 2);
                    break;
                } else {
                    ih1Var20.X();
                    break;
                }
            default:
                ih1 ih1Var21 = (ih1) obj;
                int intValue21 = ((Integer) obj2).intValue();
                if (ih1Var21.U(intValue21 & 1, (intValue21 & 3) != 2)) {
                    zl6.a(0, ih1Var21);
                    break;
                } else {
                    ih1Var21.X();
                    break;
                }
        }
        return t45Var;
    }
}
