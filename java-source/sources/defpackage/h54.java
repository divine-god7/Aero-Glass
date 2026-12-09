package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h54 implements Closeable {
    public static final b41 t = new b41("proto");
    public final b74 o;
    public final d70 p;
    public final d70 q;
    public final pu r;
    public final cx3 s;

    public h54(d70 d70Var, d70 d70Var2, pu puVar, b74 b74Var, cx3 cx3Var) {
        this.o = b74Var;
        this.p = d70Var;
        this.q = d70Var2;
        this.r = puVar;
        this.s = cx3Var;
    }

    public static Long e(SQLiteDatabase sQLiteDatabase, pv pvVar) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pvVar.a, String.valueOf(kv3.a(pvVar.c))));
        byte[] bArr = pvVar.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    public static String q(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append(((dv) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object r(Cursor cursor, f54 f54Var) {
        try {
            return f54Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase b() {
        b74 b74Var = this.o;
        Objects.requireNonNull(b74Var);
        d70 d70Var = this.q;
        long j = d70Var.j();
        while (true) {
            try {
                return b74Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (d70Var.j() >= this.r.c + j) {
                    throw new er4("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.o.close();
    }

    public final Object f(f54 f54Var) {
        SQLiteDatabase b = b();
        b.beginTransaction();
        try {
            Object apply = f54Var.apply(b);
            b.setTransactionSuccessful();
            return apply;
        } finally {
            b.endTransaction();
        }
    }

    public final ArrayList j(SQLiteDatabase sQLiteDatabase, pv pvVar, int i) {
        ArrayList arrayList = new ArrayList();
        Long e = e(sQLiteDatabase, pvVar);
        if (e == null) {
            return arrayList;
        }
        r(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob", "experiment_ids_encrypted_list_blob", "pseudonymous_id_update_receiver_class_name"}, "context_id = ?", new String[]{e.toString()}, null, null, null, String.valueOf(i)), new gk0(this, arrayList, pvVar, (byte) 3));
        return arrayList;
    }

    public final void k(long j, wz2 wz2Var, String str) {
        f(new xi0(j, str, wz2Var));
    }

    public final Object l(fr4 fr4Var) {
        SQLiteDatabase b = b();
        d70 d70Var = this.q;
        long j = d70Var.j();
        while (true) {
            try {
                b.beginTransaction();
                try {
                    Object c = fr4Var.c();
                    b.setTransactionSuccessful();
                    return c;
                } finally {
                    b.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (d70Var.j() >= this.r.c + j) {
                    throw new er4("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
