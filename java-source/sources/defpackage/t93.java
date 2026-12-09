package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t93 {
    public final kn4 a = o35.f(u93.l);
    public final kn4 b;
    public final ay3 c;
    public final rp d;
    public final rp e;
    public q93 f;
    public int g;
    public s93 h;
    public final LinkedHashSet i;
    public final LinkedHashSet j;
    public final LinkedHashSet k;
    public boolean l;
    public boolean m;
    public boolean n;

    public t93() {
        kn4 f = o35.f(new r93());
        this.b = f;
        this.c = or4.e(f);
        this.d = new rp();
        this.e = new rp();
        this.i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
    }

    public final void a(y8 y8Var, s93 s93Var, int i) {
        y8Var.getClass();
        if (s93Var.a == null) {
            (i != 0 ? i != 1 ? this.i : this.j : this.k).add(s93Var);
            s93Var.a = y8Var;
            ((r93) this.c.o.getValue()).getClass();
            s93Var.b(i != 0 ? i != 1 ? this.n : this.l : this.m);
            return;
        }
        StringBuilder sb = new StringBuilder("Input '");
        sb.append(s93Var);
        y8 y8Var2 = s93Var.a;
        sb.append("' is already added to dispatcher ");
        sb.append(y8Var2);
        sb.append('.');
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final void b() {
        boolean z;
        boolean z2;
        r93 r93Var;
        rp rpVar = this.d;
        if (!rpVar.isEmpty()) {
            Iterator it = rpVar.iterator();
            while (it.hasNext()) {
                if (((q93) it.next()).b) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        rp rpVar2 = this.e;
        if (!rpVar2.isEmpty()) {
            Iterator it2 = rpVar2.iterator();
            while (it2.hasNext()) {
                if (((q93) it2.next()).b) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        boolean z3 = z || z2;
        boolean z4 = this.m != z;
        boolean z5 = this.l != z2;
        boolean z6 = this.n != z3;
        LinkedHashSet linkedHashSet = this.k;
        if (z4) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((s93) it3.next()).b(z);
            }
        }
        LinkedHashSet linkedHashSet2 = this.j;
        if (z5) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((s93) it4.next()).b(z2);
            }
        }
        LinkedHashSet linkedHashSet3 = this.i;
        if (z6) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((s93) it5.next()).b(z3);
            }
        }
        this.m = z;
        this.l = z2;
        this.n = z3;
        q93 q93Var = this.f;
        if (q93Var == null) {
            q93Var = c(0);
        }
        q93 q93Var2 = this.f;
        if (q93Var2 == null) {
            q93Var2 = c(0);
        }
        if (x92.j(q93Var2, q93Var)) {
            if (q93Var2 == null) {
                r93Var = new r93();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = rpVar.iterator();
                while (it6.hasNext()) {
                    boolean z7 = ((q93) it6.next()).b;
                }
                Iterator<E> it7 = rpVar2.iterator();
                while (it7.hasNext()) {
                    boolean z8 = ((q93) it7.next()).b;
                }
                e44 e44Var = q93Var2.a;
                ws2 x = w70.x();
                a80.k0(x, arrayList);
                x.add(e44Var);
                a80.k0(x, s31.o);
                r93Var = new r93(arrayList.size(), w70.q(x));
            }
            kn4 kn4Var = this.b;
            if (x92.j((r93) kn4Var.getValue(), r93Var)) {
                return;
            }
            kn4Var.k(null, r93Var);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((s93) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((s93) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((s93) it10.next()).getClass();
            }
        }
    }

    public final q93 c(int i) {
        Object obj;
        Object obj2;
        rp rpVar = this.e;
        rp rpVar2 = this.d;
        Object obj3 = null;
        if (i == -1) {
            Iterator it = rpVar2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((q93) obj).b) {
                    break;
                }
            }
            q93 q93Var = (q93) obj;
            if (q93Var != null) {
                return q93Var;
            }
            Iterator it2 = rpVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((q93) next).b) {
                    obj3 = next;
                    break;
                }
            }
            return (q93) obj3;
        }
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i + "'.").toString());
            }
            Iterator it3 = rpVar2.iterator();
            while (it3.hasNext()) {
                ((q93) it3.next()).getClass();
            }
            Iterator it4 = rpVar.iterator();
            while (it4.hasNext()) {
                ((q93) it4.next()).getClass();
            }
            return null;
        }
        Iterator it5 = rpVar2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it5.next();
            if (((q93) obj2).b) {
                break;
            }
        }
        q93 q93Var2 = (q93) obj2;
        if (q93Var2 != null) {
            return q93Var2;
        }
        Iterator it6 = rpVar.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next2 = it6.next();
            if (((q93) next2).b) {
                obj3 = next2;
                break;
            }
        }
        return (q93) obj3;
    }
}
