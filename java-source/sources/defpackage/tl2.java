package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class tl2 implements fp4 {
    public final t73 a;
    public final /* synthetic */ ul2 b;
    public final /* synthetic */ Object c;

    public tl2(ul2 ul2Var, Object obj) {
        this.b = ul2Var;
        this.c = obj;
        int[] iArr = a92.a;
        this.a = new t73();
    }

    @Override // defpackage.fp4
    public final void a() {
        this.b.g(this.c);
    }

    @Override // defpackage.fp4
    public final void b(e6 e6Var) {
        wa3 wa3Var;
        gl2 gl2Var = (gl2) this.b.x.g(this.c);
        f53 f53Var = (gl2Var == null || (wa3Var = gl2Var.T) == null) ? null : wa3Var.f;
        if (f53Var == null || !f53Var.B) {
            return;
        }
        im4.g(f53Var, "androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", e6Var);
    }

    @Override // defpackage.fp4
    public final long c(int i) {
        gl2 gl2Var = (gl2) this.b.x.g(this.c);
        if (gl2Var == null || !gl2Var.I()) {
            return 0L;
        }
        int i2 = ((y83) gl2Var.n()).o.q;
        if (i < 0 || i >= i2) {
            h72.d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (!this.a.c(i)) {
            return 0L;
        }
        int i3 = ((gl2) ((y83) gl2Var.n()).get(i)).U.p.o;
        return (((gl2) ((y83) gl2Var.n()).get(i)).U.p.p & 4294967295L) | (i3 << 32);
    }

    @Override // defpackage.fp4
    public final int d() {
        gl2 gl2Var = (gl2) this.b.x.g(this.c);
        if (gl2Var != null) {
            return ((y83) gl2Var.n()).o.q;
        }
        return 0;
    }

    @Override // defpackage.fp4
    public final void e(int i, long j) {
        ul2 ul2Var = this.b;
        gl2 gl2Var = (gl2) ul2Var.x.g(this.c);
        if (gl2Var == null || !gl2Var.I()) {
            return;
        }
        int i2 = ((y83) gl2Var.n()).o.q;
        if (i < 0 || i >= i2) {
            h72.d("Index (" + i + ") is out of bound of [0, " + i2 + ")");
        }
        if (gl2Var.J()) {
            h72.a("Pre-measure called on node that is not placed");
        }
        gl2 gl2Var2 = ul2Var.o;
        gl2Var2.E = true;
        ((n6) jl2.a(gl2Var)).v((gl2) ((y83) gl2Var.n()).get(i), j);
        gl2Var2.E = false;
        this.a.a(i);
    }
}
