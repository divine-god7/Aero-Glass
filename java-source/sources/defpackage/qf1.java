package defpackage;

import android.database.sqlite.SQLiteProgram;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class qf1 implements iq4 {
    public final SQLiteProgram o;

    public qf1(SQLiteProgram sQLiteProgram) {
        this.o = sQLiteProgram;
    }

    @Override // defpackage.iq4
    public final void a(int i) {
        this.o.bindNull(i);
    }

    @Override // defpackage.iq4
    public final void c(int i, long j) {
        this.o.bindLong(i, j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.o.close();
    }

    @Override // defpackage.iq4
    public final void d() {
        this.o.clearBindings();
    }

    @Override // defpackage.iq4
    public final void h(int i, String str) {
        str.getClass();
        this.o.bindString(i, str);
    }

    @Override // defpackage.iq4
    public final void i(double d, int i) {
        this.o.bindDouble(i, d);
    }

    @Override // defpackage.iq4
    public final void z(int i, byte[] bArr) {
        this.o.bindBlob(i, bArr);
    }
}
