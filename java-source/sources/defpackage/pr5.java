package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pr5 extends AbstractSet {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zv5 p;

    public /* synthetic */ pr5(zv5 zv5Var, byte b) {
        this.o = b;
        this.p = zv5Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.o;
        zv5 zv5Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zv5Var.clear();
                break;
            default:
                zv5Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.o;
        zv5 zv5Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map a = zv5Var.a();
                if (a != null) {
                    return a.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int e = zv5Var.e(entry.getKey());
                    if (e != -1) {
                        Object[] objArr = zv5Var.r;
                        objArr.getClass();
                        if (er6.b(objArr[e], entry.getValue())) {
                            return true;
                        }
                    }
                }
                return false;
            default:
                return zv5Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.o;
        zv5 zv5Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map a = zv5Var.a();
                return a != null ? a.entrySet().iterator() : new ip5(zv5Var, (byte) 1);
            default:
                Map a2 = zv5Var.a();
                return a2 != null ? a2.keySet().iterator() : new ip5(zv5Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.o;
        zv5 zv5Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Map a = zv5Var.a();
                if (a == null) {
                    if (obj instanceof Map.Entry) {
                        Map.Entry entry = (Map.Entry) obj;
                        if (!zv5Var.c()) {
                            int d = zv5Var.d();
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            Object obj2 = zv5Var.o;
                            obj2.getClass();
                            int[] iArr = zv5Var.p;
                            iArr.getClass();
                            Object[] objArr = zv5Var.q;
                            objArr.getClass();
                            Object[] objArr2 = zv5Var.r;
                            objArr2.getClass();
                            int d2 = eq6.d(key, value, d, obj2, iArr, objArr, objArr2);
                            if (d2 != -1) {
                                zv5Var.b(d2, d);
                                zv5Var.t--;
                                zv5Var.s += 32;
                                break;
                            }
                        }
                    }
                    break;
                } else {
                    break;
                }
            default:
                Map a2 = zv5Var.a();
                if (a2 == null) {
                    if (zv5Var.g(obj) == zv5.x) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        byte b = this.o;
        zv5 zv5Var = this.p;
        switch (b) {
        }
        return zv5Var.size();
    }
}
