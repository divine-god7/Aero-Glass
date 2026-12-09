package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class w13 implements Map.Entry, uc2 {
    public final /* synthetic */ byte o;
    public final Object p;
    public final Object q;

    public /* synthetic */ w13(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && x92.j(entry.getKey(), this.p) && x92.j(entry.getValue(), getValue());
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.o) {
        }
        return this.p;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        switch (this.o) {
        }
        return this.q;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.o) {
            case u42.s /* 0 */:
                Object obj = this.p;
                int hashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return hashCode ^ (value != null ? value.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        switch (this.o) {
            case u42.s /* 0 */:
                StringBuilder sb = new StringBuilder();
                sb.append(this.p);
                sb.append('=');
                sb.append(getValue());
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
