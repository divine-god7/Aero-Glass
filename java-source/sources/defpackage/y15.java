package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y15 implements hn4 {
    public final /* synthetic */ a25 A;
    public final n35 o;
    public final tm3 p;
    public final tm3 q;
    public final tm3 r;
    public final tm3 s;
    public final pm3 t;
    public boolean u;
    public final tm3 v;
    public lg w;
    public final rm3 x;
    public boolean y;
    public final lm4 z;

    public y15(a25 a25Var, Object obj, lg lgVar, n35 n35Var) {
        this.A = a25Var;
        this.o = n35Var;
        tm3 x = ux5.x(obj);
        this.p = x;
        Object obj2 = null;
        this.q = ux5.x(or4.c0(0.0f, 0.0f, null, 7));
        this.r = ux5.x(new hs4(d(), n35Var, obj, x.getValue(), lgVar));
        this.s = ux5.x(Boolean.TRUE);
        this.t = new pm3(-1.0f);
        this.v = ux5.x(obj);
        this.w = lgVar;
        this.x = new rm3(b().c());
        Float f = (Float) m85.a.get(n35Var);
        if (f != null) {
            float floatValue = f.floatValue();
            lg lgVar2 = (lg) n35Var.a.k(obj);
            int b = lgVar2.b();
            for (int i = 0; i < b; i++) {
                lgVar2.e(floatValue, i);
            }
            obj2 = this.o.b.k(lgVar2);
        }
        this.z = or4.c0(0.0f, 0.0f, obj2, 3);
    }

    public final hs4 b() {
        return (hs4) this.r.getValue();
    }

    public final j81 d() {
        return (j81) this.q.getValue();
    }

    public final long e() {
        return this.x.h();
    }

    public final boolean f() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    public final void g(boolean z, long j) {
        if (z) {
            j = b().c();
        }
        j(b().b(j));
        this.w = b().f(j);
        if (b().g(j)) {
            this.s.setValue(Boolean.TRUE);
        }
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        return this.v.getValue();
    }

    public final void h() {
        this.t.i(-2.0f);
    }

    public final void i() {
        if (this.t.h() == -1.0f) {
            this.y = true;
            if (x92.j(b().c, b().d)) {
                j(b().c);
            } else {
                j(b().b(0L));
                this.w = b().f(0L);
            }
        }
    }

    public final void j(Object obj) {
        this.v.setValue(obj);
    }

    public final void k(Object obj, boolean z) {
        tm3 tm3Var = this.p;
        boolean j = x92.j(null, tm3Var.getValue());
        rm3 rm3Var = this.x;
        tm3 tm3Var2 = this.r;
        n35 n35Var = this.o;
        if (j) {
            tm3Var2.setValue(new hs4(this.z, n35Var, obj, obj, this.w.c()));
            this.u = true;
            rm3Var.i(b().c());
            return;
        }
        j81 d = (!z || this.y) ? d() : d() instanceof lm4 ? d() : this.z;
        a25 a25Var = this.A;
        long e = a25Var.e();
        tm3 tm3Var3 = a25Var.i;
        tm3Var2.setValue(new hs4(e <= 0 ? d : new an4(d, a25Var.e()), n35Var, obj, tm3Var.getValue(), this.w));
        rm3Var.i(b().c());
        this.u = false;
        tm3Var3.setValue(Boolean.TRUE);
        if (a25Var.g()) {
            sj4 sj4Var = a25Var.j;
            int size = sj4Var.size();
            for (int i = 0; i < size; i++) {
                y15 y15Var = (y15) sj4Var.get(i);
                y15Var.e();
                y15Var.i();
            }
            tm3Var3.setValue(Boolean.FALSE);
        }
    }

    public final void l(Object obj, Object obj2, j81 j81Var) {
        this.p.setValue(obj2);
        this.q.setValue(j81Var);
        if (x92.j(b().d, obj) && x92.j(b().c, obj2)) {
            return;
        }
        k(obj, false);
    }

    public final void m(Object obj, j81 j81Var, Object obj2, lg lgVar) {
        if (this.u && x92.j(obj, null)) {
            return;
        }
        tm3 tm3Var = this.p;
        boolean j = x92.j(tm3Var.getValue(), obj);
        pm3 pm3Var = this.t;
        if (j && pm3Var.h() == -1.0f && (obj2 == null || obj2.equals(b().d))) {
            return;
        }
        tm3Var.setValue(obj);
        this.q.setValue(j81Var);
        Object value = obj2 == null ? pm3Var.h() == -3.0f ? obj : this.v.getValue() : obj2;
        if (obj2 != null) {
            j(value);
            if (lgVar != null) {
                this.w = lgVar;
            }
        }
        k(value, !f());
        this.s.setValue(Boolean.valueOf(pm3Var.h() == -3.0f));
        if (pm3Var.h() >= 0.0f) {
            j(b().b((long) (pm3Var.h() * b().c())));
        } else if (pm3Var.h() == -3.0f) {
            j(obj);
        }
        this.u = false;
        pm3Var.i(-1.0f);
    }

    public final String toString() {
        return "current value: " + this.v.getValue() + ", target: " + this.p.getValue() + ", spec: " + d();
    }
}
