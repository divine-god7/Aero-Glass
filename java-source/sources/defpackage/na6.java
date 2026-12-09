package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class na6 extends e86 {
    public static final String[] s = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};
    public final aa6 q;
    public boolean r;

    public na6(ui6 ui6Var) {
        super(ui6Var);
        this.q = new aa6(this, ((ui6) this.o).o);
    }

    public final void V() {
        int delete;
        ui6 ui6Var = (ui6) this.o;
        G();
        try {
            SQLiteDatabase X = X();
            if (X == null || (delete = X.delete("messages", null, null)) <= 0) {
                return;
            }
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.B.b(Integer.valueOf(delete), "Reset local analytics data. records");
        } catch (SQLiteException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.b(e, "Error resetting local analytics data. error");
        }
    }

    public final boolean W() {
        ui6 ui6Var = (ui6) this.o;
        G();
        if (!this.r && ui6Var.o.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i = 5;
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    gf6 gf6Var = ui6Var.t;
                    ui6.m(gf6Var);
                    gf6Var.w.a("Error deleting app launch break from local database in reasonable time");
                    break;
                }
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase X = X();
                        if (X != null) {
                            X.beginTransaction();
                            X.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                            X.setTransactionSuccessful();
                            X.endTransaction();
                            X.close();
                            return true;
                        }
                        this.r = true;
                    } catch (SQLiteException e) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th;
                            }
                        }
                        gf6 gf6Var2 = ui6Var.t;
                        ui6.m(gf6Var2);
                        gf6Var2.t.b(e, "Error deleting app launch break from local database");
                        this.r = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
                } catch (SQLiteFullException e2) {
                    gf6 gf6Var3 = ui6Var.t;
                    ui6.m(gf6Var3);
                    gf6Var3.t.b(e2, "Error deleting app launch break from local database");
                    this.r = true;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
                }
                i2++;
            }
        }
        return false;
    }

    public final SQLiteDatabase X() {
        if (this.r) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.q.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.r = true;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0120 A[Catch: all -> 0x0154, TRY_ENTER, TryCatch #10 {all -> 0x0154, blocks: (B:95:0x0088, B:97:0x008e, B:65:0x00ae, B:67:0x00cf, B:70:0x00d8, B:73:0x00de, B:74:0x00f8, B:42:0x0120, B:44:0x0126, B:45:0x0129, B:33:0x015b, B:21:0x0144), top: B:94:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Y(int r19, byte[] r20) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na6.Y(int, byte[]):boolean");
    }
}
