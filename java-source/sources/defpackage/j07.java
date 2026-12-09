package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j07 {
    public static final ArrayList a(List list, int i, Object obj) {
        ArrayList O0 = v70.O0(list);
        O0.set(i, obj);
        return O0;
    }

    public static final ArrayList b(List list, qm4 qm4Var) {
        List<gz1> list2 = list;
        ArrayList arrayList = new ArrayList(w70.s(list2, 10));
        for (qm4 qm4Var2 : list2) {
            if (qm4Var2.getId() == qm4Var.getId()) {
                qm4Var2 = qm4Var;
            } else if (qm4Var2 instanceof pd5) {
                pd5 pd5Var = (pd5) qm4Var2;
                List<qm4> list3 = pd5Var.c;
                ArrayList arrayList2 = new ArrayList(w70.s(list3, 10));
                for (qm4 qm4Var3 : list3) {
                    if (qm4Var3.getId() == qm4Var.getId()) {
                        qm4Var3 = qm4Var;
                    }
                    arrayList2.add(qm4Var3);
                }
                qm4Var2 = pd5.c(pd5Var, null, arrayList2, 0, null, 27);
            }
            arrayList.add(qm4Var2);
        }
        return arrayList;
    }

    public static final ArrayList c(List list, long j) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gz1 d = d((gz1) it.next(), j);
            if (d != null) {
                arrayList.add(d);
            }
        }
        return arrayList;
    }

    public static final gz1 d(gz1 gz1Var, long j) {
        if (gz1Var.getId() != j) {
            if (gz1Var instanceof id1) {
                id1 id1Var = (id1) gz1Var;
                List list = id1Var.c;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (((ne2) it.next()).getId() == j) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                if (((ne2) obj).getId() != j) {
                                    arrayList.add(obj);
                                }
                            }
                            int size = arrayList.size();
                            if (size != 0) {
                                return size != 1 ? id1.c(id1Var, null, arrayList, null, 11) : (gz1) v70.H0(arrayList);
                            }
                        }
                    }
                }
            }
            if (gz1Var instanceof pd5) {
                pd5 pd5Var = (pd5) gz1Var;
                List list2 = pd5Var.c;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((qm4) it2.next()).getId() == j) {
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj2 : list2) {
                                if (((qm4) obj2).getId() != j) {
                                    arrayList2.add(obj2);
                                }
                            }
                            int size2 = arrayList2.size();
                            if (size2 != 0) {
                                return size2 != 1 ? pd5.c(pd5Var, null, arrayList2, 0, null, 27) : ((qm4) v70.H0(arrayList2)).b(pd5Var.b);
                            }
                        }
                    }
                }
            }
            return gz1Var;
        }
        return null;
    }
}
