package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jz1 {
    public final List a;
    public final List b;
    public final int c;
    public final List d;

    public jz1(List list, List list2, int i, List list3) {
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = i;
        this.d = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public static jz1 a(jz1 jz1Var, List list, ArrayList arrayList, int i, List list2, int i2) {
        if ((i2 & 1) != 0) {
            list = jz1Var.a;
        }
        ArrayList arrayList2 = arrayList;
        if ((i2 & 2) != 0) {
            arrayList2 = jz1Var.b;
        }
        if ((i2 & 4) != 0) {
            i = jz1Var.c;
        }
        if ((i2 & 8) != 0) {
            list2 = jz1Var.d;
        }
        jz1Var.getClass();
        list.getClass();
        arrayList2.getClass();
        list2.getClass();
        return new jz1(list, arrayList2, i, list2);
    }

    public final gz1 b(long j) {
        Object obj;
        ArrayList c = c();
        int size = c.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = c.get(i);
            i++;
            if (((gz1) obj).getId() == j) {
                break;
            }
        }
        return (gz1) obj;
    }

    public final ArrayList c() {
        List list = this.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a80.k0(arrayList, ((pz1) it.next()).b);
        }
        ArrayList F0 = v70.F0(v70.F0(arrayList, this.b), this.d);
        ArrayList arrayList2 = new ArrayList();
        int size = F0.size();
        int i = 0;
        while (i < size) {
            Object obj = F0.get(i);
            i++;
            gz1 gz1Var = (gz1) obj;
            a80.k0(arrayList2, gz1Var instanceof id1 ? v70.F0(w70.Q(gz1Var), ((id1) gz1Var).c) : gz1Var instanceof pd5 ? v70.F0(w70.Q(gz1Var), ((pd5) gz1Var).c) : w70.Q(gz1Var));
        }
        return arrayList2;
    }

    public final HashSet d() {
        ArrayList c = c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = c.get(i2);
            i2++;
            if (obj instanceof tk) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            hashSet.add(((tk) obj2).b);
        }
        return hashSet;
    }

    public final HashSet e() {
        ArrayList c = c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = c.get(i2);
            i2++;
            if (obj instanceof m61) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            hashSet.add(((m61) obj2).c());
        }
        return hashSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jz1)) {
            return false;
        }
        jz1 jz1Var = (jz1) obj;
        return x92.j(this.a, jz1Var.a) && x92.j(this.b, jz1Var.b) && this.c == jz1Var.c && x92.j(this.d, jz1Var.d);
    }

    public final HashSet f() {
        ArrayList c = c();
        ArrayList arrayList = new ArrayList();
        int size = c.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = c.get(i2);
            i2++;
            if (obj instanceof jc5) {
                arrayList.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            hashSet.add(Integer.valueOf(((jc5) obj2).b));
        }
        return hashSet;
    }

    public final jz1 g(gz1 gz1Var, o12 o12Var, cu1 cu1Var) {
        Map map;
        gz1Var.getClass();
        o12Var.getClass();
        cu1Var.getClass();
        if (o12Var instanceof n12) {
            List list = this.a;
            int size = list.size();
            n12 n12Var = (n12) o12Var;
            int b = n12Var.b();
            if (b >= 0 && b < size) {
                if (n12Var.a() != null) {
                    return k(gz1Var, n12Var.b(), n12Var.a(), cu1Var, false);
                }
                int b2 = n12Var.b();
                pz1 d = ((pz1) list.get(b2)).d(cu1Var);
                fr3 a = my6.a(d.c(cu1Var), gz1Var.a(), cu1Var);
                if (a != null) {
                    ArrayList G0 = v70.G0(d.b, gz1Var);
                    Map map2 = d.c;
                    Long valueOf = Long.valueOf(gz1Var.getId());
                    p40 p40Var = a.a;
                    map2.getClass();
                    if (map2.isEmpty()) {
                        map = Collections.singletonMap(valueOf, p40Var);
                        map.getClass();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                        linkedHashMap.put(valueOf, p40Var);
                        map = linkedHashMap;
                    }
                    return a(this, j07.a(list, b2, pz1.a(d, G0, map, 1).d(cu1Var)), null, 0, null, 14);
                }
            }
        } else if (o12Var instanceof l12) {
            if (x92.j(gz1Var.a(), jk4.c)) {
                List list2 = this.b;
                if (list2.size() < this.c) {
                    ArrayList arrayList = new ArrayList(list2);
                    arrayList.add(b33.y(((l12) o12Var).a(), 0, arrayList.size()), gz1Var);
                    return a(this, null, arrayList, 0, null, 13);
                }
            }
        } else {
            if (!(o12Var instanceof m12)) {
                kp.r();
                return null;
            }
            m12 m12Var = (m12) o12Var;
            gz1 b3 = b(m12Var.a());
            id1 id1Var = b3 instanceof id1 ? (id1) b3 : null;
            if (id1Var != null && (gz1Var instanceof ne2)) {
                ArrayList O0 = v70.O0(id1Var.c);
                O0.add(b33.y(m12Var.b(), 0, O0.size()), gz1Var);
                return o(id1.c(id1Var, null, O0, null, 11));
            }
        }
        return null;
    }

    public final oz1 h(long j) {
        int i = 0;
        for (Object obj : this.a) {
            int i2 = i + 1;
            if (i < 0) {
                w70.g0();
                throw null;
            }
            int i3 = 0;
            for (Object obj2 : ((pz1) obj).b) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    w70.g0();
                    throw null;
                }
                gz1 gz1Var = (gz1) obj2;
                if (gz1Var.getId() == j) {
                    return new mz1(i, i3);
                }
                if (gz1Var instanceof id1) {
                    id1 id1Var = (id1) gz1Var;
                    Iterator it = id1Var.c.iterator();
                    int i5 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i5 = -1;
                            break;
                        }
                        if (((ne2) it.next()).getId() == j) {
                            break;
                        }
                        i5++;
                    }
                    if (i5 >= 0) {
                        return new lz1(i5, id1Var.a);
                    }
                }
                if (gz1Var instanceof pd5) {
                    pd5 pd5Var = (pd5) gz1Var;
                    Iterator it2 = pd5Var.c.iterator();
                    int i6 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i6 = -1;
                            break;
                        }
                        if (((qm4) it2.next()).getId() == j) {
                            break;
                        }
                        i6++;
                    }
                    if (i6 >= 0) {
                        return new nz1(i6, pd5Var.a);
                    }
                }
                i3 = i4;
            }
            i = i2;
        }
        int i7 = 0;
        for (Object obj3 : this.b) {
            int i8 = i7 + 1;
            if (i7 < 0) {
                w70.g0();
                throw null;
            }
            gz1 gz1Var2 = (gz1) obj3;
            if (gz1Var2.getId() == j) {
                return new kz1(i7);
            }
            if (gz1Var2 instanceof id1) {
                id1 id1Var2 = (id1) gz1Var2;
                Iterator it3 = id1Var2.c.iterator();
                int i9 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i9 = -1;
                        break;
                    }
                    if (((ne2) it3.next()).getId() == j) {
                        break;
                    }
                    i9++;
                }
                if (i9 >= 0) {
                    return new lz1(i9, id1Var2.a);
                }
            }
            i7 = i8;
        }
        return null;
    }

    public final int hashCode() {
        return this.d.hashCode() + ru3.c(this.c, yk2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final jz1 i(long j, o12 o12Var, cu1 cu1Var) {
        cu1Var.getClass();
        jz1 q = q(cu1Var);
        gz1 b = q.b(j);
        if (b == null) {
            return null;
        }
        oz1 h = q.h(j);
        if ((o12Var instanceof m12) && (h instanceof lz1)) {
            lz1 lz1Var = (lz1) h;
            m12 m12Var = (m12) o12Var;
            if (lz1Var.a() == m12Var.a()) {
                gz1 b2 = q.b(m12Var.a());
                id1 id1Var = b2 instanceof id1 ? (id1) b2 : null;
                if (id1Var != null) {
                    return q.o(id1.c(id1Var, null, wz6.a(id1Var.c, lz1Var.b(), m12Var.b()), null, 11));
                }
                kp.w("Required value was null.");
                return null;
            }
        }
        return q.v(j).g(b, o12Var, cu1Var);
    }

    public final long j() {
        Comparable comparable;
        ArrayList c = c();
        ArrayList arrayList = new ArrayList(w70.s(c, 10));
        int size = c.size();
        int i = 0;
        while (i < size) {
            Object obj = c.get(i);
            i++;
            arrayList.add(Long.valueOf(((gz1) obj).getId()));
        }
        List list = this.a;
        ArrayList arrayList2 = new ArrayList(w70.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((pz1) it.next()).a));
        }
        Iterator it2 = v70.F0(arrayList, arrayList2).iterator();
        if (it2.hasNext()) {
            Comparable comparable2 = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable3 = (Comparable) it2.next();
                if (comparable2.compareTo(comparable3) < 0) {
                    comparable2 = comparable3;
                }
            }
            comparable = comparable2;
        } else {
            comparable = null;
        }
        Long l = (Long) comparable;
        return (l != null ? l.longValue() : 0L) + 1;
    }

    public final jz1 k(gz1 gz1Var, int i, p40 p40Var, cu1 cu1Var, boolean z) {
        Map map;
        List list = this.a;
        pz1 d = ((pz1) list.get(i)).d(cu1Var);
        List list2 = d.b;
        uf1 e = my6.e(d.c(cu1Var), gz1Var.a(), p40Var, cu1Var);
        if (e == null || (!e.a().isEmpty() && !z)) {
            return null;
        }
        List a = e.a();
        ArrayList arrayList = new ArrayList(w70.s(a, 10));
        Iterator it = a.iterator();
        while (it.hasNext()) {
            arrayList.add((gz1) list2.get(((Number) it.next()).intValue()));
        }
        w82 F = w70.F(list2);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = F.iterator();
        while (true) {
            v82 v82Var = (v82) it2;
            if (!v82Var.q) {
                break;
            }
            Object next = v82Var.next();
            if (!((ArrayList) e.a()).contains(Integer.valueOf(((Number) next).intValue()))) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            int intValue = ((Number) obj).intValue();
            fr3 fr3Var = (fr3) ((ArrayList) e.b()).get(intValue);
            dm3 dm3Var = fr3Var != null ? new dm3(Long.valueOf(((gz1) list2.get(intValue)).getId()), fr3Var.a) : null;
            if (dm3Var != null) {
                arrayList3.add(dm3Var);
            }
        }
        Map b0 = v23.b0(arrayList3);
        Long valueOf = Long.valueOf(gz1Var.getId());
        p40 p40Var2 = e.c().a;
        if (b0.isEmpty()) {
            map = Collections.singletonMap(valueOf, p40Var2);
            map.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(b0);
            linkedHashMap.put(valueOf, p40Var2);
            map = linkedHashMap;
        }
        ArrayList arrayList4 = new ArrayList(w70.s(arrayList2, 10));
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            arrayList4.add((gz1) list2.get(((Number) obj2).intValue()));
        }
        jz1 a2 = a(this, j07.a(list, i, pz1.a(d, v70.G0(arrayList4, gz1Var), map, 1).d(cu1Var)), null, 0, null, 14);
        int size3 = arrayList.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList.get(i4);
            i4++;
            a2 = a2 != null ? a2.l((gz1) obj3, i + 1, null, cu1Var) : null;
        }
        return a2;
    }

    public final jz1 l(gz1 gz1Var, int i, p40 p40Var, cu1 cu1Var) {
        jz1 jz1Var;
        List list;
        pz1 d;
        fr3 a;
        Map map;
        gz1Var.getClass();
        cu1Var.getClass();
        if (i < 0 || i > this.a.size() || !my6.b(w70.Q(gz1Var.a()), cu1Var)) {
            return null;
        }
        int i2 = i;
        while (true) {
            if (i2 == this.a.size()) {
                this = this.u(i2, Math.max(this.j(), gz1Var.getId() + 1));
            }
            jz1Var = this;
            list = jz1Var.a;
            d = ((pz1) list.get(i2)).d(cu1Var);
            ArrayList c = d.c(cu1Var);
            a = (i2 != i || p40Var == null) ? my6.a(c, gz1Var.a(), cu1Var) : my6.d(c, gz1Var.a(), p40Var, cu1Var);
            if (a != null) {
                break;
            }
            i2++;
            this = jz1Var;
        }
        ArrayList G0 = v70.G0(d.b, gz1Var);
        Map map2 = d.c;
        Long valueOf = Long.valueOf(gz1Var.getId());
        p40 p40Var2 = a.a;
        map2.getClass();
        if (map2.isEmpty()) {
            map = Collections.singletonMap(valueOf, p40Var2);
            map.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
            linkedHashMap.put(valueOf, p40Var2);
            map = linkedHashMap;
        }
        return a(jz1Var, j07.a(list, i2, pz1.a(d, G0, map, 1).d(cu1Var)), null, 0, null, 14);
    }

    public final jz1 m(int i, long j) {
        gz1 b = b(j);
        jc5 jc5Var = b instanceof jc5 ? (jc5) b : null;
        return jc5Var != null ? n(jc5.c(jc5Var, i, null, null, 29)) : this;
    }

    public final jz1 n(qm4 qm4Var) {
        List<pz1> list = this.a;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        for (pz1 pz1Var : list) {
            arrayList.add(pz1.a(pz1Var, j07.b(pz1Var.b, qm4Var), null, 5));
        }
        return a(this, arrayList, null, 0, j07.b(this.d, qm4Var), 6);
    }

    public final jz1 o(gz1 gz1Var) {
        List list = this.a;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((pz1) it.next()).b(new iz1(gz1Var, (byte) 0)));
        }
        List<gz1> list2 = this.b;
        ArrayList arrayList2 = new ArrayList(w70.s(list2, 10));
        for (gz1 gz1Var2 : list2) {
            if (gz1Var2.getId() == gz1Var.getId()) {
                gz1Var2 = gz1Var;
            }
            arrayList2.add(gz1Var2);
        }
        List<gz1> list3 = this.d;
        ArrayList arrayList3 = new ArrayList(w70.s(list3, 10));
        for (gz1 gz1Var3 : list3) {
            if (gz1Var3.getId() == gz1Var.getId()) {
                gz1Var3 = gz1Var;
            }
            arrayList3.add(gz1Var3);
        }
        return a(this, arrayList, arrayList2, 0, arrayList3, 4);
    }

    public final jz1 p(cu1 cu1Var) {
        cu1Var.getClass();
        List list = this.a;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((pz1) it.next()).d(cu1Var));
        }
        return a(this, arrayList, null, 0, null, 14);
    }

    public final jz1 q(cu1 cu1Var) {
        List<pz1> list = this.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return this;
        }
        for (pz1 pz1Var : list) {
            List list2 = pz1Var.b;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (!pz1Var.c.containsKey(Long.valueOf(((gz1) it.next()).getId()))) {
                        return p(cu1Var);
                    }
                }
            }
        }
        return this;
    }

    public final jz1 r(List list, cu1 cu1Var, int i) {
        cu1Var.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!d().contains((uk) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = v70.q0(arrayList).iterator();
        while (it.hasNext()) {
            this = this.l(new tk(this.j(), (uk) it.next()), b33.y(i, 0, this.a.size()), null, cu1Var);
            if (this == null) {
                kp.w("Required value was null.");
                return null;
            }
        }
        return this;
    }

    public final jz1 s(long j, dc5 dc5Var) {
        gz1 b = b(j);
        return b instanceof tq1 ? o(tq1.c((tq1) b, null, null, dc5Var, 15)) : b instanceof jc5 ? o(jc5.c((jc5) b, 0, null, dc5Var, 15)) : b instanceof pd5 ? o(pd5.c((pd5) b, null, null, 0, dc5Var, 15)) : this;
    }

    public final jz1 t(ne2 ne2Var, long j, long j2, String str) {
        str.getClass();
        if (ne2Var.getId() != j) {
            gz1 b = b(j);
            ne2 ne2Var2 = b instanceof ne2 ? (ne2) b : null;
            if (ne2Var2 != null) {
                byte b2 = 2;
                id1 id1Var = new id1(j2, str, w70.R(ne2Var2, ne2Var));
                jz1 v = v(ne2Var.getId());
                oz1 h = v.h(j);
                if (h != null) {
                    if (h instanceof mz1) {
                        List list = v.a;
                        int i = ((mz1) h).a;
                        return a(v, j07.a(list, i, ((pz1) list.get(i)).b(new cs0(j, id1Var, b2))), null, 0, null, 14);
                    }
                    if (h instanceof kz1) {
                        return a(v, null, j07.a(v.b, ((kz1) h).a, id1Var), 0, null, 13);
                    }
                    if (!(h instanceof lz1) && !(h instanceof nz1)) {
                        kp.r();
                    }
                }
            }
        }
        return null;
    }

    public final String toString() {
        return "HomeLayout(pages=" + this.a + ", dock=" + this.b + ", dockCapacity=" + this.c + ", today=" + this.d + ")";
    }

    public final jz1 u(int i, long j) {
        ArrayList O0 = v70.O0(this.a);
        O0.add(b33.y(i, 0, O0.size()), new pz1(j));
        return a(this, O0, null, 0, null, 14);
    }

    public final jz1 v(long j) {
        List list = this.a;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((pz1) it.next()).b(new q7(j, (byte) 8)));
        }
        return a(this, arrayList, j07.c(this.b, j), 0, j07.c(this.d, j), 4);
    }

    public final jz1 w() {
        List list = this.a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((pz1) obj).b.isEmpty()) {
                arrayList.add(obj);
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        Collection collection = arrayList;
        if (isEmpty) {
            collection = w70.Q(pz1.a((pz1) v70.v0(list), s31.o, null, 5));
        }
        return a(this, (List) collection, null, 0, null, 14);
    }

    public /* synthetic */ jz1(List list, List list2, ArrayList arrayList, int i) {
        this(list, list2, 4, (i & 8) != 0 ? s31.o : arrayList);
    }
}
