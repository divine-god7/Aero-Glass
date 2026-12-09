package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jh6 {
    public static final boolean a(rg rgVar) {
        int length = rgVar.p.length();
        List list = rgVar.o;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                qg qgVar = (qg) list.get(i);
                if ((qgVar.f() instanceof hs2) && sg.c(0, length, qgVar.g(), qgVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }
}
