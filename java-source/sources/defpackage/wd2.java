package defpackage;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class wd2 {
    public cb3 b;
    public final HashMap a = new HashMap();
    public final tm3 c = ux5.x(null);

    public static final boolean a(String str, long j, vd2 vd2Var) {
        List<uk> list = vd2Var.a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (uk ukVar : list) {
            if (x92.j(ukVar.a, str) && ukVar.c == j) {
                return true;
            }
        }
        return false;
    }
}
