package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mq4 extends nq4 {
    public int[] r;
    public long[] s;
    public double[] t;
    public String[] u;
    public byte[][] v;
    public Cursor w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mq4(kf1 kf1Var, String str) {
        super(kf1Var, str);
        kf1Var.getClass();
        str.getClass();
        this.r = new int[0];
        this.s = new long[0];
        this.t = new double[0];
        this.u = new String[0];
        this.v = new byte[0][];
    }

    public static void j(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            or4.g0(25, "column index out of range");
            throw null;
        }
    }

    @Override // defpackage.i54
    public final boolean A() {
        b();
        f();
        Cursor cursor = this.w;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        kp.w("Required value was null.");
        return false;
    }

    @Override // defpackage.i54
    public final void a(int i) {
        b();
        e(5, i);
        this.r[i] = 5;
    }

    @Override // defpackage.i54
    public final void c(int i, long j) {
        b();
        e(1, i);
        this.r[i] = 1;
        this.s[i] = j;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.q) {
            d();
            reset();
        }
        this.q = true;
    }

    @Override // defpackage.nq4, defpackage.i54
    public final void d() {
        b();
        this.r = new int[0];
        this.s = new long[0];
        this.t = new double[0];
        this.u = new String[0];
        this.v = new byte[0][];
    }

    public final void e(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.r;
        if (iArr.length < i3) {
            this.r = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.s;
            if (jArr.length < i3) {
                this.s = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.t;
            if (dArr.length < i3) {
                this.t = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.u;
            if (strArr.length < i3) {
                this.u = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.v;
        if (bArr.length < i3) {
            this.v = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    public final void f() {
        if (this.w == null) {
            n13 n13Var = new n13(this);
            kf1 kf1Var = this.o;
            kf1Var.getClass();
            final fa faVar = new fa(n13Var, (byte) 1);
            Cursor rawQueryWithFactory = kf1Var.o.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: jf1
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return (Cursor) fa.this.n(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            }, ((mq4) n13Var.o).p, kf1.p, null);
            rawQueryWithFactory.getClass();
            this.w = rawQueryWithFactory;
        }
    }

    @Override // defpackage.i54
    public final String g(int i) {
        b();
        Cursor k = k();
        j(k, i);
        String string = k.getString(i);
        string.getClass();
        return string;
    }

    @Override // defpackage.i54
    public final int getColumnCount() {
        b();
        f();
        Cursor cursor = this.w;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.i54
    public final String getColumnName(int i) {
        b();
        f();
        Cursor cursor = this.w;
        if (cursor == null) {
            kp.w("Required value was null.");
            return null;
        }
        j(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.i54
    public final double getDouble(int i) {
        b();
        Cursor k = k();
        j(k, i);
        return k.getDouble(i);
    }

    @Override // defpackage.i54
    public final long getLong(int i) {
        b();
        Cursor k = k();
        j(k, i);
        return k.getLong(i);
    }

    @Override // defpackage.i54
    public final boolean isNull(int i) {
        b();
        Cursor k = k();
        j(k, i);
        return k.isNull(i);
    }

    public final Cursor k() {
        Cursor cursor = this.w;
        if (cursor != null) {
            return cursor;
        }
        or4.g0(21, "no row");
        throw null;
    }

    @Override // defpackage.i54
    public final void o(int i, String str) {
        str.getClass();
        b();
        e(3, i);
        this.r[i] = 3;
        this.u[i] = str;
    }

    @Override // defpackage.nq4, defpackage.i54
    public final void reset() {
        b();
        Cursor cursor = this.w;
        if (cursor != null) {
            cursor.close();
        }
        this.w = null;
    }

    @Override // defpackage.i54
    public final void v(double d) {
        b();
        e(2, 6);
        this.r[6] = 2;
        this.t[6] = d;
    }
}
