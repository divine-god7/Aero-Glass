package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ed6 implements Runnable {
    public final /* synthetic */ byte o = 2;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public ed6(ld6 ld6Var, nc6 nc6Var, long j) {
        this.q = nc6Var;
        this.p = j;
        Objects.requireNonNull(ld6Var);
        this.r = ld6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        long j = this.p;
        Object obj = this.r;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ld6 ld6Var = (ld6) obj;
                ld6Var.W((nc6) obj2, false, j);
                ld6Var.s = null;
                hv6 o = ((ui6) ld6Var.o).o();
                o.G();
                o.S();
                o.g0(new m30(o, (nc6) null));
                return;
            case 1:
                mr6 mr6Var = (mr6) obj2;
                mr6Var.t0("fetch_sgtm_batches", j);
                qw6 qw6Var = (qw6) obj;
                if (qw6Var == null) {
                    mr6Var.q0("bundles_count_scheduled_for_upload", Collections.singletonMap("sgtm_client_failed_fetch", 1));
                    return;
                }
                List list = qw6Var.o;
                if (list.isEmpty()) {
                    return;
                }
                mr6Var.q0("bundles_count_scheduled_for_upload", Collections.singletonMap("sgtm_client_fetched_batches", Integer.valueOf(list.size())));
                return;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((pm5) obj2).run();
                u53 u53Var = (u53) obj;
                u53Var.getClass();
                k35 k35Var = new k35(Executors.callable(this, null));
                s53 s53Var = new s53(k35Var, u53Var.p.schedule(k35Var, j, TimeUnit.MINUTES));
                s53Var.a(new dw0((Object) s53Var, (byte) 17), kw0.o);
                return;
            default:
                w57 w57Var = (w57) obj2;
                px6 px6Var = px6.L1;
                h56 h56Var = (h56) obj;
                HashMap hashMap = w57Var.j;
                if (!hashMap.containsKey(px6Var)) {
                    zv5 zv5Var = new zv5();
                    t77 t77Var = new t77();
                    if (!zv5Var.isEmpty()) {
                        kp.k();
                        throw null;
                    }
                    t77Var.q = zv5Var;
                    hashMap.put(px6Var, t77Var);
                }
                t77 t77Var2 = (t77) hashMap.get(px6Var);
                Long valueOf = Long.valueOf(j);
                zv5 zv5Var2 = t77Var2.q;
                Collection collection = (Collection) zv5Var2.get(h56Var);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        throw new AssertionError("New Collection violated the Collection spec");
                    }
                    zv5Var2.put(h56Var, arrayList);
                } else {
                    collection.add(valueOf);
                }
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (w57Var.d(px6Var, elapsedRealtime)) {
                    w57Var.i.put(px6Var, Long.valueOf(elapsedRealtime));
                    x06.a(1, new dw0(w57Var));
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ed6(w57 w57Var, h56 h56Var, long j) {
        px6 px6Var = px6.p;
        this.q = w57Var;
        this.r = h56Var;
        this.p = j;
    }

    public /* synthetic */ ed6(mr6 mr6Var, long j, qw6 qw6Var) {
        this.q = mr6Var;
        this.p = j;
        this.r = qw6Var;
    }

    public ed6(l47 l47Var, pm5 pm5Var, u53 u53Var, long j) {
        this.q = pm5Var;
        this.r = u53Var;
        this.p = j;
    }
}
