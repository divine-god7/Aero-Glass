package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vz4 {
    public final tm3 a = ux5.x(null);
    public final tm3 b = ux5.x(null);

    public final List a(List list) {
        List list2;
        list.getClass();
        dm3 dm3Var = (dm3) this.b.getValue();
        if (dm3Var != null) {
            if (!x92.j(dm3Var.o, list)) {
                dm3Var = null;
            }
            if (dm3Var != null && (list2 = (List) dm3Var.p) != null) {
                return list2;
            }
        }
        return list;
    }
}
