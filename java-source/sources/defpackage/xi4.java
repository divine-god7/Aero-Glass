package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class xi4 {
    public cj4 a;
    public long b;
    public boolean c;
    public int d;

    public xi4(long j, cj4 cj4Var) {
        int i;
        int numberOfTrailingZeros;
        this.a = cj4Var;
        this.b = j;
        n64 n64Var = ej4.a;
        if (j != 0) {
            cj4 d = d();
            long j2 = d.q;
            long[] jArr = d.r;
            if (jArr != null) {
                j = jArr[0];
            } else {
                long j3 = d.p;
                if (j3 != 0) {
                    numberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
                } else {
                    long j4 = d.o;
                    if (j4 != 0) {
                        j2 += 64;
                        numberOfTrailingZeros = Long.numberOfTrailingZeros(j4);
                    }
                }
                j = numberOfTrailingZeros + j2;
            }
            synchronized (ej4.c) {
                i = ej4.f.a(j);
            }
        } else {
            i = -1;
        }
        this.d = i;
    }

    public static void q(xi4 xi4Var) {
        ej4.b.z(xi4Var);
    }

    public final void a() {
        synchronized (ej4.c) {
            b();
            p();
        }
    }

    public void b() {
        ej4.d = ej4.d.d(g());
    }

    public abstract void c();

    public cj4 d() {
        return this.a;
    }

    public abstract bg1 e();

    public boolean f() {
        return false;
    }

    public long g() {
        return this.b;
    }

    public int h() {
        return 0;
    }

    public bg1 i() {
        return null;
    }

    public final xi4 j() {
        sk skVar = ej4.b;
        xi4 xi4Var = (xi4) skVar.h();
        skVar.z(this);
        return xi4Var;
    }

    public void k() {
        tf6.c();
        throw null;
    }

    public void l() {
        tf6.c();
        throw null;
    }

    public void n(qn4 qn4Var) {
        n64 n64Var = ej4.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    public final void o() {
        int i = this.d;
        if (i >= 0) {
            ej4.t(i);
            this.d = -1;
        }
    }

    public void p() {
        o();
    }

    public void r(cj4 cj4Var) {
        this.a = cj4Var;
    }

    public void s(long j) {
        this.b = j;
    }

    public void t(int i) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    public abstract xi4 u(bg1 bg1Var);

    public void m() {
    }
}
