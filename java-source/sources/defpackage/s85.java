package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s85 {
    public final c23 a;
    public final Executor b;
    public final bg1 c;
    public final bg1 d;
    public final uj4 e;
    public final qm3 f;
    public final tm3 g;
    public final tm3 h;
    public final tm3 i;
    public final tm3 j;
    public volatile boolean k;
    public zm4 l;
    public final LinkedHashSet m;
    public final LinkedHashSet n;
    public final LinkedHashSet o;
    public final ConcurrentHashMap p;
    public ob1 q;
    public boolean r;
    public gc s;

    public s85(c23 c23Var, bg1 bg1Var) {
        Executor b = t85.b();
        gv4 gv4Var = new gv4((byte) 21);
        this.a = c23Var;
        this.b = b;
        this.c = gv4Var;
        this.d = bg1Var;
        this.e = new uj4();
        this.f = new qm3(0);
        Boolean bool = Boolean.FALSE;
        this.g = ux5.x(bool);
        this.h = ux5.x(w70.Q(b95.o));
        this.i = ux5.x(bool);
        this.j = ux5.x(bool);
        this.m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.o = new LinkedHashSet();
        this.p = new ConcurrentHashMap();
    }

    public static q85 m(c23 c23Var, b95 b95Var) {
        int i;
        int i2;
        int i3;
        try {
            i = c23Var.r(mg6.a(b95Var));
        } catch (RuntimeException unused) {
            i = 0;
        }
        if (i <= 0) {
            return null;
        }
        try {
            i2 = c23Var.s(mg6.a(b95Var));
        } catch (RuntimeException unused2) {
            i2 = 0;
        }
        int y = b33.y(i2, 0, i);
        if (y >= i) {
            return null;
        }
        try {
            i3 = c23Var.G(mg6.a(b95Var));
        } catch (RuntimeException unused3) {
            i3 = -1;
        }
        if (i3 < 0) {
            return null;
        }
        return new q85(b33.y(i3, 0, i), y, i);
    }

    public final void a(c23 c23Var) {
        this.h.setValue(c23Var.m());
        for (Map.Entry entry : ((LinkedHashMap) c23Var.l()).entrySet()) {
            b95 b95Var = (b95) entry.getKey();
            float floatValue = ((Number) entry.getValue()).floatValue();
            if (!this.n.contains(b95Var)) {
                this.e.put(b95Var, Float.valueOf(floatValue));
            }
        }
        if (c23Var.m().size() < 2) {
            c(w85.r);
        }
    }

    public final void b(zf1 zf1Var) {
        try {
            this.b.execute(new u9(zf1Var, (byte) 7));
        } catch (RuntimeException unused) {
        }
    }

    public final void c(w85 w85Var) {
        if (e()) {
            this.j.setValue(Boolean.FALSE);
            this.n.clear();
            this.d.k(new y85(w85Var));
        }
    }

    public final void d(int i, ai0 ai0Var) {
        int i2;
        ai0Var.getClass();
        if (i == 24) {
            i2 = 1;
        } else if (i != 25) {
            return;
        } else {
            i2 = -1;
        }
        c23 c23Var = this.a;
        if (c23Var == null) {
            return;
        }
        b(new oq1((Object) this, (Object) c23Var, i2, (byte) 5));
        zm4 zm4Var = this.l;
        ne0 ne0Var = null;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.g.setValue(Boolean.TRUE);
        this.l = kp0.M(ai0Var, null, new r85(this, i, ne0Var, (byte) 0), 3);
    }

    public final boolean e() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    public final List f() {
        return (List) this.h.getValue();
    }

    public final float g(b95 b95Var) {
        Float f = (Float) this.e.get(b95Var);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    public final void h(zf1 zf1Var) {
        this.c.k(new u9(zf1Var, (byte) 6));
    }

    public final void i() {
        if (e() || f().size() < 2) {
            return;
        }
        this.j.setValue(Boolean.TRUE);
        this.o.clear();
        this.d.k(z85.a);
        c23 c23Var = this.a;
        if (c23Var == null) {
            return;
        }
        b(new o85(this, c23Var, (byte) 0));
    }

    public final boolean j(c23 c23Var) {
        int i;
        try {
            i = c23Var.t();
        } catch (RuntimeException unused) {
            i = 0;
        }
        boolean z = i == 2 || i == 3;
        this.k = z;
        if (z) {
            h(new ox1(this, (byte) 2));
        }
        return z;
    }

    public final c23 k(c23 c23Var) {
        boolean z;
        boolean z2;
        ob1 ob1Var = this.q;
        boolean z3 = false;
        if (ob1Var == null) {
            try {
                z = c23Var.j();
            } catch (RuntimeException unused) {
                z = true;
            }
            try {
                z2 = c23Var.F();
            } catch (RuntimeException unused2) {
                z2 = false;
            }
            ob1 ob1Var2 = new ob1(z, z2);
            this.q = ob1Var2;
            ob1Var = ob1Var2;
        }
        x41 a = b95.a();
        ArrayList arrayList = new ArrayList();
        a.getClass();
        i0 i0Var = new i0(a);
        while (i0Var.hasNext()) {
            b95 b95Var = (b95) i0Var.next();
            q85 m = m(c23Var, b95Var);
            dm3 dm3Var = m != null ? new dm3(b95Var, m) : null;
            if (dm3Var != null) {
                arrayList.add(dm3Var);
            }
        }
        Map b0 = v23.b0(arrayList);
        if (!this.r) {
            q85 q85Var = (q85) b0.get(b95.p);
            q85 q85Var2 = (q85) b0.get(b95.q);
            if (q85Var != null && q85Var2 != null && mg6.b(q85Var.b(), q85Var.a(), q85Var2.b(), q85Var2.a())) {
                z3 = true;
            }
            this.r = z3;
        }
        List c = mg6.c(ob1Var.a(), ob1Var.b(), this.r, b0.keySet());
        LinkedHashMap linkedHashMap = new LinkedHashMap(v23.Y(b0.size()));
        Iterator it = b0.entrySet().iterator();
        while (it.hasNext()) {
            linkedHashMap.put(((Map.Entry) it.next()).getKey(), Float.valueOf(((q85) r1.getValue()).b() / ((q85) r1.getValue()).a()));
        }
        return new c23(c, linkedHashMap);
    }

    public final void l(float f, b95 b95Var) {
        c23 c23Var = this.a;
        if (c23Var == null) {
            return;
        }
        float x = b33.x(f, 0.0f, 1.0f);
        if (!this.m.contains(b95Var)) {
            this.e.put(b95Var, Float.valueOf(x));
        }
        if (e() && this.o.add(b95Var)) {
            this.d.k(new x85(b95Var));
        }
        if (this.p.put(b95Var, Float.valueOf(x)) != null) {
            return;
        }
        b(new sf3(this, b95Var, c23Var, (byte) 8));
    }
}
