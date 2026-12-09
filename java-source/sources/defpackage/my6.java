package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class my6 {
    public static fr3 a(ArrayList arrayList, jk4 jk4Var, cu1 cu1Var) {
        jk4Var.getClass();
        cu1Var.getClass();
        wf1 wf1Var = new wf1(cu1Var);
        ArrayList t0 = v70.t0(arrayList);
        int size = t0.size();
        int i = 0;
        while (i < size) {
            Object obj = t0.get(i);
            i++;
            wf1Var.c((fr3) obj);
        }
        return wf1Var.a(jk4Var);
    }

    public static boolean b(List list, cu1 cu1Var) {
        cu1Var.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(w70.s(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new dm3((jk4) it.next(), null));
        }
        ArrayList c = c(arrayList, cu1Var);
        if (c.isEmpty()) {
            return true;
        }
        int size = c.size();
        int i = 0;
        while (i < size) {
            Object obj = c.get(i);
            i++;
            if (((fr3) obj) == null) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList c(ArrayList arrayList, cu1 cu1Var) {
        cu1Var.getClass();
        wf1 wf1Var = new wf1(cu1Var);
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size2) {
            Object obj = arrayList.get(i4);
            i4++;
            int i5 = i3 + 1;
            if (i3 < 0) {
                w70.g0();
                throw null;
            }
            dm3 dm3Var = (dm3) obj;
            jk4 jk4Var = (jk4) dm3Var.o;
            p40 p40Var = (p40) dm3Var.p;
            if (p40Var != null) {
                fr3 fr3Var = new fr3(p40Var, jk4Var);
                if (!wf1Var.b(fr3Var)) {
                    fr3Var = null;
                }
                if (fr3Var != null) {
                    wf1Var.c(fr3Var);
                    arrayList2.set(i3, fr3Var);
                }
            }
            i3 = i5;
        }
        int size3 = arrayList.size();
        int i6 = 0;
        while (i6 < size3) {
            Object obj2 = arrayList.get(i6);
            i6++;
            int i7 = i + 1;
            if (i < 0) {
                w70.g0();
                throw null;
            }
            jk4 jk4Var2 = (jk4) ((dm3) obj2).o;
            if (arrayList2.get(i) == null) {
                fr3 a = wf1Var.a(jk4Var2);
                if (a != null) {
                    wf1Var.c(a);
                } else {
                    a = null;
                }
                arrayList2.set(i, a);
            }
            i = i7;
        }
        return arrayList2;
    }

    public static fr3 d(ArrayList arrayList, jk4 jk4Var, p40 p40Var, cu1 cu1Var) {
        jk4Var.getClass();
        p40Var.getClass();
        cu1Var.getClass();
        wf1 wf1Var = new wf1(cu1Var);
        ArrayList t0 = v70.t0(arrayList);
        int size = t0.size();
        int i = 0;
        while (i < size) {
            Object obj = t0.get(i);
            i++;
            wf1Var.c((fr3) obj);
        }
        return wf1Var.d(p40Var, jk4Var);
    }

    public static uf1 e(ArrayList arrayList, jk4 jk4Var, p40 p40Var, cu1 cu1Var) {
        fr3 fr3Var;
        jk4Var.getClass();
        int i = jk4Var.b;
        p40Var.getClass();
        cu1Var.getClass();
        int i2 = cu1Var.b;
        int i3 = jk4Var.a;
        int i4 = cu1Var.a;
        if (i3 > i4 || i > i2) {
            return null;
        }
        fr3 fr3Var2 = new fr3(new p40(b33.y(p40Var.a, 0, i4 - i3), b33.y(p40Var.b, 0, i2 - i)), jk4Var);
        wf1 wf1Var = new wf1(cu1Var);
        wf1Var.c(fr3Var2);
        w82 F = w70.F(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = F.iterator();
        while (true) {
            v82 v82Var = (v82) it;
            if (!v82Var.q) {
                break;
            }
            Object next = v82Var.next();
            fr3 fr3Var3 = (fr3) arrayList.get(((Number) next).intValue());
            if (fr3Var3 != null) {
                p40 p40Var2 = fr3Var3.a;
                int i5 = p40Var2.a;
                p40 p40Var3 = fr3Var2.a;
                int i6 = p40Var3.a;
                jk4 jk4Var2 = fr3Var2.b;
                if (i5 < jk4Var2.a + i6) {
                    jk4 jk4Var3 = fr3Var3.b;
                    if (i6 < i5 + jk4Var3.a) {
                        int i7 = p40Var2.b;
                        int i8 = p40Var3.b;
                        if (i7 < jk4Var2.b + i8 && i8 < i7 + jk4Var3.b) {
                            arrayList2.add(next);
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        int i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            int i11 = i9 + 1;
            if (i9 < 0) {
                w70.g0();
                throw null;
            }
            fr3 fr3Var4 = (fr3) obj;
            if (fr3Var4 != null && !arrayList2.contains(Integer.valueOf(i9))) {
                wf1Var.c(fr3Var4);
            }
            i9 = i11;
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = v70.J0(arrayList2, or4.k(new ug(arrayList, (byte) 1), new ug(arrayList, (byte) 2))).iterator();
        while (it2.hasNext()) {
            int intValue = ((Number) it2.next()).intValue();
            Object obj2 = arrayList.get(intValue);
            obj2.getClass();
            fr3 fr3Var5 = (fr3) obj2;
            fr3 d = wf1Var.d(fr3Var5.a, fr3Var5.b);
            if (d != null) {
                wf1Var.c(d);
                fr3Var = d;
            } else {
                fr3Var = null;
            }
            arrayList3.set(intValue, fr3Var);
            if (d == null) {
                arrayList4.add(Integer.valueOf(intValue));
            }
        }
        return new uf1(fr3Var2, arrayList3, arrayList4);
    }
}
