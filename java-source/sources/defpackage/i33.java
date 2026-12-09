package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface i33 {
    default int a(q92 q92Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new aq0((d33) list.get(i2), r92.p, v92.p, b));
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList, pd0.b(0, i, 0, 0, 13)).d();
    }

    default int b(q92 q92Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new aq0((d33) list.get(i2), r92.p, v92.o, b));
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList, pd0.b(0, 0, 0, i, 7)).g();
    }

    j33 c(k33 k33Var, List list, long j);

    default int d(q92 q92Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new aq0((d33) list.get(i2), r92.o, v92.p, b));
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList, pd0.b(0, i, 0, 0, 13)).d();
    }

    default int e(q92 q92Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new aq0((d33) list.get(i2), r92.o, v92.o, b));
        }
        return c(new da2(q92Var, q92Var.getLayoutDirection()), arrayList, pd0.b(0, 0, 0, i, 7)).g();
    }
}
