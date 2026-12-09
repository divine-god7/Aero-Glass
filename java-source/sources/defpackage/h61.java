package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h61 implements Map.Entry, uc2 {
    public final Object o;
    public final dr2 p;
    public h61 q;
    public h61 r;
    public boolean s;

    public h61(Object obj, dr2 dr2Var) {
        this.o = obj;
        this.p = dr2Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h61) {
            h61 h61Var = (h61) obj;
            return this.o.equals(h61Var.o) && this.p == h61Var.p;
        }
        return false;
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
        return this.p.hashCode() + (this.o.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.o + ", value=" + this.p + ")";
    }
}
