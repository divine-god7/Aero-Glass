package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lq4 extends nq4 {
    public final /* synthetic */ byte r = 0;
    public final Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq4(kf1 kf1Var, String str) {
        super(kf1Var, str);
        kf1Var.getClass();
        str.getClass();
        str.getClass();
        SQLiteStatement compileStatement = kf1Var.o.compileStatement(str);
        compileStatement.getClass();
        this.s = new rf1(compileStatement);
    }

    @Override // defpackage.i54
    public final boolean A() {
        byte b = this.r;
        Object obj = this.s;
        switch (b) {
            case u42.s /* 0 */:
                b();
                ((rf1) obj).p.execute();
                break;
            default:
                int ordinal = ((jq4) obj).ordinal();
                kf1 kf1Var = this.o;
                if (ordinal == 0) {
                    kf1Var.o.setTransactionSuccessful();
                    kf1Var.e();
                    break;
                } else if (ordinal == 1) {
                    kf1Var.e();
                    break;
                } else if (ordinal == 2) {
                    kf1Var.b();
                    break;
                } else if (ordinal == 3) {
                    kf1Var.o.beginTransactionNonExclusive();
                    break;
                } else if (ordinal != 4) {
                    kp.r();
                    break;
                } else {
                    SQLiteDatabase sQLiteDatabase = kf1Var.o;
                    yl2 yl2Var = kf1.r;
                    if (((Method) yl2Var.getValue()) != null) {
                        yl2 yl2Var2 = kf1.q;
                        if (((Method) yl2Var2.getValue()) != null) {
                            Method method = (Method) yl2Var.getValue();
                            method.getClass();
                            Method method2 = (Method) yl2Var2.getValue();
                            method2.getClass();
                            Object invoke = method2.invoke(sQLiteDatabase, null);
                            if (invoke == null) {
                                kp.w("Required value was null.");
                                break;
                            } else {
                                method.invoke(invoke, 0, null, 0, null);
                                break;
                            }
                        }
                    }
                    kf1Var.b();
                    break;
                }
        }
        return false;
    }

    @Override // defpackage.i54
    public final void a(int i) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                ((rf1) this.s).a(i);
                return;
            default:
                b();
                or4.g0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.i54
    public final void c(int i, long j) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                ((rf1) this.s).c(i, j);
                return;
            default:
                b();
                or4.g0(25, "column index out of range");
                throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        switch (this.r) {
            case u42.s /* 0 */:
                ((rf1) this.s).close();
                this.q = true;
                break;
            default:
                this.q = true;
                break;
        }
    }

    @Override // defpackage.nq4, defpackage.i54
    public void d() {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                ((rf1) this.s).d();
                break;
            default:
                super.d();
                break;
        }
    }

    @Override // defpackage.i54
    public final String g(int i) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                or4.g0(21, "no row");
                throw null;
            default:
                b();
                or4.g0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.i54
    public final int getColumnCount() {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                break;
            default:
                b();
                break;
        }
        return 0;
    }

    @Override // defpackage.i54
    public final String getColumnName(int i) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                or4.g0(21, "no row");
                throw null;
            default:
                b();
                or4.g0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.i54
    public final double getDouble(int i) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                or4.g0(21, "no row");
                throw null;
            default:
                b();
                or4.g0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.i54
    public final long getLong(int i) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                or4.g0(21, "no row");
                throw null;
            default:
                b();
                or4.g0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.i54
    public final boolean isNull(int i) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                or4.g0(21, "no row");
                throw null;
            default:
                b();
                or4.g0(21, "no row");
                throw null;
        }
    }

    @Override // defpackage.i54
    public final void o(int i, String str) {
        byte b = this.r;
        str.getClass();
        switch (b) {
            case u42.s /* 0 */:
                b();
                ((rf1) this.s).h(i, str);
                return;
            default:
                b();
                or4.g0(25, "column index out of range");
                throw null;
        }
    }

    @Override // defpackage.i54
    public final void v(double d) {
        switch (this.r) {
            case u42.s /* 0 */:
                b();
                ((rf1) this.s).i(d, 6);
                return;
            default:
                b();
                or4.g0(25, "column index out of range");
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq4(kf1 kf1Var, String str, jq4 jq4Var) {
        super(kf1Var, str);
        kf1Var.getClass();
        str.getClass();
        this.s = jq4Var;
    }
}
