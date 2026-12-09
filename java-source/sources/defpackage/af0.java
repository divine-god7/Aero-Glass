package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class af0 implements pg1 {
    public final /* synthetic */ byte o = 3;
    public final /* synthetic */ Object p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ af0(qs1 qs1Var, w83 w83Var, boolean z, jd5 jd5Var, bg1 bg1Var) {
        this.r = qs1Var;
        this.s = w83Var;
        this.q = z;
        this.t = jd5Var;
        this.p = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        ob5 ob5Var;
        Object j5Var;
        byte b = this.o;
        Object obj3 = yb0.a;
        boolean z = this.q;
        boolean z2 = true;
        t45 t45Var = t45.a;
        Object obj4 = this.t;
        Object obj5 = this.p;
        Object obj6 = this.s;
        Object obj7 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                cg0.g(this.q, (da1) obj7, (si1) obj6, (bg1) obj5, (bg1) obj4, (ih1) obj, e44.Z(1));
                break;
            case 1:
                List list = (List) obj7;
                j12 j12Var = (j12) obj6;
                rd4 rd4Var = (rd4) obj4;
                bg1 bg1Var = (bg1) obj5;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    if (list.isEmpty()) {
                        ih1Var.d0(1499984018);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(1499460273);
                        List Q = w70.Q(null);
                        List list2 = list;
                        ArrayList arrayList = new ArrayList(w70.s(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((u32) it.next()).a);
                        }
                        ArrayList F0 = v70.F0(Q, arrayList);
                        String d = ho4.d(2131755633, ih1Var);
                        List Q2 = w70.Q(ho4.d(2131755634, ih1Var));
                        ArrayList arrayList2 = new ArrayList(w70.s(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((u32) it2.next()).b);
                        }
                        ArrayList F02 = v70.F0(Q2, arrayList2);
                        int indexOf = F0.indexOf(j12Var.p);
                        int i = indexOf < 0 ? 0 : indexOf;
                        boolean h = ih1Var.h(rd4Var) | ih1Var.h(F0);
                        Object P = ih1Var.P();
                        if (h || P == obj3) {
                            P = new m(rd4Var, F0, (byte) 19);
                            ih1Var.m0(P);
                        }
                        re4.f(d, F02, i, (bg1) P, bg1Var, null, ih1Var, 0, 32);
                        ih1Var.q(false);
                    }
                    String d2 = ho4.d(2131755635, ih1Var);
                    ih1Var.d0(-1198534939);
                    x41 x41Var = m42.r;
                    ArrayList arrayList3 = new ArrayList(w70.s(x41Var, 10));
                    Iterator it3 = x41Var.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(re4.t((m42) it3.next(), ih1Var));
                    }
                    ih1Var.q(false);
                    int ordinal = j12Var.q.ordinal();
                    boolean h2 = ih1Var.h(rd4Var);
                    Object P2 = ih1Var.P();
                    if (h2 || P2 == obj3) {
                        P2 = new pl0(rd4Var, (byte) 0);
                        ih1Var.m0(P2);
                    }
                    re4.f(d2, arrayList3, ordinal, (bg1) P2, bg1Var, null, ih1Var, 0, 32);
                    if (z) {
                        ih1Var.d0(1500345633);
                        String d3 = ho4.d(2131755733, ih1Var);
                        boolean z3 = j12Var.r;
                        boolean h3 = ih1Var.h(rd4Var);
                        Object P3 = ih1Var.P();
                        if (h3 || P3 == obj3) {
                            Object w8Var = new w8(1, rd4Var, rd4.class, "setThemedIcons", "setThemedIcons(Z)V", 0, (byte) 7);
                            ih1Var.m0(w8Var);
                            P3 = w8Var;
                        }
                        vl1.f(d3, z3, (bg1) ((ah1) P3), null, false, null, ih1Var, 0, 56);
                        ih1Var.q(false);
                        break;
                    } else {
                        ih1Var.d0(1500546482);
                        ih1Var.q(false);
                        break;
                    }
                } else {
                    ih1Var.X();
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                mw6.e((j12) obj7, (rd4) obj6, (ij3) obj5, this.q, (zf1) obj4, (ih1) obj, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((Integer) obj2).getClass();
                mw6.d((j12) obj7, (bg1) obj5, (zf1) obj6, (zf1) obj4, this.q, (ih1) obj, e44.Z(1));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                w83 w83Var = (w83) obj7;
                Iterable iterable = (List) obj6;
                ob5 ob5Var2 = (ob5) obj4;
                bg1 bg1Var2 = (bg1) obj5;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    String str = (String) w83Var.getValue();
                    boolean f = ih1Var2.f(w83Var);
                    Object P4 = ih1Var2.P();
                    if (f || P4 == obj3) {
                        P4 = new uc(w83Var, (byte) 25);
                        ih1Var2.m0(P4);
                    }
                    iz6.a(str, (bg1) P4, ho4.d(2131755989, ih1Var2), kp0.V(d53.a, "weatherSearch"), 0, ih1Var2, 3072, 16);
                    if (z) {
                        ih1Var2.d0(-1210323910);
                        ih1Var2.q(false);
                        break;
                    } else {
                        ih1Var2.d0(-1210703505);
                        if (iterable == null) {
                            iterable = s31.o;
                        }
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj8 : iterable) {
                            if (!ob5Var2.a.contains((pb5) obj8)) {
                                arrayList4.add(obj8);
                            }
                        }
                        int size = arrayList4.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj9 = arrayList4.get(i2);
                            i2++;
                            pb5 pb5Var = (pb5) obj9;
                            String str2 = pb5Var.a;
                            String str3 = pb5Var.b;
                            boolean f2 = ih1Var2.f(bg1Var2) | ih1Var2.f(ob5Var2) | ih1Var2.f(pb5Var) | ih1Var2.f(w83Var);
                            Object P5 = ih1Var2.P();
                            if (f2 || P5 == obj3) {
                                ob5Var = ob5Var2;
                                j5Var = new j5(bg1Var2, ob5Var, pb5Var, w83Var, (byte) 5);
                                ih1Var2.m0(j5Var);
                            } else {
                                ob5Var = ob5Var2;
                                j5Var = P5;
                            }
                            vl1.c(str2, null, str3, (zf1) j5Var, false, null, 0L, null, null, ih1Var2, 0, 498);
                            ob5Var2 = ob5Var;
                        }
                        ih1Var2.q(false);
                        break;
                    }
                } else {
                    ih1Var2.X();
                    break;
                }
            case 5:
                qs1 qs1Var = (qs1) obj7;
                w83 w83Var2 = (w83) obj6;
                jd5 jd5Var = (jd5) obj4;
                bg1 bg1Var3 = (bg1) obj5;
                ih1 ih1Var3 = (ih1) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                    ih1Var3.X();
                    break;
                } else {
                    ih1Var3.d0(-900757992);
                    x41 x41Var2 = yg4.p;
                    ArrayList arrayList5 = new ArrayList(w70.s(x41Var2, 10));
                    Iterator it4 = x41Var2.iterator();
                    while (it4.hasNext()) {
                        arrayList5.add(new ug4((yg4) it4.next()));
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int size2 = arrayList5.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj10 = arrayList5.get(i3);
                        i3++;
                        boolean z4 = z2;
                        if (!jd5Var.a.contains((ug4) obj10)) {
                            arrayList6.add(obj10);
                        }
                        z2 = z4;
                    }
                    int size3 = arrayList6.size();
                    int i4 = 0;
                    while (true) {
                        byte b2 = 17;
                        if (i4 >= size3) {
                            ih1Var3.q(false);
                            if (qs1Var != null) {
                                ih1Var3.d0(2141463197);
                                String d4 = ho4.d(2131755978, ih1Var3);
                                boolean f3 = ih1Var3.f(w83Var2);
                                Object P6 = ih1Var3.P();
                                if (f3 || P6 == obj3) {
                                    P6 = new tc(w83Var2, (byte) 17);
                                    ih1Var3.m0(P6);
                                }
                                vl1.a(d4, (zf1) P6, null, !z, false, ih1Var3, 0, 20);
                                ih1Var3.q(false);
                                break;
                            } else {
                                ih1Var3.d0(2141712096);
                                ih1Var3.q(false);
                                break;
                            }
                        } else {
                            Object obj11 = arrayList6.get(i4);
                            i4++;
                            ug4 ug4Var = (ug4) obj11;
                            String f4 = sq1.f(ug4Var, ih1Var3);
                            boolean f5 = ih1Var3.f(bg1Var3) | ih1Var3.f(jd5Var) | ih1Var3.f(ug4Var);
                            Object P7 = ih1Var3.P();
                            if (f5 || P7 == obj3) {
                                P7 = new c(bg1Var3, jd5Var, ug4Var, b2);
                                ih1Var3.m0(P7);
                            }
                            vl1.a(f4, (zf1) P7, null, !z, false, ih1Var3, 0, 20);
                        }
                    }
                }
            default:
                ((Integer) obj2).getClass();
                xf6.d((List) obj7, (si1) obj6, (s32) obj5, (nu) obj4, this.q, (ih1) obj, e44.Z(24577));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ af0(j12 j12Var, bg1 bg1Var, zf1 zf1Var, zf1 zf1Var2, boolean z, int i) {
        this.r = j12Var;
        this.p = bg1Var;
        this.s = zf1Var;
        this.t = zf1Var2;
        this.q = z;
    }

    public /* synthetic */ af0(j12 j12Var, rd4 rd4Var, ij3 ij3Var, boolean z, zf1 zf1Var, int i) {
        this.r = j12Var;
        this.s = rd4Var;
        this.p = ij3Var;
        this.q = z;
        this.t = zf1Var;
    }

    public /* synthetic */ af0(w83 w83Var, boolean z, List list, ob5 ob5Var, bg1 bg1Var) {
        this.r = w83Var;
        this.q = z;
        this.s = list;
        this.t = ob5Var;
        this.p = bg1Var;
    }

    public /* synthetic */ af0(List list, si1 si1Var, s32 s32Var, nu nuVar, boolean z, int i) {
        this.r = list;
        this.s = si1Var;
        this.p = s32Var;
        this.t = nuVar;
        this.q = z;
    }

    public /* synthetic */ af0(List list, j12 j12Var, rd4 rd4Var, bg1 bg1Var, boolean z) {
        this.r = list;
        this.s = j12Var;
        this.t = rd4Var;
        this.p = bg1Var;
        this.q = z;
    }

    public /* synthetic */ af0(boolean z, da1 da1Var, si1 si1Var, bg1 bg1Var, bg1 bg1Var2, int i) {
        this.q = z;
        this.r = da1Var;
        this.s = si1Var;
        this.p = bg1Var;
        this.t = bg1Var2;
    }
}
