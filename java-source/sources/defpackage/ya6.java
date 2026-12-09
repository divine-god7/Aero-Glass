package defpackage;

import android.content.Context;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ya6 implements ib6, q06, y11, bq4, n47 {
    public static final /* synthetic */ ya6 p = new ya6(1);
    public static final /* synthetic */ ya6 q = new ya6(2);
    public static final /* synthetic */ ya6 r = new ya6(3);
    public static final /* synthetic */ ya6 s = new ya6(5);
    public final /* synthetic */ byte o;

    public /* synthetic */ ya6(byte b) {
        this.o = b;
    }

    @Override // defpackage.y11
    public x11 a(Context context, String str, w11 w11Var) {
        x11 x11Var = new x11();
        x11Var.a = w11Var.b(context, str);
        int i = 1;
        int a = w11Var.a(context, str, true);
        x11Var.b = a;
        int i2 = x11Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                x11Var.c = i;
                return x11Var;
            }
        }
        if (i2 >= a) {
            i = -1;
        }
        x11Var.c = i;
        return x11Var;
    }

    @Override // defpackage.bq4
    public Object get() {
        Object obj = ow6.i;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(o14.b);
        return newSingleThreadScheduledExecutor instanceof u53 ? (u53) newSingleThreadScheduledExecutor : new u53(newSingleThreadScheduledExecutor);
    }

    @Override // defpackage.q06
    public Object zza() {
        switch (this.o) {
            case 1:
                List list = xc6.a;
                return (Boolean) vu5.a.get();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                List list2 = xc6.a;
                cu5.p.get();
                return (Long) du5.a.c(0, 10000L, "measurement.ad_id_cache_time").get();
            default:
                return new Boolean(((Boolean) qv5.a.get()).booleanValue());
        }
    }

    @Override // defpackage.ib6
    public void c(String str, String str2) {
    }
}
