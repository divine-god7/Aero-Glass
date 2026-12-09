package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ji4 implements Map.Entry, Comparable {
    public final Comparable o;
    public Object p;
    public final /* synthetic */ ii4 q;

    public ji4(ii4 ii4Var, Comparable comparable, Object obj) {
        this.q = ii4Var;
        this.o = comparable;
        this.p = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.o.compareTo(((ji4) obj).o);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.o;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.p;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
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
    public final int hashCode() {
        Comparable comparable = this.o;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.p;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.q.b();
        Object obj2 = this.p;
        this.p = obj;
        return obj2;
    }

    public final String toString() {
        return this.o + "=" + this.p;
    }
}
