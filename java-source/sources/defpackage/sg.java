package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sg {
    public static final rg a = new rg("");

    public static final ArrayList a(List list, int i, int i2) {
        if (i > i2) {
            i72.a("start (" + i + ") should be less than or equal to end (" + i2 + ")");
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            qg qgVar = (qg) list.get(i3);
            int i4 = qgVar.b;
            int i5 = qgVar.c;
            if (c(i, i2, i4, i5)) {
                arrayList.add(new qg(Math.max(i, qgVar.b) - i, Math.min(i2, i5) - i, qgVar.a, qgVar.d));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public static final List b(rg rgVar, int i, int i2, w5 w5Var) {
        List list;
        if (i == i2 || (list = rgVar.o) == null) {
            return null;
        }
        int i3 = 0;
        if (i == 0 && i2 >= rgVar.p.length()) {
            if (w5Var == null) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            while (i3 < size) {
                Object obj = list.get(i3);
                if (((Boolean) w5Var.k(((qg) obj).a)).booleanValue()) {
                    arrayList.add(obj);
                }
                i3++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        while (i3 < size2) {
            qg qgVar = (qg) list.get(i3);
            if (w5Var != null ? ((Boolean) w5Var.k(qgVar.a)).booleanValue() : true) {
                int i4 = qgVar.b;
                int i5 = qgVar.c;
                if (c(i, i2, i4, i5)) {
                    arrayList2.add(new qg(b33.y(qgVar.b, i, i2) - i, b33.y(i5, i, i2) - i, (ng) qgVar.a, qgVar.d));
                }
            }
            i3++;
        }
        return arrayList2;
    }

    public static final boolean c(int i, int i2, int i3, int i4) {
        return ((i < i4) & (i3 < i2)) | (((i == i2) | (i3 == i4)) & (i == i3));
    }
}
