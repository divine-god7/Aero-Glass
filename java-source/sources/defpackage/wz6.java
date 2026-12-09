package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class wz6 {
    public static final ArrayList a(List list, int i, int i2) {
        list.getClass();
        if (i >= 0) {
            List list2 = list;
            if (i < list2.size()) {
                ArrayList arrayList = new ArrayList(list2);
                arrayList.add(b33.y(i2, 0, arrayList.size()), arrayList.remove(i));
                return arrayList;
            }
        }
        k64.a(ru3.i(i, list.size(), "No element at ", " in a list of "));
        return null;
    }
}
