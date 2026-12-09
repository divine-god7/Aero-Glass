package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ks2 implements bd2 {
    public final bd2 a;
    public final js2 b;

    public ks2(bd2 bd2Var) {
        io4 io4Var = io4.a;
        this.a = bd2Var;
        this.b = new js2(io4.b, bd2Var.c());
    }

    @Override // defpackage.bd2
    public Object b(bo4 bo4Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = linkedHashMap.size() * 2;
        bo4 a = bo4Var.a(c());
        while (true) {
            int b = a.b(c());
            if (b == -1) {
                a.m(c());
                return linkedHashMap;
            }
            int i = b + size;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            io4 io4Var = io4.a;
            js2 js2Var = this.b;
            Object i2 = a.i(js2Var, i, io4Var, null);
            int b2 = a.b(js2Var);
            if (b2 == i + 1) {
                boolean containsKey = linkedHashMap2.containsKey(i2);
                bd2 bd2Var = this.a;
                linkedHashMap2.put(i2, (!containsKey || (bd2Var.c().c() instanceof gv3)) ? a.i(js2Var, b2, bd2Var, null) : a.i(js2Var, b2, bd2Var, v23.X(linkedHashMap2, i2)));
            } else {
                k64.a(ru3.i(i, b2, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            }
        }
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return this.b;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        map.size();
        js2 js2Var = this.b;
        co4 a = co4Var.a(js2Var);
        Map map2 = (Map) obj;
        map2.getClass();
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            a.h(js2Var, i, io4.a, key);
            i += 2;
            a.h(js2Var, i2, this.a, value);
        }
        a.k(js2Var);
    }
}
