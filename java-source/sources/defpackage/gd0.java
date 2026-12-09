package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gd0 implements i54 {
    public final i54 o;

    public gd0(i54 i54Var) {
        this.o = i54Var;
    }

    @Override // defpackage.i54
    public final boolean A() {
        return this.o.A();
    }

    @Override // defpackage.i54
    public final void a(int i) {
        this.o.a(i);
    }

    @Override // defpackage.i54
    public final void c(int i, long j) {
        this.o.c(i, j);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        i54 i54Var = this.o;
        i54Var.reset();
        i54Var.d();
    }

    @Override // defpackage.i54
    public final void d() {
        this.o.d();
    }

    @Override // defpackage.i54
    public final String g(int i) {
        return this.o.g(i);
    }

    @Override // defpackage.i54
    public final int getColumnCount() {
        return this.o.getColumnCount();
    }

    @Override // defpackage.i54
    public final String getColumnName(int i) {
        return this.o.getColumnName(i);
    }

    @Override // defpackage.i54
    public final double getDouble(int i) {
        return this.o.getDouble(i);
    }

    @Override // defpackage.i54
    public final long getLong(int i) {
        return this.o.getLong(i);
    }

    @Override // defpackage.i54
    public final boolean isNull(int i) {
        return this.o.isNull(i);
    }

    @Override // defpackage.i54
    public final void o(int i, String str) {
        str.getClass();
        this.o.o(i, str);
    }

    @Override // defpackage.i54
    public final boolean p() {
        return this.o.p();
    }

    @Override // defpackage.i54
    public final void reset() {
        this.o.reset();
    }

    @Override // defpackage.i54
    public final void v(double d) {
        this.o.v(d);
    }
}
