package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c13 implements v57 {
    public long a;
    public final Object b;
    public final Object c;

    public c13(da6 da6Var, String str, long j) {
        this.c = da6Var;
        o35.q(str);
        this.b = str;
        this.a = da6Var.n0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j)}, -1L);
    }

    public void a(long j, long j2) {
        ((b75) this.b).a(Float.intBitsToFloat((int) (j2 >> 32)), j);
        ((b75) this.c).a(Float.intBitsToFloat((int) (j2 & 4294967295L)), j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public List b() {
        ArrayList arrayList;
        da6 da6Var = (da6) this.c;
        ArrayList arrayList2 = new ArrayList();
        String str = (String) this.b;
        Cursor cursor = null;
        try {
            try {
                cursor = da6Var.K0().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime", "elapsed_time"}, "app_id = ? and rowid > ?", new String[]{str, String.valueOf(this.a)}, null, null, "rowid", "1000");
                if (cursor.moveToFirst()) {
                    do {
                        long j = cursor.getLong(0);
                        long j2 = cursor.getLong(3);
                        boolean z = cursor.getLong(5) == 1;
                        long j3 = cursor.getLong(6);
                        byte[] blob = cursor.getBlob(4);
                        if (j > this.a) {
                            this.a = j;
                        }
                        try {
                            wm6 wm6Var = (wm6) hy6.D0(an6.J(), blob);
                            String string = cursor.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            wm6Var.o(string);
                            long j4 = cursor.getLong(2);
                            wm6Var.c();
                            ((an6) wm6Var.p).Q(j4);
                            wm6Var.c();
                            ((an6) wm6Var.p).t(j3);
                            arrayList2.add(new v96(j, j2, z, (an6) wm6Var.e()));
                        } catch (IOException e) {
                            da6Var.d().t.c("Data loss. Failed to merge raw event. appId", gf6.V(str), e);
                        }
                    } while (cursor.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (SQLiteException e2) {
            da6Var.d().t.c("Data loss. Error querying raw events batch. appId", gf6.V(str), e2);
            arrayList = arrayList2;
        }
        return arrayList;
    }

    @Override // defpackage.v57
    public h77 zza() {
        nk6 nk6Var = (nk6) this.b;
        nx6 nx6Var = (nx6) this.c;
        long j = this.a;
        q71 q71Var = new q71();
        q71Var.c = fx6.p;
        au6 au6Var = new au6((byte) 6);
        au6Var.r = nk6Var.e.a();
        au6Var.p = nx6Var;
        au6Var.q = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        q71Var.e = new a37(au6Var);
        return new h77(q71Var, 0);
    }

    public c13(da6 da6Var, String str) {
        this.c = da6Var;
        o35.q(str);
        this.b = str;
        this.a = -1L;
    }

    public /* synthetic */ c13(nk6 nk6Var, nx6 nx6Var, long j) {
        this.b = nk6Var;
        this.c = nx6Var;
        this.a = j;
    }

    public c13() {
        this.b = new b75();
        this.c = new b75();
    }
}
