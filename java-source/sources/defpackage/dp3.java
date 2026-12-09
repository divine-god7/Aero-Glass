package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dp3 extends s0 {
    public final /* synthetic */ byte o;
    public final zo3 p;

    public /* synthetic */ dp3(zo3 zo3Var, byte b) {
        this.o = b;
        this.p = zo3Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.s0
    public final int b() {
        byte b = this.o;
        zo3 zo3Var = this.p;
        switch (b) {
        }
        return zo3Var.t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.o;
        zo3 zo3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zo3Var.clear();
                break;
            default:
                zo3Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    zo3 zo3Var = this.p;
                    Object obj2 = zo3Var.get(key);
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && zo3Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.p.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        zo3 zo3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new ep3(zo3Var);
            default:
                t25[] t25VarArr = new t25[8];
                for (int i = 0; i < 8; i++) {
                    t25VarArr[i] = new w25((byte) 0);
                }
                return new hp3(zo3Var, t25VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.p.remove(entry.getKey(), entry.getValue());
            default:
                zo3 zo3Var = this.p;
                if (!zo3Var.containsKey(obj)) {
                    return false;
                }
                zo3Var.remove(obj);
                return true;
        }
    }
}
