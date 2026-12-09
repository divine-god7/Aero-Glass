package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tp2 implements f64 {
    public final void a(i64 i64Var) {
        if (!(i64Var instanceof i85)) {
            kp.v(i64Var, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: ");
            return;
        }
        h85 g = ((i85) i64Var).g();
        f44 c = i64Var.c();
        LinkedHashMap linkedHashMap = g.b;
        LinkedHashMap linkedHashMap2 = g.b;
        Iterator it = v70.Q0(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            c85 c85Var = (c85) linkedHashMap2.get(it.next());
            if (c85Var != null) {
                j37.a(c85Var, c, i64Var.h());
            }
        }
        if (v70.Q0(linkedHashMap2.keySet()).isEmpty()) {
            return;
        }
        c.D();
    }
}
