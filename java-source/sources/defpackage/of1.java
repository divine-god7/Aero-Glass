package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class of1 extends SQLiteOpenHelper {
    public static final /* synthetic */ int u = 0;
    public final Context o;
    public final n13 p;
    public final c92 q;
    public boolean r;
    public final uv3 s;
    public boolean t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of1(Context context, String str, final n13 n13Var, final c92 c92Var) {
        super(context, str, null, c92Var.a, new DatabaseErrorHandler() { // from class: lf1
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = of1.u;
                sQLiteDatabase.getClass();
                n13 n13Var2 = n13Var;
                kf1 kf1Var = (kf1) n13Var2.o;
                if (kf1Var == null || !kf1Var.o.equals(sQLiteDatabase)) {
                    kf1Var = new kf1(sQLiteDatabase);
                    n13Var2.o = kf1Var;
                }
                SQLiteDatabase sQLiteDatabase2 = kf1Var.o;
                c92.this.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + kf1Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        c92.a(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> list = null;
                try {
                    try {
                        list = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                c92.a((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                c92.a(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    kf1Var.close();
                } catch (IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            }
        });
        String str2;
        c92Var.getClass();
        this.o = context;
        this.p = n13Var;
        this.q = c92Var;
        if (str == null) {
            str2 = UUID.randomUUID().toString();
            str2.getClass();
        } else {
            str2 = str;
        }
        this.s = new uv3(str2, context.getCacheDir(), false);
    }

    public final kf1 b(boolean z) {
        uv3 uv3Var = this.s;
        try {
            uv3Var.a((this.t || getDatabaseName() == null) ? false : true);
            this.r = false;
            SQLiteDatabase f = f(z);
            if (!this.r) {
                kf1 e = e(f);
                uv3Var.b();
                return e;
            }
            close();
            kf1 b = b(z);
            uv3Var.b();
            return b;
        } catch (Throwable th) {
            uv3Var.b();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        uv3 uv3Var = this.s;
        try {
            uv3Var.a(uv3Var.a);
            super.close();
            this.p.o = null;
            this.t = false;
        } finally {
            uv3Var.b();
        }
    }

    public final kf1 e(SQLiteDatabase sQLiteDatabase) {
        n13 n13Var = this.p;
        kf1 kf1Var = (kf1) n13Var.o;
        if (kf1Var != null && kf1Var.o.equals(sQLiteDatabase)) {
            return kf1Var;
        }
        kf1 kf1Var2 = new kf1(sQLiteDatabase);
        n13Var.o = kf1Var2;
        return kf1Var2;
    }

    public final SQLiteDatabase f(boolean z) {
        SQLiteDatabase readableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.t;
        if (databaseName != null && !z2 && (parentFile = this.o.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase2 = getReadableDatabase();
            readableDatabase2.getClass();
            return readableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase = getWritableDatabase();
                    readableDatabase.getClass();
                } else {
                    readableDatabase = getReadableDatabase();
                    readableDatabase.getClass();
                }
                return readableDatabase;
            } catch (Throwable th) {
                th = th;
                if (th instanceof mf1) {
                    mf1 mf1Var = (mf1) th;
                    int ordinal = mf1Var.o.ordinal();
                    th = mf1Var.p;
                    if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                        throw th;
                    }
                    if (ordinal != 4) {
                        kp.r();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.r;
        c92 c92Var = this.q;
        if (!z && c92Var.a != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            e(sQLiteDatabase);
            c92Var.getClass();
        } catch (Throwable th) {
            throw new mf1(nf1.o, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            ((f33) this.q.b).p(new gq4(e(sQLiteDatabase)));
        } catch (Throwable th) {
            throw new mf1(nf1.p, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.r = true;
        try {
            this.q.b(e(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new mf1(nf1.r, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.r) {
            try {
                c92 c92Var = this.q;
                kf1 e = e(sQLiteDatabase);
                f33 f33Var = (f33) c92Var.b;
                f33Var.r(new gq4(e));
                f33Var.h = e;
            } catch (Throwable th) {
                throw new mf1(nf1.s, th);
            }
        }
        this.t = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.r = true;
        try {
            this.q.b(e(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new mf1(nf1.q, th);
        }
    }
}
