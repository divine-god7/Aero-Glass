package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vp implements Iterator, Map.Entry {
    public int o;
    public int p = -1;
    public boolean q;
    public final /* synthetic */ xp r;

    public vp(xp xpVar) {
        this.r = xpVar;
        this.o = xpVar.q - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.q) {
            kp.w("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.p;
            xp xpVar = this.r;
            if (x92.j(key, xpVar.e(i)) && x92.j(entry.getValue(), xpVar.h(this.p))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.q) {
            return this.r.e(this.p);
        }
        kp.w("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.q) {
            return this.r.h(this.p);
        }
        kp.w("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.p < this.o;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.q) {
            kp.w("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.p;
        xp xpVar = this.r;
        Object e = xpVar.e(i);
        Object h = xpVar.h(this.p);
        return (e == null ? 0 : e.hashCode()) ^ (h != null ? h.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            kp.u();
            return null;
        }
        this.p++;
        this.q = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.q) {
            throw new IllegalStateException();
        }
        this.r.f(this.p);
        this.p--;
        this.o--;
        this.q = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.q) {
            return this.r.g(this.p, obj);
        }
        kp.w("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
