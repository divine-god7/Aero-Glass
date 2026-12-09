package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public interface fv5 {
    static iw5 b(fv5 fv5Var, ww5 ww5Var, m40 m40Var, ArrayList arrayList) {
        String str = ww5Var.o;
        if (!fv5Var.l(str)) {
            if ("hasOwnProperty".equals(str)) {
                je6.a("hasOwnProperty", 1, arrayList);
                return fv5Var.l(((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(0)).a()) ? iw5.k : iw5.l;
            }
            kp.q(nt4.c("Object has no function ", str));
            return null;
        }
        iw5 j = fv5Var.j(str);
        if (j instanceof rt5) {
            return ((rt5) j).c(m40Var, arrayList);
        }
        throw new IllegalArgumentException(str + " is not a function");
    }

    void h(String str, iw5 iw5Var);

    iw5 j(String str);

    boolean l(String str);
}
