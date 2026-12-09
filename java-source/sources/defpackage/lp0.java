package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lp0 implements ag {
    public final u65 a;
    public final n35 b;
    public final Object c;
    public final lg d;
    public final lg e;
    public final lg f;
    public final Object g;
    public final long h;

    public lp0(mp0 mp0Var, n35 n35Var, Object obj, lg lgVar) {
        u65 u65Var = new u65(mp0Var.a);
        this.a = u65Var;
        this.b = n35Var;
        this.c = obj;
        lg lgVar2 = (lg) n35Var.a.k(obj);
        this.d = lgVar2;
        this.e = ux5.m(lgVar);
        this.g = n35Var.b.k(u65Var.a(lgVar2, lgVar));
        lg lgVar3 = u65Var.c;
        if (lgVar3 == null) {
            lgVar3 = lgVar2.c();
            u65Var.c = lgVar3;
        }
        int b = lgVar3.b();
        long j = 0;
        for (int i = 0; i < b; i++) {
            lgVar2.getClass();
            j = Math.max(j, u65Var.a.a(lgVar.a(i)));
        }
        this.h = j;
        lg m = ux5.m(this.a.b(j, this.d, lgVar));
        this.f = m;
        int b2 = m.b();
        for (int i2 = 0; i2 < b2; i2++) {
            lg lgVar4 = this.f;
            float a = lgVar4.a(i2);
            float f = this.a.e;
            lgVar4.e(b33.x(a, -f, f), i2);
        }
    }

    @Override // defpackage.ag
    public final boolean a() {
        return false;
    }

    @Override // defpackage.ag
    public final Object b(long j) {
        if (g(j)) {
            return this.g;
        }
        bg1 bg1Var = this.b.b;
        u65 u65Var = this.a;
        lg lgVar = u65Var.b;
        lg lgVar2 = this.d;
        if (lgVar == null) {
            lgVar = lgVar2.c();
            u65Var.b = lgVar;
        }
        int b = lgVar.b();
        int i = 0;
        while (true) {
            lg lgVar3 = u65Var.b;
            if (i >= b) {
                if (lgVar3 != null) {
                    return bg1Var.k(lgVar3);
                }
                x92.g0("valueVector");
                throw null;
            }
            if (lgVar3 == null) {
                x92.g0("valueVector");
                throw null;
            }
            lgVar3.e(u65Var.a.e(lgVar2.a(i), this.e.a(i), j), i);
            i++;
        }
    }

    @Override // defpackage.ag
    public final long c() {
        return this.h;
    }

    @Override // defpackage.ag
    public final n35 d() {
        return this.b;
    }

    @Override // defpackage.ag
    public final Object e() {
        return this.g;
    }

    @Override // defpackage.ag
    public final lg f(long j) {
        if (g(j)) {
            return this.f;
        }
        return this.a.b(j, this.d, this.e);
    }
}
