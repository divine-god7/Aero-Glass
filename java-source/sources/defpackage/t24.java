package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t24 implements tu0 {
    public float A;
    public long B;
    public pf4 C;
    public boolean D;
    public int E;
    public long F;
    public kk2 G;
    public tu0 H;
    public pk2 I;
    public s04 J;
    public byte K;
    public n63 L;
    public int o;
    public float p = 1.0f;
    public float q = 1.0f;
    public float r = 1.0f;
    public float s;
    public float t;
    public float u;
    public long v;
    public long w;
    public float x;
    public float y;
    public float z;

    public t24() {
        long j = wt1.a;
        this.v = j;
        this.w = j;
        this.A = 8.0f;
        this.B = o15.b;
        this.C = e44.c;
        this.E = 0;
        this.F = 9205357640488583168L;
        this.G = kk2.a;
        this.H = n63.d();
        this.I = pk2.o;
        this.K = (byte) 3;
    }

    public final void F(long j) {
        if (o15.a(this.B, j)) {
            return;
        }
        this.o |= 4096;
        this.B = j;
    }

    public final void I(float f) {
        if (this.s == f) {
            return;
        }
        this.o |= 8;
        this.s = f;
    }

    public final void K(float f) {
        if (this.t == f) {
            return;
        }
        this.o |= 16;
        this.t = f;
    }

    public final void a() {
        p(1.0f);
        q(1.0f);
        c(1.0f);
        I(0.0f);
        K(0.0f);
        r(0.0f);
        long j = wt1.a;
        e(j);
        x(j);
        k(0.0f);
        l(0.0f);
        o(0.0f);
        g(8.0f);
        F(o15.b);
        t(e44.c);
        h(false);
        j(null);
        if (this.K != 3) {
            this.o |= 524288;
            this.K = (byte) 3;
        }
        i(0);
        kk2 kk2Var = kk2.a;
        if (!x92.j(this.G, kk2Var)) {
            this.o |= 1048576;
            this.G = kk2Var;
        }
        this.F = 9205357640488583168L;
        this.L = null;
        this.o = 0;
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.H.b();
    }

    public final void c(float f) {
        if (this.r == f) {
            return;
        }
        this.o |= 4;
        this.r = f;
    }

    public final void e(long j) {
        long j2 = this.v;
        int i = b80.m;
        if (g45.a(j2, j)) {
            return;
        }
        this.o |= 64;
        this.v = j;
    }

    public final void g(float f) {
        if (this.A == f) {
            return;
        }
        this.o |= 2048;
        this.A = f;
    }

    public final void h(boolean z) {
        if (this.D != z) {
            this.o |= 16384;
            this.D = z;
        }
    }

    public final void i(int i) {
        if (this.E == i) {
            return;
        }
        this.o |= 32768;
        this.E = i;
    }

    public final void j(s04 s04Var) {
        if (x92.j(this.J, s04Var)) {
            return;
        }
        this.o |= 131072;
        this.J = s04Var;
    }

    public final void k(float f) {
        if (this.x == f) {
            return;
        }
        this.o |= 256;
        this.x = f;
    }

    public final void l(float f) {
        if (this.y == f) {
            return;
        }
        this.o |= 512;
        this.y = f;
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.H.n();
    }

    public final void o(float f) {
        if (this.z == f) {
            return;
        }
        this.o |= 1024;
        this.z = f;
    }

    public final void p(float f) {
        if (this.p == f) {
            return;
        }
        this.o |= 1;
        this.p = f;
    }

    public final void q(float f) {
        if (this.q == f) {
            return;
        }
        this.o |= 2;
        this.q = f;
    }

    public final void r(float f) {
        if (this.u == f) {
            return;
        }
        this.o |= 32;
        this.u = f;
    }

    public final void t(pf4 pf4Var) {
        if (x92.j(this.C, pf4Var)) {
            return;
        }
        this.o |= 8192;
        this.C = pf4Var;
    }

    public final void x(long j) {
        long j2 = this.w;
        int i = b80.m;
        if (g45.a(j2, j)) {
            return;
        }
        this.o |= 128;
        this.w = j;
    }
}
