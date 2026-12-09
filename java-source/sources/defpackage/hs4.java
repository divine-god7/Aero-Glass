package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hs4 implements ag {
    public final q65 a;
    public final n35 b;
    public final Object c;
    public final Object d;
    public final lg e;
    public final lg f;
    public final lg g;
    public long h;
    public lg i;

    public hs4(fg fgVar, n35 n35Var, Object obj, Object obj2, lg lgVar) {
        this.a = fgVar.a(n35Var);
        this.b = n35Var;
        this.c = obj2;
        this.d = obj;
        this.e = (lg) n35Var.a.k(obj);
        bg1 bg1Var = n35Var.a;
        this.f = (lg) bg1Var.k(obj2);
        this.g = lgVar != null ? ux5.m(lgVar) : ((lg) bg1Var.k(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.ag
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.ag
    public final Object b(long j) {
        if (g(j)) {
            return this.c;
        }
        lg p = this.a.p(j, this.e, this.f, this.g);
        int b = p.b();
        for (int i = 0; i < b; i++) {
            if (Float.isNaN(p.a(i))) {
                eu3.b("AnimationVector cannot contain a NaN. " + p + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.k(p);
    }

    @Override // defpackage.ag
    public final long c() {
        long j = this.h;
        if (j >= 0) {
            return j;
        }
        long d = this.a.d(this.e, this.f, this.g);
        this.h = d;
        return d;
    }

    @Override // defpackage.ag
    public final n35 d() {
        return this.b;
    }

    @Override // defpackage.ag
    public final Object e() {
        return this.c;
    }

    @Override // defpackage.ag
    public final lg f(long j) {
        if (!g(j)) {
            return this.a.n(j, this.e, this.f, this.g);
        }
        lg lgVar = this.i;
        if (lgVar != null) {
            return lgVar;
        }
        lg q = this.a.q(this.e, this.f, this.g);
        this.i = q;
        return q;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
