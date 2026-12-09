package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gk0 implements oe0, fr4, f54 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ gk0(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007f A[SYNTHETIC] */
    @Override // defpackage.f54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object apply(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 1228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gk0.apply(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.fr4
    public Object c() {
        byte b = this.o;
        Object obj = this.r;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case 1:
                mq0 mq0Var = (mq0) obj3;
                pv pvVar = (pv) obj2;
                ou ouVar = (ou) obj;
                h54 h54Var = mq0Var.d;
                h54Var.getClass();
                jv3 jv3Var = pvVar.c;
                String str = ouVar.a;
                String str2 = pvVar.a;
                if (Log.isLoggable("TRuntime.SQLiteEventStore", 3)) {
                    Log.d("TRuntime.SQLiteEventStore", "Storing event with priority=" + jv3Var + ", name=" + str + " for destination " + str2);
                }
                ((Long) h54Var.f(new gk0(h54Var, ouVar, pvVar, (byte) 2))).getClass();
                mq0Var.a.z(pvVar, 1, false);
                return null;
            default:
                yu yuVar = (yu) obj3;
                ArrayList arrayList = (ArrayList) obj2;
                pv pvVar2 = (pv) obj;
                h54 h54Var2 = (h54) yuVar.c;
                h54Var2.getClass();
                if (arrayList.iterator().hasNext()) {
                    String concat = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ".concat(h54.q(arrayList));
                    SQLiteDatabase b2 = h54Var2.b();
                    b2.beginTransaction();
                    try {
                        b2.compileStatement(concat).execute();
                        Cursor rawQuery = b2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                        while (rawQuery.moveToNext()) {
                            try {
                                h54Var2.k(rawQuery.getInt(0), wz2.t, rawQuery.getString(1));
                            } catch (Throwable th) {
                                rawQuery.close();
                                throw th;
                            }
                        }
                        rawQuery.close();
                        b2.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                        b2.setTransactionSuccessful();
                    } finally {
                        b2.endTransaction();
                    }
                }
                h54Var2.f(new e54(((d70) yuVar.g).j(), pvVar2));
                return null;
        }
    }

    @Override // defpackage.oe0
    public Object g(t67 t67Var) {
        ms4 ms4Var = (ms4) this.p;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.q;
        tz5 tz5Var = (tz5) this.r;
        if (t67Var.j()) {
            ms4Var.b(t67Var.h());
        } else if (t67Var.g() != null) {
            ms4Var.a(t67Var.g());
        } else if (atomicBoolean.getAndSet(true)) {
            tz5Var.i();
        }
        return dh6.h(null);
    }
}
