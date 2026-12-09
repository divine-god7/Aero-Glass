package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public interface l63 {
    default int a(q92 q92Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new aq0((d33) list2.get(i3), r92.p, v92.p, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList2, pd0.b(0, i, 0, 0, 13)).d();
    }

    default int b(q92 q92Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new aq0((d33) list2.get(i3), r92.p, v92.o, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList2, pd0.b(0, 0, 0, i, 7)).g();
    }

    j33 c(k33 k33Var, List list, long j);

    default int d(q92 q92Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new aq0((d33) list2.get(i3), r92.o, v92.p, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList2, pd0.b(0, i, 0, 0, 13)).d();
    }

    default int e(q92 q92Var, List list, int i) {
        ArrayList arrayList = (ArrayList) list;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list2 = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new aq0((d33) list2.get(i3), r92.o, v92.o, (byte) 0));
            }
            arrayList2.add(arrayList3);
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList2, pd0.b(0, 0, 0, i, 7)).g();
    }
}
