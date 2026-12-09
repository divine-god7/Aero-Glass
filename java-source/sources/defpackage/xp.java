package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xp extends gh4 implements Map {
    public sp r;
    public up s;
    public wp t;

    @Override // java.util.Map
    public final Set entrySet() {
        sp spVar = this.r;
        if (spVar != null) {
            return spVar;
        }
        sp spVar2 = new sp(this, (byte) 0);
        this.r = spVar2;
        return spVar2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i = this.q;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i != this.q;
    }

    @Override // java.util.Map
    public final Set keySet() {
        up upVar = this.s;
        if (upVar != null) {
            return upVar;
        }
        up upVar2 = new up(this);
        this.s = upVar2;
        return upVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.q;
        int i = this.q;
        int[] iArr = this.o;
        if (iArr.length < size) {
            this.o = Arrays.copyOf(iArr, size);
            this.p = Arrays.copyOf(this.p, size * 2);
        }
        if (this.q != i) {
            kp.d();
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        wp wpVar = this.t;
        if (wpVar != null) {
            return wpVar;
        }
        wp wpVar2 = new wp(this);
        this.t = wpVar2;
        return wpVar2;
    }
}
