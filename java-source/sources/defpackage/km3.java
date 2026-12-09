package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class km3 {
    public String a;
    public iw4 b;
    public od1 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public tu0 i;
    public ca j;
    public boolean k;
    public r43 m;
    public jm3 n;
    public pk2 o;
    public long s;
    public long h = l72.a;
    public long l = 0;
    public long p = pd0.h(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public km3(String str, iw4 iw4Var, od1 od1Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = iw4Var;
        this.c = od1Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public static long f(km3 km3Var, long j, pk2 pk2Var) {
        iw4 iw4Var = km3Var.b;
        r43 r43Var = km3Var.m;
        tu0 tu0Var = km3Var.i;
        tu0Var.getClass();
        r43 a = e57.a(r43Var, pk2Var, iw4Var, tu0Var, km3Var.c);
        km3Var.m = a;
        return a.a(km3Var.g, j);
    }

    public final int a(int i, pk2 pk2Var) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long a = pd0.a(0, i, 0, Integer.MAX_VALUE);
        if (this.g > 1) {
            a = f(this, a, pk2Var);
        }
        jm3 e = e(pk2Var);
        long t = n63.t(a, this.e, this.d, e.c());
        boolean z = this.e;
        int i4 = this.d;
        int i5 = this.f;
        int c = ok4.c(new ca((ga) e, ((z || !(i4 == 2 || i4 == 4 || i4 == 5)) && i5 >= 1) ? i5 : 1, i4, t).f);
        int i6 = od0.i(a);
        if (c < i6) {
            c = i6;
        }
        this.q = i;
        this.r = c;
        return c;
    }

    public final boolean b(long j, pk2 pk2Var) {
        jm3 jm3Var;
        this.s = (this.s << 2) | 3;
        boolean z = true;
        long f = this.g > 1 ? f(this, j, pk2Var) : j;
        ca caVar = this.j;
        boolean z2 = false;
        if (caVar != null && (jm3Var = this.n) != null && !jm3Var.b() && pk2Var == this.o && (od0.b(f, this.p) || (od0.h(f) == od0.h(this.p) && od0.j(f) == od0.j(this.p) && od0.g(f) >= caVar.f && !caVar.d.d))) {
            if (!od0.b(f, this.p)) {
                ca caVar2 = this.j;
                caVar2.getClass();
                this.l = pd0.d(f, (ok4.c(Math.min(caVar2.a.i.c(), caVar2.c())) << 32) | (ok4.c(caVar2.f) & 4294967295L));
                if (this.d == 3 || (((int) (r12 >> 32)) >= caVar2.c() && ((int) (4294967295L & r12)) >= caVar2.f)) {
                    z = false;
                }
                this.k = z;
                this.p = f;
            }
            return false;
        }
        jm3 e = e(pk2Var);
        long t = n63.t(f, this.e, this.d, e.c());
        boolean z3 = this.e;
        int i = this.d;
        int i2 = this.f;
        ca caVar3 = new ca((ga) e, ((z3 || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i, t);
        this.p = f;
        int c = ok4.c(caVar3.c());
        float f2 = caVar3.f;
        this.l = pd0.d(f, (ok4.c(f2) & 4294967295L) | (c << 32));
        if (this.d != 3 && (((int) (r3 >> 32)) < caVar3.c() || ((int) (r3 & 4294967295L)) < f2)) {
            z2 = true;
        }
        this.k = z2;
        this.j = caVar3;
        return true;
    }

    public final void c() {
        this.j = null;
        this.n = null;
        this.o = null;
        this.q = -1;
        this.r = -1;
        this.p = pd0.h(0, 0, 0, 0);
        this.l = 0L;
        this.k = false;
    }

    public final void d(tu0 tu0Var) {
        long j;
        tu0 tu0Var2 = this.i;
        if (tu0Var != null) {
            int i = l72.b;
            j = l72.a(tu0Var.b(), tu0Var.n());
        } else {
            j = l72.a;
        }
        if (tu0Var2 == null) {
            this.i = tu0Var;
            this.h = j;
        } else if (tu0Var == null || this.h != j) {
            this.i = tu0Var;
            this.h = j;
            this.s = (this.s << 2) | 1;
            c();
        }
    }

    public final jm3 e(pk2 pk2Var) {
        jm3 jm3Var = this.n;
        if (jm3Var == null || pk2Var != this.o || jm3Var.b()) {
            this.o = pk2Var;
            String str = this.a;
            iw4 f = tn4.f(this.b, pk2Var);
            tu0 tu0Var = this.i;
            tu0Var.getClass();
            od1 od1Var = this.c;
            boolean z = this.e;
            s31 s31Var = s31.o;
            jm3Var = new ga(str, f, s31Var, s31Var, od1Var, tu0Var, z);
        }
        this.n = jm3Var;
        return jm3Var;
    }

    public final String toString() {
        String str = this.j != null ? "<paragraph>" : "null";
        String b = l72.b(this.h);
        long j = this.s;
        StringBuilder t = ru3.t("ParagraphLayoutCache(paragraph=", str, ", lastDensity=", b, ", history=");
        t.append(j);
        t.append(", constraints=$)");
        return t.toString();
    }
}
