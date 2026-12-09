package defpackage;

import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xq0 {
    public final String a;
    public final qs1 b;

    public xq0(Set set, qs1 qs1Var) {
        this.a = a(set);
        this.b = qs1Var;
    }

    public static String a(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xu xuVar = (xu) it.next();
            sb.append(xuVar.a);
            sb.append('/');
            sb.append(xuVar.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
