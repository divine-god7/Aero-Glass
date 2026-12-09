package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mt3 implements i54 {
    public final i54 o;
    public final long p;
    public final /* synthetic */ tt3 q;

    public mt3(tt3 tt3Var, i54 i54Var) {
        i54Var.getClass();
        this.q = tt3Var;
        this.o = i54Var;
        this.p = rj6.a();
    }

    @Override // defpackage.i54
    public final boolean A() {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            return this.o.A();
        }
        or4.g0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.i54
    public final void a(int i) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            this.o.a(i);
        } else {
            or4.g0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.i54
    public final void c(int i, long j) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            this.o.c(i, j);
        } else {
            or4.g0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            this.o.close();
        } else {
            or4.g0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.i54
    public final void d() {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            this.o.d();
        } else {
            or4.g0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.i54
    public final String g(int i) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            return this.o.g(i);
        }
        or4.g0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.i54
    public final int getColumnCount() {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            return this.o.getColumnCount();
        }
        or4.g0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.i54
    public final String getColumnName(int i) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            return this.o.getColumnName(i);
        }
        or4.g0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.i54
    public final double getDouble(int i) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            return this.o.getDouble(i);
        }
        or4.g0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.i54
    public final long getLong(int i) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            return this.o.getLong(i);
        }
        or4.g0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.i54
    public final boolean isNull(int i) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            return this.o.isNull(i);
        }
        or4.g0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.i54
    public final void o(int i, String str) {
        str.getClass();
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            this.o.o(i, str);
        } else {
            or4.g0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.i54
    public final void reset() {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            this.o.reset();
        } else {
            or4.g0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.i54
    public final void v(double d) {
        if (this.q.e) {
            or4.g0(21, "Statement is recycled");
            throw null;
        }
        if (this.p == rj6.a()) {
            this.o.v(d);
        } else {
            or4.g0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
