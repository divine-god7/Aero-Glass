package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x54 implements w54 {
    public final bg1 o;
    public final q83 p;
    public q83 q;

    public x54(Map map, bg1 bg1Var) {
        q83 q83Var;
        this.o = bg1Var;
        if (map == null || map.isEmpty()) {
            q83Var = null;
        } else {
            q83Var = new q83(map.size());
            for (Map.Entry entry : map.entrySet()) {
                q83Var.m(entry.getKey(), entry.getValue());
            }
        }
        this.p = q83Var;
    }

    @Override // defpackage.w54
    public final v54 a(String str, zf1 zf1Var) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!or4.H(str.charAt(i))) {
                q83 q83Var = this.q;
                if (q83Var == null) {
                    long[] jArr = u64.a;
                    q83Var = new q83();
                    this.q = q83Var;
                }
                Object g = q83Var.g(str);
                if (g == null) {
                    g = new ArrayList();
                    q83Var.m(str, g);
                }
                ((List) g).add(zf1Var);
                return new sk(q83Var, str, zf1Var);
            }
        }
        kp.q("Registered key is empty or blank");
        return null;
    }

    @Override // defpackage.w54
    public final boolean d(Object obj) {
        return ((Boolean) this.o.k(obj)).booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    @Override // defpackage.w54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map e() {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x54.e():java.util.Map");
    }

    @Override // defpackage.w54
    public final Object f(String str) {
        q83 q83Var = this.p;
        List list = q83Var != null ? (List) q83Var.k(str) : null;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && q83Var != null) {
            List subList = list.subList(1, list.size());
            int f = q83Var.f(str);
            if (f < 0) {
                f = ~f;
            }
            Object[] objArr = q83Var.c;
            Object obj = objArr[f];
            q83Var.b[f] = str;
            objArr[f] = subList;
        }
        return list.get(0);
    }
}
