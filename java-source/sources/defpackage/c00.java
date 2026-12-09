package defpackage;

import java.util.HashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class c00 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;

    public /* synthetic */ c00(d13 d13Var, fb5 fb5Var, int i) {
        this.o = (byte) 10;
        this.q = d13Var;
        this.p = fb5Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        byte b2 = 1;
        Object obj3 = this.p;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                hp4 hp4Var = (hp4) obj;
                od0 od0Var = (od0) obj2;
                break;
            case 1:
                ab0 ab0Var = (ab0) obj3;
                e00 e00Var = (e00) obj4;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.e(e00Var, ih1Var, 0);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                wz3 wz3Var = (wz3) obj4;
                fi4 fi4Var = (fi4) obj3;
                int intValue2 = ((Integer) obj).intValue();
                if (!(obj2 instanceof ib0)) {
                    if (!(obj2 instanceof s24)) {
                        if (!(obj2 instanceof nh1)) {
                            if (obj2 instanceof ey3) {
                                x92.R(fi4Var, intValue2, obj2);
                                ((ey3) obj2).c();
                                break;
                            }
                        } else {
                            x92.R(fi4Var, intValue2, obj2);
                            wz3Var.e((nh1) obj2);
                            break;
                        }
                    }
                } else {
                    wz3Var.f.b((ib0) obj2);
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                HashSet hashSet = (HashSet) obj4;
                String str = (String) obj;
                Long l = (Long) obj2;
                long longValue = l.longValue();
                str.getClass();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ml2 ml2Var = (ml2) obj4;
                pg1 pg1Var = (pg1) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    Boolean bool = (Boolean) ml2Var.g.getValue();
                    boolean booleanValue = bool.booleanValue();
                    ih1Var2.f0(bool);
                    boolean g = ih1Var2.g(booleanValue);
                    if (booleanValue) {
                        pg1Var.f(ih1Var2, 0);
                    } else {
                        if (ih1Var2.l != 0) {
                            cc0.a("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!ih1Var2.S) {
                            if (g) {
                                bi4 bi4Var = ih1Var2.G;
                                int i = bi4Var.g;
                                int i2 = bi4Var.h;
                                ac0 ac0Var = ih1Var2.M;
                                ac0Var.getClass();
                                ac0Var.d(false);
                                ac0Var.b.t.m0(ah3.c);
                                x92.S(ih1Var2.s, i, i2);
                                ih1Var2.G.t();
                            } else {
                                ih1Var2.W();
                            }
                        }
                    }
                    if (ih1Var2.y && ih1Var2.G.i == ih1Var2.z) {
                        ih1Var2.z = -1;
                        ih1Var2.y = false;
                    }
                    ih1Var2.q(false);
                    break;
                }
                break;
            case 5:
                mn2 mn2Var = (mn2) obj4;
                ln2 ln2Var = (ln2) obj3;
                ih1 ih1Var3 = (ih1) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if (!ih1Var3.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    nn2 nn2Var = (nn2) mn2Var.b.a();
                    int i3 = ln2Var.c;
                    Object obj5 = ln2Var.a;
                    if ((i3 >= nn2Var.a() || !nn2Var.b(i3).equals(obj5)) && (i3 = nn2Var.e(obj5)) != -1) {
                        ln2Var.c = i3;
                    }
                    int i4 = i3;
                    if (i4 != -1) {
                        ih1Var3.d0(-1664741271);
                        ux5.b(nn2Var, mn2Var.a, i4, ln2Var.a, ih1Var3, 0);
                        ih1Var3.q(false);
                    } else {
                        ih1Var3.d0(-1664505826);
                        ih1Var3.q(false);
                    }
                    boolean h = ih1Var3.h(ln2Var);
                    Object P = ih1Var3.P();
                    if (h || P == yb0.a) {
                        P = new e6(ln2Var, (byte) 14);
                        ih1Var3.m0(P);
                    }
                    kp0.i(obj5, (bg1) P, ih1Var3);
                    break;
                }
            case 6:
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ab0 ab0Var2 = (ab0) obj3;
                fp2 fp2Var = (fp2) obj4;
                ih1 ih1Var4 = (ih1) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if (!ih1Var4.U(intValue5 & 1, (intValue5 & 3) != 2)) {
                    ih1Var4.X();
                    break;
                } else {
                    ab0Var2.e(fp2Var, ih1Var4, 0);
                    break;
                }
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                cb3 cb3Var = (cb3) obj4;
                xa3 xa3Var = (xa3) obj3;
                b40 b40Var = (b40) obj;
                tt1 tt1Var = (tt1) obj2;
                gl2 gl2Var = cb3Var.I;
                if (!gl2Var.J()) {
                    cb3Var.g0 = true;
                    break;
                } else {
                    cb3Var.d0 = b40Var;
                    cb3Var.c0 = tt1Var;
                    ((n6) jl2.a(gl2Var)).getSnapshotObserver().a.d(cb3Var, cb3.j0, xa3Var);
                    cb3Var.g0 = false;
                    break;
                }
            case 9:
                lf2 lf2Var = (lf2) obj4;
                ab0 ab0Var3 = (ab0) obj3;
                ih1 ih1Var5 = (ih1) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if (!ih1Var5.U(intValue6 & 1, (intValue6 & 3) != 2)) {
                    ih1Var5.X();
                    break;
                } else {
                    b33.a(qc0.l.a(lf2Var), ab0Var3, ih1Var5, 0);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                d7.c((d13) obj4, (fb5) obj3, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ c00(ab0 ab0Var, Object obj, byte b) {
        this.o = b;
        this.p = ab0Var;
        this.q = obj;
    }

    public /* synthetic */ c00(Object obj, Object obj2, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
    }
}
