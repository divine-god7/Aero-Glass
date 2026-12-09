package defpackage;

import android.database.sqlite.SQLiteDatabase;
import java.io.Closeable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kf1 implements Closeable {
    public static final String[] p = new String[0];
    public static final yl2 q;
    public static final yl2 r;
    public final SQLiteDatabase o;

    static {
        oc0 oc0Var = new oc0((byte) 10);
        kp2 kp2Var = kp2.o;
        q = e44.K(kp2Var, oc0Var);
        r = e44.K(kp2Var, new oc0((byte) 11));
    }

    public kf1(SQLiteDatabase sQLiteDatabase) {
        this.o = sQLiteDatabase;
    }

    public final void b() {
        this.o.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.o.close();
    }

    public final void e() {
        this.o.endTransaction();
    }

    public final boolean isOpen() {
        return this.o.isOpen();
    }

    public final boolean n() {
        return this.o.inTransaction();
    }
}
