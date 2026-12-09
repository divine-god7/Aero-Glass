package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jf4 {
    public static final ArrayList a;

    static {
        List R = w70.R(d20.w, d20.v, d20.B, d20.A, d20.E);
        ArrayList arrayList = new ArrayList(w70.s(R, 10));
        Iterator it = R.iterator();
        while (it.hasNext()) {
            arrayList.add(new cf4((d20) it.next()));
        }
        a = arrayList;
    }

    public static final ef4 a(String str, List list) {
        Object obj;
        list.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (x92.j(((ef4) obj).getKey(), str)) {
                break;
            }
        }
        return (ef4) obj;
    }
}
