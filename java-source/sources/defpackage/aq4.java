package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class aq4 {
    public static zp4 a() {
        return new zp4(null);
    }

    public static final i64 b(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(2131296472);
            i64 i64Var = tag instanceof i64 ? (i64) tag : null;
            if (i64Var != null) {
                return i64Var;
            }
            Object b = ho4.b(view);
            view = b instanceof View ? (View) b : null;
        }
        return null;
    }

    public static boolean c(byte b) {
        return b > -65;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.jz1 d(defpackage.jz1 r13, long r14, defpackage.fy4 r16, defpackage.cu1 r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aq4.d(jz1, long, fy4, cu1, java.lang.String):jz1");
    }

    public static final List e(oz1 oz1Var, boolean z, boolean z2, boolean z3) {
        ws2 x = w70.x();
        if (oz1Var instanceof mz1) {
            if (((mz1) oz1Var).a > 0) {
                x.add(fy4.o);
            }
            x.add(fy4.p);
            if (z3) {
                x.add(fy4.q);
            }
        } else {
            if (!(oz1Var instanceof kz1)) {
                if ((oz1Var instanceof lz1) || (oz1Var instanceof nz1)) {
                    return s31.o;
                }
                kp.r();
                return null;
            }
            x.add(fy4.r);
        }
        if (z2 && !z) {
            x.add(fy4.s);
        }
        x.add(fy4.t);
        return w70.q(x);
    }

    public static final p12 f(Map map, Map map2, Map map3, nh nhVar, Set set, gz1 gz1Var) {
        String b;
        bk bkVar;
        Map map4 = map;
        Map map5 = map2;
        nh nhVar2 = nhVar;
        bk bkVar2 = null;
        Object obj = null;
        bk bkVar3 = null;
        Object obj2 = null;
        if (gz1Var instanceof tk) {
            tk tkVar = (tk) gz1Var;
            uk ukVar = tkVar.b;
            long j = ukVar.c;
            long j2 = ukVar.c;
            aw3 aw3Var = (aw3) map5.get(Long.valueOf(j));
            if ((aw3Var != null ? aw3Var.a() : true) && ((bkVar = (bk) map4.get(ukVar)) == null || !bkVar.i)) {
                long j3 = tkVar.a;
                bk bkVar4 = (bk) map4.get(ukVar);
                if (bkVar4 == null) {
                    bkVar4 = new bk(tkVar.b, "", null, 0.0f, 0L, null, 0L, 1020);
                }
                aw3 aw3Var2 = (aw3) map5.get(Long.valueOf(j2));
                fw3 fw3Var = aw3Var2 != null ? aw3Var2.b : null;
                Integer num = (Integer) map3.get(new sx0(ukVar.a, j2));
                return new ao(j3, bkVar4, fw3Var, num != null ? num.intValue() : 0);
            }
        } else {
            Map map6 = map3;
            if (gz1Var instanceof m61) {
                m61 m61Var = (m61) gz1Var;
                return new w61(m61Var.getId(), m61Var.c());
            }
            if (gz1Var instanceof wg4) {
                wg4 wg4Var = (wg4) gz1Var;
                xg4 xg4Var = wg4Var.b;
                aw3 aw3Var3 = (aw3) map5.get(Long.valueOf(xg4Var.c()));
                if (aw3Var3 != null ? aw3Var3.a() : true) {
                    if (nhVar2 != null) {
                        Iterator it = nhVar2.b.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            bk bkVar5 = (bk) next;
                            if (x92.j(bkVar5.a.a, xg4Var.b()) && bkVar5.a.c == xg4Var.c()) {
                                obj = next;
                                break;
                            }
                        }
                        bkVar3 = (bk) obj;
                    }
                    return new zg4(wg4Var.a, xg4Var, wg4Var.c, bkVar3);
                }
            } else if (gz1Var instanceof id1) {
                id1 id1Var = (id1) gz1Var;
                List list = id1Var.c;
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                Map map7 = map4;
                while (it2.hasNext()) {
                    p12 f = f(map7, map5, map6, nhVar2, set, (gz1) it2.next());
                    if (f != null) {
                        arrayList.add(f);
                    }
                    map7 = map;
                    map5 = map2;
                    map6 = map3;
                    nhVar2 = nhVar;
                }
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    return new md1(id1Var.a, id1Var.b, o35.Y(arrayList), !x92.j(id1Var.d, jk4.c));
                }
            } else {
                if (gz1Var instanceof tq1) {
                    tq1 tq1Var = (tq1) gz1Var;
                    return new vq1(tq1Var.a, tq1Var.b, tq1Var.d, ho6.a(gz1Var));
                }
                if (gz1Var instanceof pd5) {
                    pd5 pd5Var = (pd5) gz1Var;
                    List list2 = pd5Var.c;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        p12 f2 = f(map, map2, map3, nhVar, set, (gz1) it3.next());
                        if (f2 != null) {
                            arrayList2.add(f2);
                        }
                    }
                    int size = arrayList2.size();
                    if (size != 0) {
                        if (size == 1) {
                            return (p12) v70.H0(arrayList2);
                        }
                        qm4 qm4Var = (qm4) v70.x0(pd5Var.d, list2);
                        Long valueOf = qm4Var != null ? Long.valueOf(qm4Var.getId()) : null;
                        long j4 = pd5Var.a;
                        s52 Y = o35.Y(arrayList2);
                        int size2 = arrayList2.size();
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= size2) {
                                i = -1;
                                break;
                            }
                            Object obj3 = arrayList2.get(i2);
                            i2++;
                            long id = ((p12) obj3).getId();
                            if (valueOf != null && id == valueOf.longValue()) {
                                break;
                            }
                            i++;
                        }
                        return new nm4(j4, Y, i >= 0 ? i : 0, ho6.a(gz1Var));
                    }
                } else {
                    if (!(gz1Var instanceof jc5)) {
                        kp.r();
                        return null;
                    }
                    jc5 jc5Var = (jc5) gz1Var;
                    fd5 fd5Var = jc5Var.c;
                    aw3 aw3Var4 = (aw3) map2.get(Long.valueOf(fd5Var.c()));
                    if (aw3Var4 != null ? aw3Var4.a() : true) {
                        if (nhVar != null) {
                            Iterator it4 = nhVar.b.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    break;
                                }
                                Object next2 = it4.next();
                                bk bkVar6 = (bk) next2;
                                if (x92.j(bkVar6.a.a, fd5Var.b()) && bkVar6.a.c == fd5Var.c()) {
                                    obj2 = next2;
                                    break;
                                }
                            }
                            bkVar2 = (bk) obj2;
                        }
                        bk bkVar7 = bkVar2;
                        long j5 = jc5Var.a;
                        int i3 = jc5Var.b;
                        if (bkVar7 == null || (b = bkVar7.b) == null) {
                            b = fd5Var.b();
                        }
                        return new vd5(j5, i3, b, bkVar7, jc5Var.c, !set.contains(Integer.valueOf(jc5Var.b)), ho6.a(gz1Var));
                    }
                }
            }
        }
        return null;
    }
}
