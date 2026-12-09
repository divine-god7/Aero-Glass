package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gu4 {
    public final rg a;
    public final long b;
    public final qv4 c;
    public final kx3 d;
    public final zv4 e;
    public long f;
    public final rg g;
    public final bv4 h;
    public final rv4 i;

    public gu4(bv4 bv4Var, kx3 kx3Var, rv4 rv4Var, zv4 zv4Var) {
        rg rgVar = bv4Var.a;
        long j = bv4Var.b;
        qv4 qv4Var = rv4Var != null ? rv4Var.a : null;
        this.a = rgVar;
        this.b = j;
        this.c = qv4Var;
        this.d = kx3Var;
        this.e = zv4Var;
        this.f = j;
        this.g = rgVar;
        this.h = bv4Var;
        this.i = rv4Var;
    }

    public final List a(bg1 bg1Var) {
        if (!aw4.c(this.f)) {
            return w70.R(new k90(0, ""), new kd4(aw4.f(this.f), aw4.f(this.f)));
        }
        g21 g21Var = (g21) bg1Var.k(this);
        if (g21Var != null) {
            return w70.Q(g21Var);
        }
        return null;
    }

    public final Integer b() {
        qv4 qv4Var = this.c;
        if (qv4Var == null) {
            return null;
        }
        r63 r63Var = qv4Var.b;
        int e = aw4.e(this.f);
        kx3 kx3Var = this.d;
        kx3Var.a(e);
        int c = r63Var.c(r63Var.d(e), true);
        kx3Var.b(c);
        return Integer.valueOf(c);
    }

    public final Integer c() {
        qv4 qv4Var = this.c;
        if (qv4Var == null) {
            return null;
        }
        int f = aw4.f(this.f);
        kx3 kx3Var = this.d;
        kx3Var.a(f);
        int h = qv4Var.h(qv4Var.b.d(f));
        kx3Var.b(h);
        return Integer.valueOf(h);
    }

    public final Integer d() {
        int length;
        qv4 qv4Var = this.c;
        if (qv4Var == null) {
            return null;
        }
        int r = r();
        while (true) {
            rg rgVar = this.a;
            if (r < rgVar.p.length()) {
                int length2 = this.g.p.length() - 1;
                if (r <= length2) {
                    length2 = r;
                }
                long k = qv4Var.k(length2);
                int i = aw4.c;
                int i2 = (int) (k & 4294967295L);
                if (i2 > r) {
                    this.d.b(i2);
                    length = i2;
                    break;
                }
                r++;
            } else {
                length = rgVar.p.length();
                break;
            }
        }
        return Integer.valueOf(length);
    }

    public final Integer e() {
        int i;
        qv4 qv4Var = this.c;
        if (qv4Var == null) {
            return null;
        }
        int r = r();
        while (true) {
            if (r <= 0) {
                i = 0;
                break;
            }
            int length = this.g.p.length() - 1;
            if (r <= length) {
                length = r;
            }
            long k = qv4Var.k(length);
            int i2 = aw4.c;
            int i3 = (int) (k >> 32);
            if (i3 < r) {
                this.d.b(i3);
                i = i3;
                break;
            }
            r--;
        }
        return Integer.valueOf(i);
    }

    public final boolean f() {
        qv4 qv4Var = this.c;
        return (qv4Var != null ? qv4Var.i(r()) : null) != u14.p;
    }

    public final int g(qv4 qv4Var, int i) {
        int r = r();
        zv4 zv4Var = this.e;
        if (zv4Var.a == null) {
            zv4Var.a = Float.valueOf(qv4Var.c(r).a);
        }
        r63 r63Var = qv4Var.b;
        int d = r63Var.d(r) + i;
        if (d < 0) {
            return 0;
        }
        if (d >= r63Var.f) {
            return this.g.p.length();
        }
        float b = r63Var.b(d) - 1.0f;
        Float f = zv4Var.a;
        f.getClass();
        float floatValue = f.floatValue();
        if ((f() && floatValue >= qv4Var.g(d)) || (!f() && floatValue <= qv4Var.f(d))) {
            return r63Var.c(d, true);
        }
        int g = r63Var.g((Float.floatToRawIntBits(b) & 4294967295L) | (Float.floatToRawIntBits(f.floatValue()) << 32));
        this.d.b(g);
        return g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r9 == null) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(defpackage.rv4 r9, int r10) {
        /*
            r8 = this;
            ok2 r0 = r9.b
            qv4 r1 = r9.a
            if (r0 == 0) goto L13
            ok2 r9 = r9.c
            if (r9 == 0) goto L10
            r2 = 1
            vy3 r9 = r9.N(r0, r2)
            goto L11
        L10:
            r9 = 0
        L11:
            if (r9 != 0) goto L15
        L13:
            vy3 r9 = defpackage.vy3.e
        L15:
            bv4 r0 = r8.h
            long r2 = r0.b
            int r0 = defpackage.aw4.c
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r0 = (int) r2
            kx3 r8 = r8.d
            r8.a(r0)
            vy3 r0 = r1.c(r0)
            float r2 = r0.a
            float r0 = r0.b
            long r6 = r9.e()
            long r6 = r6 & r4
            int r9 = (int) r6
            float r9 = java.lang.Float.intBitsToFloat(r9)
            float r10 = (float) r10
            float r9 = r9 * r10
            float r9 = r9 + r0
            int r10 = java.lang.Float.floatToRawIntBits(r2)
            long r2 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r9 = (long) r9
            r0 = 32
            long r2 = r2 << r0
            long r9 = r9 & r4
            long r9 = r9 | r2
            r63 r0 = r1.b
            int r9 = r0.g(r9)
            r8.b(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu4.h(rv4, int):int");
    }

    public final void i() {
        zv4 zv4Var = this.e;
        zv4Var.a = null;
        rg rgVar = this.g;
        if (rgVar.p.length() > 0) {
            if (f()) {
                k();
                return;
            }
            zv4Var.a = null;
            if (rgVar.p.length() > 0) {
                String str = rgVar.p;
                long j = this.f;
                int i = aw4.c;
                int a = mf6.a((int) (j & 4294967295L), str);
                if (a != -1) {
                    q(a, a);
                }
            }
        }
    }

    public final void j() {
        this.e.a = null;
        rg rgVar = this.g;
        String str = rgVar.p;
        String str2 = rgVar.p;
        if (str.length() > 0) {
            int a = if6.a(str2, aw4.e(this.f));
            if (a == aw4.e(this.f) && a != str2.length()) {
                a = if6.a(str2, a + 1);
            }
            q(a, a);
        }
    }

    public final void k() {
        this.e.a = null;
        rg rgVar = this.g;
        if (rgVar.p.length() > 0) {
            String str = rgVar.p;
            long j = this.f;
            int i = aw4.c;
            int b = mf6.b((int) (j & 4294967295L), str);
            if (b != -1) {
                q(b, b);
            }
        }
    }

    public final void l() {
        this.e.a = null;
        rg rgVar = this.g;
        String str = rgVar.p;
        String str2 = rgVar.p;
        if (str.length() > 0) {
            int b = if6.b(str2, aw4.f(this.f));
            if (b == aw4.f(this.f) && b != 0) {
                b = if6.b(str2, b - 1);
            }
            q(b, b);
        }
    }

    public final void m() {
        zv4 zv4Var = this.e;
        zv4Var.a = null;
        rg rgVar = this.g;
        if (rgVar.p.length() > 0) {
            if (!f()) {
                k();
                return;
            }
            zv4Var.a = null;
            if (rgVar.p.length() > 0) {
                String str = rgVar.p;
                long j = this.f;
                int i = aw4.c;
                int a = mf6.a((int) (j & 4294967295L), str);
                if (a != -1) {
                    q(a, a);
                }
            }
        }
    }

    public final void n() {
        Integer b;
        this.e.a = null;
        if (this.g.p.length() <= 0 || (b = b()) == null) {
            return;
        }
        int intValue = b.intValue();
        q(intValue, intValue);
    }

    public final void o() {
        Integer c;
        this.e.a = null;
        if (this.g.p.length() <= 0 || (c = c()) == null) {
            return;
        }
        int intValue = c.intValue();
        q(intValue, intValue);
    }

    public final void p() {
        if (this.g.p.length() > 0) {
            int i = aw4.c;
            this.f = im4.a((int) (this.b >> 32), (int) (this.f & 4294967295L));
        }
    }

    public final void q(int i, int i2) {
        this.f = im4.a(i, i2);
    }

    public final int r() {
        long j = this.f;
        int i = aw4.c;
        int i2 = (int) (j & 4294967295L);
        this.d.a(i2);
        return i2;
    }
}
