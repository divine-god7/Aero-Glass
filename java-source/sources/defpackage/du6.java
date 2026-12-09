package defpackage;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class du6 implements Runnable {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ du6(nk6 nk6Var, tz5 tz5Var, tz5 tz5Var2, Callable callable, ms4 ms4Var) {
        this.t = nk6Var;
        this.p = tz5Var;
        this.q = tz5Var2;
        this.r = callable;
        this.s = ms4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        hv6 hv6Var;
        hd6 hd6Var;
        vy6 vy6Var;
        hd6 hd6Var2;
        switch (this.o) {
            case u42.s /* 0 */:
                AtomicReference atomicReference2 = (AtomicReference) this.t;
                synchronized (atomicReference2) {
                    try {
                        try {
                            hv6Var = (hv6) this.s;
                            hd6Var = hv6Var.r;
                        } catch (RemoteException e) {
                            gf6 gf6Var = ((ui6) ((hv6) this.s).o).t;
                            ui6.m(gf6Var);
                            gf6Var.t.d("(legacy) Failed to get conditional properties; remote exception", null, (String) this.p, e);
                            ((AtomicReference) this.t).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.t;
                        }
                        if (hd6Var == null) {
                            gf6 gf6Var2 = ((ui6) hv6Var.o).t;
                            ui6.m(gf6Var2);
                            gf6Var2.t.d("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.p, (String) this.q);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            atomicReference2.set(hd6Var.m((String) this.p, (String) this.q, (k57) this.r));
                        } else {
                            atomicReference2.set(hd6Var.A(null, (String) this.p, (String) this.q));
                        }
                        hv6Var.f0();
                        atomicReference = (AtomicReference) this.t;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th) {
                        ((AtomicReference) this.t).notify();
                        throw th;
                    }
                }
            case 1:
                c26 c26Var = (c26) this.t;
                String str = (String) this.q;
                String str2 = (String) this.p;
                hv6 hv6Var2 = (hv6) this.s;
                ui6 ui6Var = (ui6) hv6Var2.o;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        hd6Var2 = hv6Var2.r;
                    } catch (RemoteException e2) {
                        gf6 gf6Var3 = ui6Var.t;
                        ui6.m(gf6Var3);
                        gf6Var3.t.d("Failed to get conditional properties; remote exception", str2, str, e2);
                    }
                    if (hd6Var2 != null) {
                        arrayList = vy6.O0(hd6Var2.m(str2, str, (k57) this.r));
                        hv6Var2.f0();
                        vy6Var = ui6Var.w;
                        ui6.k(vy6Var);
                        vy6Var.N0(c26Var, arrayList);
                        return;
                    }
                    gf6 gf6Var4 = ui6Var.t;
                    ui6.m(gf6Var4);
                    gf6Var4.t.c("Failed to get conditional properties; not connected to service", str2, str);
                    vy6Var = ui6Var.w;
                    ui6.k(vy6Var);
                    vy6Var.N0(c26Var, arrayList);
                    return;
                } catch (Throwable th2) {
                    vy6 vy6Var2 = ui6Var.w;
                    ui6.k(vy6Var2);
                    vy6Var2.N0(c26Var, arrayList);
                    throw th2;
                }
            default:
                nk6 nk6Var = (nk6) this.t;
                tz5 tz5Var = (tz5) this.p;
                tz5 tz5Var2 = (tz5) this.q;
                Callable callable = (Callable) this.r;
                t67 t67Var = ((ms4) this.s).a;
                AtomicBoolean atomicBoolean = nk6Var.c;
                t67 t67Var2 = (t67) tz5Var.p;
                try {
                    if (t67Var2.i()) {
                        tz5Var2.i();
                        return;
                    }
                    try {
                        if (!atomicBoolean.get()) {
                            nk6Var.b();
                            atomicBoolean.set(true);
                        }
                        if (t67Var2.i()) {
                            tz5Var2.i();
                            return;
                        }
                        Object call = callable.call();
                        if (t67Var2.i()) {
                            tz5Var2.i();
                            return;
                        } else {
                            t67Var.l(call);
                            return;
                        }
                    } catch (RuntimeException e3) {
                        throw new x43("Internal error has occurred when executing ML Kit tasks", e3);
                    }
                } catch (Exception e4) {
                    if (t67Var2.i()) {
                        tz5Var2.i();
                        return;
                    } else {
                        t67Var.n(e4);
                        return;
                    }
                }
        }
    }

    public du6(hv6 hv6Var, String str, String str2, k57 k57Var, c26 c26Var) {
        this.p = str;
        this.q = str2;
        this.r = k57Var;
        this.t = c26Var;
        this.s = hv6Var;
    }

    public du6(hv6 hv6Var, AtomicReference atomicReference, String str, String str2, k57 k57Var) {
        this.t = atomicReference;
        this.p = str;
        this.q = str2;
        this.r = k57Var;
        this.s = hv6Var;
    }
}
