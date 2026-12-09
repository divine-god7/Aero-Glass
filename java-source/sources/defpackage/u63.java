package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class u63 {
    public rg a;
    public od1 b;
    public int c;
    public boolean d;
    public int e;
    public int f;
    public List g;
    public ps h;
    public r43 i;
    public tu0 k;
    public iw4 l;
    public sk2 m;
    public pk2 n;
    public qv4 o;
    public t63 r;
    public long s;
    public long j = l72.a;
    public int p = -1;
    public int q = -1;

    public u63(rg rgVar, iw4 iw4Var, od1 od1Var, int i, boolean z, int i2, int i3, List list, ps psVar) {
        this.a = rgVar;
        this.b = od1Var;
        this.c = i;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.h = psVar;
        this.l = iw4Var;
    }

    public final int a(int i, pk2 pk2Var) {
        int i2 = this.p;
        int i3 = this.q;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        long a = pd0.a(0, i, 0, Integer.MAX_VALUE);
        if (this.f > 1) {
            a = h(a, pk2Var);
        }
        int c = ok4.c(b(a, pk2Var).e);
        int i4 = od0.i(a);
        if (c < i4) {
            c = i4;
        }
        this.p = i;
        this.q = c;
        return c;
    }

    public final r63 b(long j, pk2 pk2Var) {
        sk2 e = e(pk2Var);
        long t = n63.t(j, this.d, this.c, e.c());
        boolean z = this.d;
        int i = this.c;
        int i2 = this.e;
        return new r63(e, t, ((z || !(i == 2 || i == 4 || i == 5)) && i2 >= 1) ? i2 : 1, i);
    }

    public final boolean c(long j, pk2 pk2Var) {
        this.s = (this.s << 2) | 3;
        long h = this.f > 1 ? h(j, pk2Var) : j;
        qv4 qv4Var = this.o;
        if (qv4Var != null) {
            r63 r63Var = qv4Var.b;
            pv4 pv4Var = qv4Var.a;
            if (!r63Var.a.b()) {
                pk2 pk2Var2 = pv4Var.h;
                long j2 = pv4Var.j;
                if (pk2Var == pk2Var2 && (od0.b(h, j2) || (od0.h(h) == od0.h(j2) && od0.j(h) == od0.j(j2) && od0.g(h) >= r63Var.e && !r63Var.c))) {
                    qv4 qv4Var2 = this.o;
                    qv4Var2.getClass();
                    if (od0.b(h, qv4Var2.a.j)) {
                        return false;
                    }
                    qv4 qv4Var3 = this.o;
                    qv4Var3.getClass();
                    this.o = g(pk2Var, h, qv4Var3.b);
                    return true;
                }
            }
        }
        ps psVar = this.h;
        if (psVar != null) {
            this.n = pk2Var;
            long j3 = this.l.a.b;
            t63 t63Var = this.r;
            if (t63Var == null) {
                t63Var = new t63(this);
                this.r = t63Var;
            }
            float v0 = t63Var.v0(psVar.c);
            float v02 = t63Var.v0(psVar.a);
            float v03 = t63Var.v0(psVar.b);
            float f = 2.0f;
            float f2 = (v02 + v03) / 2.0f;
            float f3 = v03;
            float f4 = v02;
            while (f3 - f4 >= v0) {
                float f5 = f;
                float f6 = f3;
                if (ps.a(t63Var.a(j, t63Var.B0(f2)))) {
                    f3 = f2;
                } else {
                    f4 = f2;
                    f3 = f6;
                }
                f2 = (f4 + f3) / f5;
                f = f5;
            }
            float floor = (((float) Math.floor((f4 - v02) / v0)) * v0) + v02;
            float f7 = v0 + floor;
            if (f7 <= v03 && !ps.a(t63Var.a(j, t63Var.B0(f7)))) {
                floor = f7;
            }
            long B0 = t63Var.B0(floor);
            if (lw4.d(B0)) {
                B0 = v63.a(j3, B0);
            }
            long j4 = B0;
            t63 t63Var2 = this.r;
            if (t63Var2 == null) {
                t63Var2 = new t63(this);
                this.r = t63Var2;
            }
            qv4 qv4Var4 = t63Var2.o;
            if (qv4Var4 != null) {
                pv4 pv4Var2 = qv4Var4.a;
                if (lw4.a(j4, pv4Var2.b.a.b) && pv4Var2.f == this.c) {
                    this.o = qv4Var4;
                    return true;
                }
            }
            f(iw4.a(this.l, 0L, j4, null, null, 0L, null, 0L, null, 0, 16777213));
        }
        this.o = g(pk2Var, h, b(h, pk2Var));
        return true;
    }

    public final void d(tu0 tu0Var) {
        long j;
        tu0 tu0Var2 = this.k;
        if (tu0Var != null) {
            int i = l72.b;
            j = l72.a(tu0Var.b(), tu0Var.n());
        } else {
            j = l72.a;
        }
        if (tu0Var2 == null) {
            this.k = tu0Var;
            this.j = j;
            return;
        }
        if (tu0Var == null || this.j != j) {
            this.k = tu0Var;
            this.j = j;
            this.s = (this.s << 2) | 1;
            this.m = null;
            this.o = null;
            this.q = -1;
            this.p = -1;
            this.r = null;
        }
    }

    public final sk2 e(pk2 pk2Var) {
        sk2 sk2Var = this.m;
        if (sk2Var == null || pk2Var != this.n || sk2Var.b()) {
            this.n = pk2Var;
            rg rgVar = this.a;
            iw4 f = tn4.f(this.l, pk2Var);
            tu0 tu0Var = this.k;
            tu0Var.getClass();
            od1 od1Var = this.b;
            List list = this.g;
            if (list == null) {
                list = s31.o;
            }
            sk2Var = new sk2(rgVar, tu0Var, od1Var, f, list, this.d);
        }
        this.m = sk2Var;
        return sk2Var;
    }

    public final void f(iw4 iw4Var) {
        boolean c = iw4Var.c(this.l);
        this.l = iw4Var;
        if (c) {
            return;
        }
        this.s <<= 2;
        this.m = null;
        this.o = null;
        this.q = -1;
        this.p = -1;
    }

    public final qv4 g(pk2 pk2Var, long j, r63 r63Var) {
        float min = Math.min(r63Var.a.c(), r63Var.d);
        rg rgVar = this.a;
        iw4 iw4Var = this.l;
        List list = this.g;
        if (list == null) {
            list = s31.o;
        }
        int i = this.e;
        boolean z = this.d;
        int i2 = this.c;
        tu0 tu0Var = this.k;
        tu0Var.getClass();
        return new qv4(new pv4(rgVar, iw4Var, list, i, z, i2, tu0Var, pk2Var, this.b, j), r63Var, pd0.d(j, (ok4.c(min) << 32) | (ok4.c(r63Var.e) & 4294967295L)));
    }

    public final long h(long j, pk2 pk2Var) {
        r43 r43Var = this.i;
        iw4 iw4Var = this.l;
        tu0 tu0Var = this.k;
        tu0Var.getClass();
        r43 a = e57.a(r43Var, pk2Var, iw4Var, tu0Var, this.b);
        this.i = a;
        return a.a(this.f, j);
    }

    public final String toString() {
        pv4 pv4Var;
        Object obj = "null";
        String str = this.o != null ? "<TextLayoutResult>" : "null";
        String b = l72.b(this.j);
        long j = this.s;
        qv4 qv4Var = this.o;
        if (qv4Var != null && (pv4Var = qv4Var.a) != null) {
            obj = new od0(pv4Var.j);
        }
        StringBuilder t = ru3.t("MultiParagraphLayoutCache(textLayoutResult=", str, ", lastDensity=", b, ", history=");
        t.append(j);
        t.append(", constraints=");
        t.append(obj);
        t.append(")");
        return t.toString();
    }
}
