package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class q16 {
    public static final d91 a = new d91((byte) 1);

    public static c04 a(String str) {
        if (str == null) {
            str = "";
        }
        List<String> D = ko4.D(str);
        ArrayList arrayList = new ArrayList();
        for (String str2 : D) {
            b04 b04Var = so4.q(str2, "x ") ? new b04(ko4.G(str2, "x "), true) : str2.startsWith("- ") ? new b04(ko4.G(str2, "- ")) : ko4.C(str2) ? null : new b04(str2);
            if (b04Var != null) {
                arrayList.add(b04Var);
            }
        }
        return new c04(arrayList);
    }
}
