package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ks6 implements Runnable {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;
    public final /* synthetic */ k57 r;
    public final /* synthetic */ boolean s;
    public final /* synthetic */ hv6 t;
    public final /* synthetic */ Object u;

    public ks6(hv6 hv6Var, String str, String str2, k57 k57Var, boolean z, c26 c26Var) {
        this.p = str;
        this.q = str2;
        this.r = k57Var;
        this.s = z;
        this.u = c26Var;
        this.t = hv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vy6 vy6Var;
        hd6 hd6Var;
        AtomicReference atomicReference;
        hv6 hv6Var;
        hd6 hd6Var2;
        switch (this.o) {
            case u42.s /* 0 */:
                String str = this.q;
                String str2 = this.p;
                c26 c26Var = (c26) this.u;
                hv6 hv6Var2 = this.t;
                ui6 ui6Var = (ui6) hv6Var2.o;
                Bundle bundle = new Bundle();
                try {
                    try {
                        hd6Var = hv6Var2.r;
                    } catch (RemoteException e) {
                        e = e;
                    }
                    if (hd6Var == null) {
                        gf6 gf6Var = ui6Var.t;
                        ui6.m(gf6Var);
                        gf6Var.t.c("Failed to get user properties; not connected to service", str2, str);
                        vy6Var = ui6Var.w;
                        ui6.k(vy6Var);
                        vy6Var.M0(c26Var, bundle);
                        return;
                    }
                    List<ky6> x = hd6Var.x(str2, str, this.s, this.r);
                    String[] strArr = vy6.u;
                    Bundle bundle2 = new Bundle();
                    if (x != null) {
                        for (ky6 ky6Var : x) {
                            String str3 = ky6Var.s;
                            String str4 = ky6Var.p;
                            if (str3 != null) {
                                bundle2.putString(str4, str3);
                            } else {
                                Long l = ky6Var.r;
                                if (l != null) {
                                    bundle2.putLong(str4, l.longValue());
                                } else {
                                    Double d = ky6Var.u;
                                    if (d != null) {
                                        bundle2.putDouble(str4, d.doubleValue());
                                    }
                                }
                            }
                        }
                    }
                    try {
                        hv6Var2.f0();
                        vy6 vy6Var2 = ui6Var.w;
                        ui6.k(vy6Var2);
                        vy6Var2.M0(c26Var, bundle2);
                        return;
                    } catch (RemoteException e2) {
                        e = e2;
                        bundle = bundle2;
                        gf6 gf6Var2 = ui6Var.t;
                        ui6.m(gf6Var2);
                        gf6Var2.t.c("Failed to get user properties; remote exception", str2, e);
                        vy6Var = ui6Var.w;
                        ui6.k(vy6Var);
                        vy6Var.M0(c26Var, bundle);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bundle = bundle2;
                        vy6 vy6Var3 = ui6Var.w;
                        ui6.k(vy6Var3);
                        vy6Var3.M0(c26Var, bundle);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            default:
                AtomicReference atomicReference2 = (AtomicReference) this.u;
                synchronized (atomicReference2) {
                    try {
                        try {
                            hv6Var = this.t;
                            hd6Var2 = hv6Var.r;
                        } catch (RemoteException e3) {
                            gf6 gf6Var3 = ((ui6) this.t.o).t;
                            ui6.m(gf6Var3);
                            gf6Var3.t.d("(legacy) Failed to get user properties; remote exception", null, this.p, e3);
                            ((AtomicReference) this.u).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.u;
                        }
                        if (hd6Var2 == null) {
                            gf6 gf6Var4 = ((ui6) hv6Var.o).t;
                            ui6.m(gf6Var4);
                            gf6Var4.t.d("(legacy) Failed to get user properties; not connected to service", null, this.p, this.q);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            atomicReference2.set(hd6Var2.x(this.p, this.q, this.s, this.r));
                        } else {
                            atomicReference2.set(hd6Var2.h(null, this.p, this.q, this.s));
                        }
                        hv6Var.f0();
                        atomicReference = (AtomicReference) this.u;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th3) {
                        ((AtomicReference) this.u).notify();
                        throw th3;
                    }
                }
        }
    }

    public ks6(hv6 hv6Var, AtomicReference atomicReference, String str, String str2, k57 k57Var, boolean z) {
        this.u = atomicReference;
        this.p = str;
        this.q = str2;
        this.r = k57Var;
        this.s = z;
        this.t = hv6Var;
    }
}
