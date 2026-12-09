package defpackage;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hq5 extends AbstractSet {
    public final int o;
    public final /* synthetic */ iq5 p;

    public hq5(iq5 iq5Var, int i) {
        this.p = iq5Var;
        this.o = i;
    }

    public final int b() {
        int i = this.o;
        if (i == -1) {
            return 0;
        }
        return this.p.p[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.p.o, b(), d(), obj, this.o == -1 ? iq5.t : jq5.b) >= 0;
    }

    public final int d() {
        return this.p.p[this.o + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new dp5(this, (byte) 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return d() - b();
    }
}
