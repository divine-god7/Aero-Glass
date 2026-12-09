package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xi0 implements ar0, f54, fr4 {
    public final /* synthetic */ Object o;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;

    public /* synthetic */ xi0(long j, Object obj, Object obj2) {
        this.o = obj;
        this.q = obj2;
        this.p = j;
    }

    @Override // defpackage.f54
    public Object apply(Object obj) {
        String str = (String) this.o;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        byte b = ((wz2) this.q).o;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
        try {
            boolean z = rawQuery.getCount() > 0;
            rawQuery.close();
            long j = this.p;
            if (z) {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(b)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(b));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // defpackage.fr4
    public Object c() {
        yu yuVar = (yu) this.o;
        pv pvVar = (pv) this.q;
        h54 h54Var = (h54) yuVar.c;
        long j = ((d70) yuVar.g).j() + this.p;
        h54Var.getClass();
        h54Var.f(new e54(j, pvVar));
        return null;
    }

    @Override // defpackage.ar0
    public void d(zw3 zw3Var) {
        ((yi0) zw3Var.get()).d((String) this.o, this.p, (kv) this.q);
    }

    public /* synthetic */ xi0(String str, long j, kv kvVar) {
        this.o = str;
        this.p = j;
        this.q = kvVar;
    }
}
