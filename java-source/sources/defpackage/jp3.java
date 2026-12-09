package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jp3 extends k1 implements w52 {
    public final vo3 o;

    public jp3(vo3 vo3Var) {
        this.o = vo3Var;
    }

    @Override // defpackage.x
    public final int b() {
        return this.o.p;
    }

    @Override // defpackage.x, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        vo3 vo3Var = this.o;
        Object obj2 = vo3Var.get(key);
        return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && vo3Var.containsKey(entry.getKey());
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        r25 r25Var = this.o.o;
        t25[] t25VarArr = new t25[8];
        for (int i = 0; i < 8; i++) {
            t25VarArr[i] = new v25();
        }
        return new lp3(r25Var, t25VarArr);
    }
}
