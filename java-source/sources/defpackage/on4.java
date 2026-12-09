package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class on4 implements Map.Entry, wc2 {
    public final Object o;
    public Object p;
    public final /* synthetic */ pn4 q;

    public on4(pn4 pn4Var) {
        this.q = pn4Var;
        Map.Entry entry = pn4Var.r;
        entry.getClass();
        this.o = entry.getKey();
        Map.Entry entry2 = pn4Var.r;
        entry2.getClass();
        this.p = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.o;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.p;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        pn4 pn4Var = this.q;
        uj4 uj4Var = pn4Var.o;
        if (uj4Var.c().d != pn4Var.q) {
            kp.d();
            return null;
        }
        Object obj2 = this.p;
        uj4Var.put(this.o, obj);
        this.p = obj;
        return obj2;
    }
}
