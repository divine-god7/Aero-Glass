package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fj4 implements Set, yc2 {
    public final uj4 o;
    public final /* synthetic */ byte p;

    public fj4(uj4 uj4Var, byte b) {
        this.p = b;
        this.o = uj4Var;
    }

    private final boolean b(Collection collection) {
        vo3 vo3Var;
        int i;
        xi4 h;
        boolean a;
        Set Q0 = v70.Q0(collection);
        uj4 uj4Var = this.o;
        boolean z = false;
        do {
            synchronized (tf6.a) {
                tj4 tj4Var = (tj4) ej4.f(uj4Var.o);
                vo3Var = tj4Var.c;
                i = tj4Var.d;
            }
            vo3Var.getClass();
            zo3 f = vo3Var.f();
            Iterator it = uj4Var.p.iterator();
            while (((pn4) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((pn4) it).next();
                if (!Q0.contains(entry.getKey())) {
                    f.remove(entry.getKey());
                    z = true;
                }
            }
            vo3 f2 = f.f();
            if (x92.j(f2, vo3Var)) {
                break;
            }
            tj4 tj4Var2 = uj4Var.o;
            synchronized (ej4.c) {
                h = ej4.h();
                a = uj4.a((tj4) ej4.w(tj4Var2, uj4Var, h), i, f2);
            }
            ej4.l(h, uj4Var);
        } while (!a);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.p) {
            case u42.s /* 0 */:
                tf6.c();
                throw null;
            case 1:
                tf6.c();
                throw null;
            default:
                tf6.c();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.p) {
            case u42.s /* 0 */:
                tf6.c();
                throw null;
            case 1:
                tf6.c();
                throw null;
            default:
                tf6.c();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.o.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.p;
        uj4 uj4Var = this.o;
        switch (b) {
            case u42.s /* 0 */:
                if (!(obj instanceof Map.Entry) || ((obj instanceof uc2) && !(obj instanceof wc2))) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return x92.j(uj4Var.get(entry.getKey()), entry.getValue());
            case 1:
                return uj4Var.containsKey(obj);
            default:
                return uj4Var.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.p;
        uj4 uj4Var = this.o;
        switch (b) {
            case u42.s /* 0 */:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            break;
                        }
                    }
                }
                break;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!uj4Var.containsKey(it2.next())) {
                            break;
                        }
                    }
                }
                break;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!uj4Var.containsValue(it3.next())) {
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.o.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.p;
        uj4 uj4Var = this.o;
        switch (b) {
            case u42.s /* 0 */:
                return new pn4(uj4Var, ((w52) uj4Var.c().c.a()).iterator(), (byte) 0);
            case 1:
                return new pn4(uj4Var, ((w52) uj4Var.c().c.a()).iterator(), (byte) 1);
            default:
                return new pn4(uj4Var, ((w52) uj4Var.c().c.a()).iterator(), (byte) 2);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        Object obj2;
        byte b = this.p;
        uj4 uj4Var = this.o;
        switch (b) {
            case u42.s /* 0 */:
                if (obj instanceof Map.Entry) {
                    if ((!(obj instanceof uc2) || (obj instanceof wc2)) && uj4Var.remove(((Map.Entry) obj).getKey()) != null) {
                        break;
                    }
                }
                break;
            case 1:
                if (uj4Var.remove(obj) != null) {
                    break;
                }
                break;
            default:
                Iterator it = uj4Var.p.iterator();
                while (true) {
                    if (((pn4) it).hasNext()) {
                        obj2 = ((pn4) it).next();
                        if (x92.j(((Map.Entry) obj2).getValue(), obj)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                Map.Entry entry = (Map.Entry) obj2;
                if (entry != null) {
                    uj4Var.remove(entry.getKey());
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        vo3 vo3Var;
        int i;
        xi4 h;
        boolean a;
        boolean z = false;
        switch (this.p) {
            case u42.s /* 0 */:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.o.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                    break;
                }
                break;
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.o.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                    break;
                }
                break;
            default:
                Set Q0 = v70.Q0(collection);
                uj4 uj4Var = this.o;
                do {
                    synchronized (tf6.a) {
                        tj4 tj4Var = (tj4) ej4.f(uj4Var.o);
                        vo3Var = tj4Var.c;
                        i = tj4Var.d;
                    }
                    vo3Var.getClass();
                    zo3 f = vo3Var.f();
                    Iterator it3 = uj4Var.p.iterator();
                    while (((pn4) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((pn4) it3).next();
                        if (Q0.contains(entry.getValue())) {
                            f.remove(entry.getKey());
                            z = true;
                        }
                    }
                    vo3 f2 = f.f();
                    if (!x92.j(f2, vo3Var)) {
                        tj4 tj4Var2 = uj4Var.o;
                        synchronized (ej4.c) {
                            h = ej4.h();
                            a = uj4.a((tj4) ej4.w(tj4Var2, uj4Var, h), i, f2);
                        }
                        ej4.l(h, uj4Var);
                    }
                    return z;
                } while (!a);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        vo3 vo3Var;
        int i;
        xi4 h;
        boolean a;
        vo3 vo3Var2;
        int i2;
        xi4 h2;
        boolean a2;
        boolean z = false;
        switch (this.p) {
            case u42.s /* 0 */:
                Collection<Map.Entry> collection2 = collection;
                int Y = v23.Y(w70.s(collection2, 10));
                if (Y < 16) {
                    Y = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(Y);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                uj4 uj4Var = this.o;
                do {
                    synchronized (tf6.a) {
                        tj4 tj4Var = (tj4) ej4.f(uj4Var.o);
                        vo3Var = tj4Var.c;
                        i = tj4Var.d;
                    }
                    vo3Var.getClass();
                    zo3 f = vo3Var.f();
                    Iterator it = uj4Var.p.iterator();
                    while (((pn4) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((pn4) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !x92.j(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            f.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    vo3 f2 = f.f();
                    if (!x92.j(f2, vo3Var)) {
                        tj4 tj4Var2 = uj4Var.o;
                        synchronized (ej4.c) {
                            h = ej4.h();
                            a = uj4.a((tj4) ej4.w(tj4Var2, uj4Var, h), i, f2);
                        }
                        ej4.l(h, uj4Var);
                    }
                    return z;
                } while (!a);
                return z;
            case 1:
                return b(collection);
            default:
                Set Q0 = v70.Q0(collection);
                uj4 uj4Var2 = this.o;
                do {
                    synchronized (tf6.a) {
                        tj4 tj4Var3 = (tj4) ej4.f(uj4Var2.o);
                        vo3Var2 = tj4Var3.c;
                        i2 = tj4Var3.d;
                    }
                    vo3Var2.getClass();
                    zo3 f3 = vo3Var2.f();
                    Iterator it2 = uj4Var2.p.iterator();
                    while (((pn4) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((pn4) it2).next();
                        if (!Q0.contains(entry3.getValue())) {
                            f3.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    vo3 f4 = f3.f();
                    if (!x92.j(f4, vo3Var2)) {
                        tj4 tj4Var4 = uj4Var2.o;
                        synchronized (ej4.c) {
                            h2 = ej4.h();
                            a2 = uj4.a((tj4) ej4.w(tj4Var4, uj4Var2, h2), i2, f4);
                        }
                        ej4.l(h2, uj4Var2);
                    }
                    return z;
                } while (!a2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.o.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return or4.h0(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return or4.i0(this, objArr);
    }
}
