package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class o55 implements fr4 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ h54 p;

    public /* synthetic */ o55(h54 h54Var, byte b) {
        this.o = b;
        this.p = h54Var;
    }

    @Override // defpackage.fr4
    public final Object c() {
        SQLiteDatabase b;
        byte b2 = this.o;
        h54 h54Var = this.p;
        switch (b2) {
            case u42.s /* 0 */:
                h54Var.getClass();
                int i = z60.e;
                m40 m40Var = new m40();
                m40Var.p = null;
                m40Var.q = new ArrayList();
                m40Var.r = null;
                m40Var.o = "";
                HashMap hashMap = new HashMap();
                b = h54Var.b();
                b.beginTransaction();
                try {
                    z60 z60Var = (z60) h54.r(b.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new gk0(h54Var, hashMap, m40Var, (byte) 4));
                    b.setTransactionSuccessful();
                    return z60Var;
                } finally {
                }
            default:
                long j = h54Var.p.j() - h54Var.r.d;
                b = h54Var.b();
                b.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(j)};
                    Cursor rawQuery = b.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            h54Var.k(rawQuery.getInt(0), wz2.q, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = b.delete("events", "timestamp_ms < ?", strArr);
                    b.setTransactionSuccessful();
                    b.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
        }
    }
}
