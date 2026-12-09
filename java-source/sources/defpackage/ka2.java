package defpackage;

import com.siddastic.launcher.core.database.LauncherDatabase_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ka2 {
    public final LauncherDatabase_Impl a;
    public final h35 b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final AtomicInteger e;
    public final oc0 f;
    public final oc0 g;
    public final Object h;

    public ka2(LauncherDatabase_Impl launcherDatabase_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.a = launcherDatabase_Impl;
        h35 h35Var = new h35(launcherDatabase_Impl, linkedHashMap, linkedHashMap2, strArr, launcherDatabase_Impl.j, new o(1, this, ka2.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, (byte) 2));
        this.b = h35Var;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        this.e = new AtomicInteger(0);
        this.f = new oc0(this, (byte) 24);
        this.g = new oc0(this, (byte) 25);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.h = new Object();
        h35Var.k = new e9(this, (byte) 11);
    }

    public final void a() {
        if (((AtomicBoolean) this.a.g.q).get()) {
            return;
        }
        h35 h35Var = this.b;
        h35Var.getClass();
        this.f.getClass();
        oc0 oc0Var = this.g;
        oc0Var.getClass();
        if (h35Var.j.compareAndSet(false, true)) {
            me0 me0Var = h35Var.a.a;
            ne0 ne0Var = null;
            if (me0Var != null) {
                kp0.M(me0Var, new wh0(wh0.p), new h9(h35Var, oc0Var, ne0Var, (byte) 17), 2);
            } else {
                x92.g0("coroutineScope");
                throw null;
            }
        }
    }

    public final Object b(rq4 rq4Var) {
        x92.f0(this.a);
        Object e = this.b.e(rq4Var);
        return e == bi0.o ? e : t45.a;
    }
}
