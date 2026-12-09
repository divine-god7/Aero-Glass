package defpackage;

import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lz5 implements Map, Serializable {
    public final /* synthetic */ byte o;
    public final transient Object[] p;
    public transient AbstractCollection q;
    public transient AbstractCollection r;
    public transient AbstractCollection s;

    public /* synthetic */ lz5(Object[] objArr, byte b) {
        this.o = b;
        this.p = objArr;
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (get(obj) != null) {
                }
                break;
            default:
                if (get(obj) != null) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                iz5 iz5Var = (iz5) this.s;
                if (iz5Var == null) {
                    iz5Var = new iz5(1, this.p);
                    this.s = iz5Var;
                }
                return iz5Var.contains(obj);
            default:
                e77 e77Var = (e77) this.s;
                if (e77Var == null) {
                    e77Var = new e77(1, this.p);
                    this.s = e77Var;
                }
                return e77Var.contains(obj);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Serializable, java.lang.Object[]] */
    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.o) {
            case u42.s /* 0 */:
                fz5 fz5Var = (fz5) this.q;
                if (fz5Var != null) {
                    return fz5Var;
                }
                fz5 fz5Var2 = new fz5(this, this.p, (byte) 0);
                this.q = fz5Var2;
                return fz5Var2;
            default:
                s67 s67Var = (s67) this.q;
                if (s67Var != null) {
                    return s67Var;
                }
                s67 s67Var2 = new s67(this, this.p, (byte) 0);
                this.q = s67Var2;
                return s67Var2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (this != obj) {
                    if (obj instanceof Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                if (this != obj) {
                    if (obj instanceof Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return entrySet().equals(((Map) obj).entrySet());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:9:? A[RETURN, SYNTHETIC] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r5) {
        /*
            r4 = this;
            byte r0 = r4.o
            r1 = 0
            java.lang.Object[] r4 = r4.p
            r2 = 0
            r3 = 1
            switch(r0) {
                case 0: goto L23;
                default: goto La;
            }
        La:
            if (r5 != 0) goto Le
        Lc:
            r4 = r2
            goto L1e
        Le:
            r0 = r4[r1]
            r0.getClass()
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto Lc
            r4 = r4[r3]
            r4.getClass()
        L1e:
            if (r4 != 0) goto L21
            goto L22
        L21:
            r2 = r4
        L22:
            return r2
        L23:
            if (r5 != 0) goto L27
        L25:
            r4 = r2
            goto L37
        L27:
            r0 = r4[r1]
            r0.getClass()
            boolean r5 = r0.equals(r5)
            if (r5 == 0) goto L25
            r4 = r4[r3]
            r4.getClass()
        L37:
            if (r4 != 0) goto L3a
            goto L3b
        L3a:
            r2 = r4
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lz5.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.o) {
            case u42.s /* 0 */:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            default:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
        }
    }

    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.Serializable, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Serializable, java.lang.Object[]] */
    @Override // java.util.Map
    public final int hashCode() {
        switch (this.o) {
            case u42.s /* 0 */:
                fz5 fz5Var = (fz5) this.q;
                if (fz5Var == null) {
                    fz5Var = new fz5(this, this.p, (byte) 0);
                    this.q = fz5Var;
                }
                Iterator it = fz5Var.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            default:
                s67 s67Var = (s67) this.q;
                if (s67Var == null) {
                    s67Var = new s67(this, this.p, (byte) 0);
                    this.q = s67Var;
                }
                Iterator it2 = s67Var.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.o) {
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.o) {
            case u42.s /* 0 */:
                fz5 fz5Var = (fz5) this.r;
                if (fz5Var != null) {
                    return fz5Var;
                }
                fz5 fz5Var2 = new fz5(this, new iz5(0, this.p), (byte) 1);
                this.r = fz5Var2;
                return fz5Var2;
            default:
                s67 s67Var = (s67) this.r;
                if (s67Var != null) {
                    return s67Var;
                }
                s67 s67Var2 = new s67(this, new e77(0, this.p), (byte) 1);
                this.r = s67Var2;
                return s67Var2;
        }
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final int size() {
        switch (this.o) {
        }
        return 1;
    }

    public final String toString() {
        boolean z = true;
        switch (this.o) {
            case u42.s /* 0 */:
                StringBuilder sb = new StringBuilder((int) Math.min(8L, 1073741824L));
                sb.append('{');
                Iterator it = ((fz5) entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            default:
                StringBuilder sb2 = new StringBuilder((int) Math.min(8L, 1073741824L));
                sb2.append('{');
                Iterator it2 = ((s67) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.o) {
            case u42.s /* 0 */:
                iz5 iz5Var = (iz5) this.s;
                if (iz5Var != null) {
                    return iz5Var;
                }
                iz5 iz5Var2 = new iz5(1, this.p);
                this.s = iz5Var2;
                return iz5Var2;
            default:
                e77 e77Var = (e77) this.s;
                if (e77Var != null) {
                    return e77Var;
                }
                e77 e77Var2 = new e77(1, this.p);
                this.s = e77Var2;
                return e77Var2;
        }
    }
}
