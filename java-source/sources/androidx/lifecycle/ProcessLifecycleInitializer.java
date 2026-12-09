package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.e72;
import defpackage.kp;
import defpackage.qq2;
import defpackage.s31;
import defpackage.sk;
import defpackage.sv3;
import defpackage.tq2;
import defpackage.tv3;
import defpackage.uq2;
import java.util.HashSet;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ProcessLifecycleInitializer implements e72 {
    @Override // defpackage.e72
    public final List a() {
        return s31.o;
    }

    @Override // defpackage.e72
    public final Object b(Context context) {
        context.getClass();
        sk n = sk.n(context);
        n.getClass();
        if (!((HashSet) n.p).contains(ProcessLifecycleInitializer.class)) {
            kp.w("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!uq2.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new tq2());
        }
        tv3 tv3Var = tv3.v;
        tv3Var.getClass();
        tv3Var.s = new Handler();
        tv3Var.t.d(qq2.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new sv3(tv3Var));
        return tv3Var;
    }
}
