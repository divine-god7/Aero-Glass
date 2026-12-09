package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w67 extends rt5 {
    public final l34 q;
    public final HashMap r;

    public w67(l34 l34Var) {
        super("require");
        this.r = new HashMap();
        this.q = l34Var;
    }

    @Override // defpackage.rt5
    public final iw5 c(m40 m40Var, List list) {
        iw5 iw5Var;
        je6.a("require", 1, list);
        String a = ((lx5) m40Var.q).d(m40Var, (iw5) list.get(0)).a();
        HashMap hashMap = this.r;
        if (hashMap.containsKey(a)) {
            return (iw5) hashMap.get(a);
        }
        HashMap hashMap2 = this.q.a;
        if (hashMap2.containsKey(a)) {
            try {
                iw5Var = (iw5) ((Callable) hashMap2.get(a)).call();
            } catch (Exception unused) {
                kp.w("Failed to create API implementation: ".concat(String.valueOf(a)));
                return null;
            }
        } else {
            iw5Var = iw5.f;
        }
        if (iw5Var instanceof rt5) {
            hashMap.put(a, (rt5) iw5Var);
        }
        return iw5Var;
    }
}
