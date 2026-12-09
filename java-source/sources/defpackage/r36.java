package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class r36 {
    public static final g53 a(g53 g53Var, fi fiVar) {
        return g53Var.f(new ax0(fiVar));
    }

    public static final List b(i54 i54Var) {
        int j = ux5.j(i54Var, "id");
        int j2 = ux5.j(i54Var, "seq");
        int j3 = ux5.j(i54Var, "from");
        int j4 = ux5.j(i54Var, "to");
        ws2 x = w70.x();
        while (i54Var.A()) {
            x.add(new we1((int) i54Var.getLong(j), (int) i54Var.getLong(j2), i54Var.g(j3), i54Var.g(j4)));
        }
        return v70.I0(w70.q(x));
    }

    public static final rr4 c(b54 b54Var, String str, boolean z) {
        i54 E = b54Var.E("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int j = ux5.j(E, "seqno");
            int j2 = ux5.j(E, "cid");
            int j3 = ux5.j(E, "name");
            int j4 = ux5.j(E, "desc");
            if (j != -1 && j2 != -1 && j3 != -1 && j4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (E.A()) {
                    if (((int) E.getLong(j2)) >= 0) {
                        int i = (int) E.getLong(j);
                        String g = E.g(j3);
                        String str2 = E.getLong(j4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i), g);
                        linkedHashMap2.put(Integer.valueOf(i), str2);
                    }
                }
                List J0 = v70.J0(linkedHashMap.entrySet(), new cd1((byte) 26));
                ArrayList arrayList = new ArrayList(w70.s(J0, 10));
                Iterator it = J0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List N0 = v70.N0(arrayList);
                List J02 = v70.J0(linkedHashMap2.entrySet(), new cd1((byte) 27));
                ArrayList arrayList2 = new ArrayList(w70.s(J02, 10));
                Iterator it2 = J02.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                rr4 rr4Var = new rr4(str, z, N0, v70.N0(arrayList2));
                b33.u(E, null);
                return rr4Var;
            }
            b33.u(E, null);
            return null;
        } finally {
        }
    }
}
