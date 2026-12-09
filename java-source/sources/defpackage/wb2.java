package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wb2 {
    public static final /* synthetic */ ad2[] d = {new mw3(i30.o, wb2.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0)};
    public final String a;
    public final ThreadLocal b;
    public final gu3 c;

    public wb2(Context context, String str) {
        gu3 gu3Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        tz5 tz5Var = new tz5(new bg1(this) { // from class: vb2
            public final /* synthetic */ wb2 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                byte b2 = b;
                wb2 wb2Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        fi0 fi0Var = (fi0) obj;
                        fi0Var.getClass();
                        Log.w(fz3.a(wb2.class).c(), "CorruptionException in " + wb2Var.a + " DataStore running in process " + Process.myPid(), fi0Var);
                        return new m83(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        return w70.Q(hg4.a(context2, wb2Var.a));
                }
            }
        }, (byte) 10);
        final byte b2 = 1;
        bg1 bg1Var = new bg1(this) { // from class: vb2
            public final /* synthetic */ wb2 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                byte b22 = b2;
                wb2 wb2Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        fi0 fi0Var = (fi0) obj;
                        fi0Var.getClass();
                        Log.w(fz3.a(wb2.class).c(), "CorruptionException in " + wb2Var.a + " DataStore running in process " + Process.myPid(), fi0Var);
                        return new m83(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        return w70.Q(hg4.a(context2, wb2Var.a));
                }
            }
        };
        lq0 lq0Var = vw0.a;
        bq0 bq0Var = bq0.q;
        zp4 a = aq4.a();
        bq0Var.getClass();
        me0 c = n63.c(w70.Z(bq0Var, a));
        hu3 hu3Var = new hu3(str, tz5Var, bg1Var, c);
        d[0].getClass();
        gu3 gu3Var2 = hu3Var.c;
        if (gu3Var2 == null) {
            synchronized (hu3Var.b) {
                try {
                    if (hu3Var.c == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        List list = (List) bg1Var.k(applicationContext);
                        qq3 qq3Var = new qq3((Object) applicationContext, (Object) hu3Var, (byte) 2);
                        hu3Var.c = new gu3(new gu3(new ep0(new k71(o63.x, new j1((byte) 20), new e9(qq3Var, (byte) 21)), w70.Q(new h9(list, null, (byte) 4)), tz5Var, c)));
                    }
                    gu3Var = hu3Var.c;
                    gu3Var.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            gu3Var2 = gu3Var;
        }
        this.c = gu3Var2;
    }
}
