package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kq4 extends nq4 {
    public final mq4 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq4(kf1 kf1Var, String str, mq4 mq4Var) {
        super(kf1Var, str);
        kf1Var.getClass();
        str.getClass();
        this.r = mq4Var;
    }

    @Override // defpackage.i54
    public final boolean A() {
        mq4 mq4Var = this.r;
        boolean A = mq4Var.A();
        boolean equalsIgnoreCase = mq4Var.g(0).equalsIgnoreCase("wal");
        kf1 kf1Var = this.o;
        if (equalsIgnoreCase) {
            kf1Var.o.enableWriteAheadLogging();
            return A;
        }
        kf1Var.o.disableWriteAheadLogging();
        return A;
    }

    @Override // defpackage.i54
    public final void a(int i) {
        this.r.a(i);
    }

    @Override // defpackage.i54
    public final void c(int i, long j) {
        this.r.c(i, j);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.r.close();
    }

    @Override // defpackage.nq4, defpackage.i54
    public final void d() {
        this.r.d();
    }

    @Override // defpackage.i54
    public final String g(int i) {
        return this.r.g(i);
    }

    @Override // defpackage.i54
    public final int getColumnCount() {
        return this.r.getColumnCount();
    }

    @Override // defpackage.i54
    public final String getColumnName(int i) {
        return this.r.getColumnName(i);
    }

    @Override // defpackage.i54
    public final double getDouble(int i) {
        return this.r.getDouble(i);
    }

    @Override // defpackage.i54
    public final long getLong(int i) {
        return this.r.getLong(i);
    }

    @Override // defpackage.i54
    public final boolean isNull(int i) {
        return this.r.isNull(i);
    }

    @Override // defpackage.i54
    public final void o(int i, String str) {
        str.getClass();
        this.r.o(i, str);
    }

    @Override // defpackage.i54
    public final boolean p() {
        return this.r.p();
    }

    @Override // defpackage.nq4, defpackage.i54
    public final void reset() {
        this.r.reset();
    }

    @Override // defpackage.i54
    public final void v(double d) {
        this.r.v(d);
    }
}
