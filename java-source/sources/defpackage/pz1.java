package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pz1 {
    public final long a;
    public final List b;
    public final Map c;

    public pz1(long j, List list, Map map) {
        this.a = j;
        this.b = list;
        this.c = map;
    }

    public static pz1 a(pz1 pz1Var, List list, Map map, int i) {
        long j = pz1Var.a;
        if ((i & 4) != 0) {
            map = pz1Var.c;
        }
        pz1Var.getClass();
        map.getClass();
        return new pz1(j, list, map);
    }

    public final pz1 b(bg1 bg1Var) {
        p40 p40Var;
        Map map = this.c;
        map.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        List<gz1> list = this.b;
        ArrayList arrayList = new ArrayList();
        for (gz1 gz1Var : list) {
            gz1 gz1Var2 = (gz1) bg1Var.k(gz1Var);
            if (gz1Var2 == null) {
                gz1Var2 = null;
            } else if (gz1Var2.getId() != gz1Var.getId() && (p40Var = (p40) map.get(Long.valueOf(gz1Var.getId()))) != null) {
                linkedHashMap.put(Long.valueOf(gz1Var2.getId()), p40Var);
            }
            if (gz1Var2 != null) {
                arrayList.add(gz1Var2);
            }
        }
        HashSet hashSet = new HashSet();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            hashSet.add(Long.valueOf(((gz1) obj).getId()));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (hashSet.contains(Long.valueOf(((Number) entry.getKey()).longValue()))) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return a(this, arrayList, linkedHashMap2, 1);
    }

    public final ArrayList c(cu1 cu1Var) {
        cu1Var.getClass();
        List<gz1> list = this.b;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        for (gz1 gz1Var : list) {
            arrayList.add(new dm3(gz1Var.a(), this.c.get(Long.valueOf(gz1Var.getId()))));
        }
        return my6.c(arrayList, cu1Var);
    }

    public final pz1 d(cu1 cu1Var) {
        cu1Var.getClass();
        ArrayList R0 = v70.R0(this.b, c(cu1Var));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = R0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = R0.get(i2);
            i2++;
            if (((dm3) obj).p != null) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        List<dm3> J0 = v70.J0(arrayList, or4.k(new jq1((byte) 13), new jq1((byte) 14)));
        ArrayList arrayList3 = new ArrayList(w70.s(J0, 10));
        Iterator it = J0.iterator();
        while (it.hasNext()) {
            arrayList3.add((gz1) ((dm3) it.next()).o);
        }
        ArrayList arrayList4 = new ArrayList(w70.s(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList4.add((gz1) ((dm3) obj2).o);
        }
        ArrayList F0 = v70.F0(arrayList3, arrayList4);
        int Y = v23.Y(w70.s(J0, 10));
        if (Y < 16) {
            Y = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y);
        for (dm3 dm3Var : J0) {
            gz1 gz1Var = (gz1) dm3Var.o;
            fr3 fr3Var = (fr3) dm3Var.p;
            Long valueOf = Long.valueOf(gz1Var.getId());
            fr3Var.getClass();
            linkedHashMap.put(valueOf, fr3Var.a);
        }
        return a(this, F0, linkedHashMap, 1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz1)) {
            return false;
        }
        pz1 pz1Var = (pz1) obj;
        return this.a == pz1Var.a && x92.j(this.b, pz1Var.b) && x92.j(this.c, pz1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + yk2.e(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "HomePage(id=" + this.a + ", items=" + this.b + ", cells=" + this.c + ")";
    }

    public /* synthetic */ pz1(long j) {
        this(j, s31.o, t31.o);
    }
}
