package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pw6 implements bq4 {
    public final Context o;

    public pw6(Context context, byte b) {
        switch (b) {
            case 1:
                new ConcurrentHashMap();
                Object[] objArr = new Object[0];
                if (!(context != null)) {
                    throw new IllegalArgumentException(String.format("Context cannot be null", objArr));
                }
                this.o = context.getApplicationContext();
                return;
            default:
                this.o = context;
                return;
        }
    }

    @Override // defpackage.bq4
    public Object get() {
        Object obj = ow6.i;
        sh shVar = new sh();
        Context context = this.o;
        shVar.a = context;
        context.getClass();
        if (((bq4) shVar.b) == null) {
            shVar.b = ow6.l;
        }
        if (((bq4) shVar.c) == null) {
            shVar.c = eg6.a(new qn0((Context) shVar.a));
        }
        if (((qh6) shVar.d) == null) {
            shVar.d = new qh6((Object) shVar, (byte) 4);
        }
        if (((bq4) shVar.e) == null) {
            Context context2 = (Context) shVar.a;
            ArrayList arrayList = new ArrayList();
            f67 f67Var = new f67(new pw6(context2, (byte) 1));
            new ConcurrentHashMap();
            Collections.addAll(arrayList, f67Var, new l67());
            shVar.e = eg6.a(new kd1(arrayList));
        }
        if (((tz5) shVar.f) == null) {
            shVar.f = new tz5(shVar, (byte) 25);
        }
        return new ow6((Context) shVar.a, (bq4) shVar.b, (bq4) shVar.c, (qh6) shVar.d, (bq4) shVar.e, (tz5) shVar.f);
    }
}
