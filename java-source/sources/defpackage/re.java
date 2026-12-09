package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class re {
    public final n35 a;
    public final Object b;
    public final gg c;
    public final tm3 d;
    public final tm3 e;
    public final j93 f;
    public final lg g;
    public final lg h;
    public lg i;
    public lg j;

    public re(Object obj, n35 n35Var, Object obj2) {
        this.a = n35Var;
        this.b = obj2;
        gg ggVar = new gg(n35Var, obj, null, 60);
        this.c = ggVar;
        this.d = ux5.x(Boolean.FALSE);
        this.e = ux5.x(obj);
        this.f = new j93();
        new lm4(obj2);
        lg lgVar = ggVar.q;
        boolean z = lgVar instanceof hg;
        lg lgVar2 = z ? u42.e : lgVar instanceof ig ? u42.f : lgVar instanceof jg ? u42.g : u42.h;
        this.g = lgVar2;
        lg lgVar3 = z ? u42.a : lgVar instanceof ig ? u42.b : lgVar instanceof jg ? u42.c : u42.d;
        this.h = lgVar3;
        this.i = lgVar2;
        this.j = lgVar3;
    }

    public static Object a(re reVar, Object obj, fg fgVar, Object obj2, bg1 bg1Var, ne0 ne0Var, int i) {
        if ((i & 4) != 0) {
            obj2 = reVar.a.b.k(reVar.c.q);
        }
        Object obj3 = obj2;
        if ((i & 8) != 0) {
            bg1Var = null;
        }
        bg1 bg1Var2 = bg1Var;
        return j93.a(reVar.f, new oe(reVar, obj3, bn6.a(fgVar, reVar.a, reVar.d(), obj, obj3), reVar.c.r, bg1Var2, null), ne0Var);
    }

    public final Object b(Object obj) {
        if (!x92.j(this.i, this.g) || !x92.j(this.j, this.h)) {
            n35 n35Var = this.a;
            lg lgVar = (lg) n35Var.a.k(obj);
            int b = lgVar.b();
            boolean z = false;
            for (int i = 0; i < b; i++) {
                if (lgVar.a(i) < this.i.a(i) || lgVar.a(i) > this.j.a(i)) {
                    lgVar.e(b33.x(lgVar.a(i), this.i.a(i), this.j.a(i)), i);
                    z = true;
                }
            }
            if (z) {
                return n35Var.b.k(lgVar);
            }
        }
        return obj;
    }

    public final void c() {
        gg ggVar = this.c;
        ggVar.q.d();
        ggVar.r = Long.MIN_VALUE;
        this.d.setValue(Boolean.FALSE);
    }

    public final Object d() {
        return this.c.p.getValue();
    }

    public final Object e(ne0 ne0Var, Object obj) {
        Object a = j93.a(this.f, new pe(this, obj, null), ne0Var);
        return a == bi0.o ? a : t45.a;
    }

    public final void f(Float f, Float f2) {
        lg lgVar;
        lg lgVar2;
        n35 n35Var = this.a;
        if (f == null || (lgVar = (lg) n35Var.a.k(f)) == null) {
            lgVar = this.g;
        }
        if (f2 == null || (lgVar2 = (lg) n35Var.a.k(f2)) == null) {
            lgVar2 = this.h;
        }
        int b = lgVar.b();
        for (int i = 0; i < b; i++) {
            if (lgVar.a(i) > lgVar2.a(i)) {
                eu3.b("Lower bound must be no greater than upper bound on *all* dimensions. The provided lower bound: " + lgVar + " is greater than upper bound " + lgVar2 + " on index " + i);
            }
        }
        this.i = lgVar;
        this.j = lgVar2;
        if (((Boolean) this.d.getValue()).booleanValue()) {
            return;
        }
        Object b2 = b(d());
        if (x92.j(b2, d())) {
            return;
        }
        this.c.p.setValue(b2);
    }

    public /* synthetic */ re(Object obj, n35 n35Var, Object obj2, int i) {
        this(obj, n35Var, (i & 4) != 0 ? null : obj2);
    }
}
