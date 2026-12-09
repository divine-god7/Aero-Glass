package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ar3 {
    public int o;
    public int p;
    public long q = 0;
    public long r = br3.b;
    public long s = 0;

    public Object k() {
        return null;
    }

    public abstract int l0(i4 i4Var);

    public int n0() {
        return (int) (this.q & 4294967295L);
    }

    public int q0() {
        return (int) (this.q >> 32);
    }

    public final void r0() {
        this.o = b33.y((int) (this.q >> 32), od0.j(this.r), od0.h(this.r));
        this.p = b33.y((int) (this.q & 4294967295L), od0.i(this.r), od0.g(this.r));
        int i = this.o;
        long j = this.q;
        this.s = (((i - ((int) (j >> 32))) / 2) << 32) | (4294967295L & ((r0 - ((int) (j & 4294967295L))) / 2));
    }

    public abstract void u0(long j, float f, bg1 bg1Var);

    public final void w0(long j) {
        if (b92.a(this.q, j)) {
            return;
        }
        this.q = j;
        r0();
    }

    public final void x0(long j) {
        if (od0.b(this.r, j)) {
            return;
        }
        this.r = j;
        r0();
    }
}
