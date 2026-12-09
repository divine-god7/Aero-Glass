package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ht1 {
    public final Context a;
    public final String b;
    public final q72 c;
    public final ah d;
    public final kh e;
    public final Looper f;
    public final int g;
    public final av6 h;
    public final mt1 i;

    public ht1(Context context, q72 q72Var, ah ahVar, gt1 gt1Var) {
        o35.u(context, "Null context is not permitted.");
        o35.u(q72Var, "Api must not be null.");
        o35.u(gt1Var, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        o35.u(applicationContext, "The provided context did not have an application context.");
        this.a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.b = attributionTag;
        this.c = q72Var;
        this.d = ahVar;
        this.f = gt1Var.b;
        this.e = new kh(q72Var, ahVar, attributionTag);
        mt1 f = mt1.f(applicationContext);
        this.i = f;
        this.g = f.h.getAndIncrement();
        this.h = gt1Var.a;
        jn5 jn5Var = f.m;
        jn5Var.sendMessage(jn5Var.obtainMessage(7, this));
    }

    public final ki0 a() {
        ki0 ki0Var = new ki0((byte) 7, false);
        Set set = Collections.EMPTY_SET;
        zp zpVar = (zp) ki0Var.p;
        if (zpVar == null) {
            zpVar = new zp(0);
            ki0Var.p = zpVar;
        }
        zpVar.addAll(set);
        Context context = this.a;
        ki0Var.r = context.getClass().getName();
        ki0Var.q = context.getPackageName();
        return ki0Var;
    }

    public final t67 b(int i, ls4 ls4Var) {
        ms4 ms4Var = new ms4();
        mt1 mt1Var = this.i;
        mt1Var.getClass();
        mt1Var.e(ms4Var, ls4Var.c, this);
        nm5 nm5Var = new nm5(new ym5(i, ls4Var, ms4Var, this.h), mt1Var.i.get(), this);
        jn5 jn5Var = mt1Var.m;
        jn5Var.sendMessage(jn5Var.obtainMessage(4, nm5Var));
        return ms4Var.a;
    }
}
