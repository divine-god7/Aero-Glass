package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cp3 extends s0 {
    public final /* synthetic */ byte o;
    public final r0 p;

    public /* synthetic */ cp3(r0 r0Var, byte b) {
        this.o = b;
        this.p = r0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.s0
    public final int b() {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((yo3) r0Var).u;
            default:
                return ((tp3) r0Var).r.c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((yo3) r0Var).clear();
                break;
            default:
                ((tp3) r0Var).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return w47.a((yo3) r0Var, entry);
            default:
                return w47.a((tp3) r0Var, entry);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new ep3((yo3) r0Var);
            default:
                return new up3((tp3) r0Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        byte b = this.o;
        r0 r0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((yo3) r0Var).remove(entry.getKey(), entry.getValue());
            default:
                return ((tp3) r0Var).remove(entry.getKey(), entry.getValue());
        }
    }
}
