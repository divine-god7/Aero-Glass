package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p13 implements Map.Entry, wc2 {
    public final s13 o;
    public final int p;
    public final int q;

    public p13(s13 s13Var, int i) {
        this.o = s13Var;
        this.p = i;
        this.q = s13Var.v;
    }

    public final void a() {
        if (this.o.v != this.q) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return x92.j(entry.getKey(), getKey()) && x92.j(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.o.o[this.p];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.o.p;
        objArr.getClass();
        return objArr[this.p];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        s13 s13Var = this.o;
        s13Var.c();
        Object[] objArr = s13Var.p;
        if (objArr == null) {
            int length = s13Var.o.length;
            if (length < 0) {
                kp.q("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            s13Var.p = objArr;
        }
        int i = this.p;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
