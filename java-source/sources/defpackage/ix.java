package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ix {
    public static final j61[] L = new j61[0];
    public r56 A;
    public final fx C;
    public final gx D;
    public final short E;
    public final String F;
    public volatile String G;
    public d4 p;
    public final Context q;
    public final g17 r;
    public final jt1 s;
    public final xx5 t;
    public zn5 w;
    public hx x;
    public IInterface y;
    public volatile String o = null;
    public final Object u = new Object();
    public final Object v = new Object();
    public final ArrayList z = new ArrayList();
    public byte B = 1;
    public ed0 H = null;
    public boolean I = false;
    public volatile ok6 J = null;
    public final AtomicInteger K = new AtomicInteger(0);

    /* JADX WARN: Multi-variable type inference failed */
    public ix(Context context, Looper looper, g17 g17Var, jt1 jt1Var, int i, fx fxVar, gx gxVar, String str) {
        o35.u(context, "Context must not be null");
        this.q = context;
        o35.u(looper, "Looper must not be null");
        o35.u(g17Var, "Supervisor must not be null");
        this.r = g17Var;
        o35.u(jt1Var, "API availability must not be null");
        this.s = jt1Var;
        this.t = new xx5(this, looper);
        this.E = i;
        this.C = fxVar;
        this.D = gxVar;
        this.F = str;
    }

    public final void b(tz5 tz5Var) {
        ((em5) tz5Var.p).p.m.post(new dw0((Object) tz5Var, (byte) 3));
    }

    public final void c(String str) {
        this.o = str;
        n();
    }

    public int d() {
        return 12451000;
    }

    public final boolean e() {
        boolean z;
        synchronized (this.u) {
            byte b = this.B;
            z = true;
            if (b != 2 && b != 3) {
                z = false;
            }
        }
        return z;
    }

    public final j61[] f() {
        ok6 ok6Var = this.J;
        if (ok6Var == null) {
            return null;
        }
        return ok6Var.p;
    }

    public final void g() {
        if (!isConnected() || this.p == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
    }

    public final void h(hx hxVar) {
        this.x = hxVar;
        x(2, null);
    }

    public final String i() {
        return this.o;
    }

    public final boolean isConnected() {
        boolean z;
        synchronized (this.u) {
            z = this.B == 4;
        }
        return z;
    }

    public boolean j() {
        return false;
    }

    public final void k(d32 d32Var, Set set) {
        Bundle q = q();
        String str = this.G;
        short s = this.E;
        int i = jt1.a;
        Scope[] scopeArr = pi1.C;
        Bundle bundle = new Bundle();
        j61[] j61VarArr = pi1.D;
        pi1 pi1Var = new pi1(6, s, i, null, null, scopeArr, bundle, null, j61VarArr, j61VarArr, true, 0, false, str);
        pi1Var.r = this.q.getPackageName();
        pi1Var.u = q;
        if (set != null) {
            pi1Var.t = (Scope[]) set.toArray(new Scope[0]);
        }
        if (j()) {
            Account o = o();
            if (o == null) {
                o = new Account("<<default account>>", "com.google");
            }
            pi1Var.v = o;
            if (d32Var != null) {
                pi1Var.s = d32Var.asBinder();
            }
        }
        pi1Var.w = L;
        pi1Var.x = p();
        if (this instanceof ln5) {
            pi1Var.A = true;
        }
        try {
            try {
                synchronized (this.v) {
                    try {
                        zn5 zn5Var = this.w;
                        if (zn5Var != null) {
                            zn5Var.a(new b36(this, this.K.get()), pi1Var);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } finally {
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                int i2 = this.K.get();
                c86 c86Var = new c86(this, 8, null, null);
                xx5 xx5Var = this.t;
                xx5Var.sendMessage(xx5Var.obtainMessage(1, i2, -1, c86Var));
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            int i3 = this.K.get();
            xx5 xx5Var2 = this.t;
            xx5Var2.sendMessage(xx5Var2.obtainMessage(6, i3, 3));
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    public final void l() {
        int b = this.s.b(this.q, d());
        if (b == 0) {
            h(new tz5(this));
            return;
        }
        x(1, null);
        this.x = new tz5(this);
        int i = this.K.get();
        xx5 xx5Var = this.t;
        xx5Var.sendMessage(xx5Var.obtainMessage(3, i, b, null));
    }

    public IInterface m(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return queryLocalInterface instanceof vm5 ? (vm5) queryLocalInterface : new vm5(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 0);
    }

    public final void n() {
        this.K.incrementAndGet();
        ArrayList arrayList = this.z;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    tn5 tn5Var = (tn5) arrayList.get(i);
                    synchronized (tn5Var) {
                        tn5Var.a = null;
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.v) {
            this.w = null;
        }
        x(1, null);
    }

    public Account o() {
        return null;
    }

    public j61[] p() {
        return L;
    }

    public Bundle q() {
        return new Bundle();
    }

    public Set r() {
        return Collections.EMPTY_SET;
    }

    public final IInterface s() {
        IInterface iInterface;
        synchronized (this.u) {
            try {
                if (this.B == 5) {
                    throw new DeadObjectException();
                }
                if (!isConnected()) {
                    throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
                }
                IInterface iInterface2 = this.y;
                o35.u(iInterface2, "Client is connected but service is null");
                iInterface = iInterface2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    public String t() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    public String u() {
        return "com.google.android.gms.signin.service.START";
    }

    public boolean v() {
        return d() >= 211700000;
    }

    public final /* synthetic */ boolean w(int i, int i2, IInterface iInterface) {
        synchronized (this.u) {
            try {
                if (this.B != i) {
                    return false;
                }
                x(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x(int i, IInterface iInterface) {
        d4 d4Var;
        o35.n((i == 4) == (iInterface != null));
        synchronized (this.u) {
            try {
                this.B = i;
                this.y = iInterface;
                Bundle bundle = null;
                if (i == 1) {
                    r56 r56Var = this.A;
                    if (r56Var != null) {
                        g17 g17Var = this.r;
                        String str = this.p.c;
                        o35.t(str);
                        this.p.getClass();
                        if (this.F == null) {
                            this.q.getClass();
                        }
                        g17Var.c(str, r56Var, this.p.b);
                        this.A = null;
                    }
                } else if (i == 2 || i == 3) {
                    r56 r56Var2 = this.A;
                    if (r56Var2 != null && (d4Var = this.p) != null) {
                        String str2 = d4Var.c;
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 70 + "com.google.android.gms".length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(str2);
                        sb.append(" on com.google.android.gms");
                        Log.e("GmsClient", sb.toString());
                        g17 g17Var2 = this.r;
                        String str3 = this.p.c;
                        o35.t(str3);
                        this.p.getClass();
                        if (this.F == null) {
                            this.q.getClass();
                        }
                        g17Var2.c(str3, r56Var2, this.p.b);
                        this.K.incrementAndGet();
                    }
                    r56 r56Var3 = new r56(this, this.K.get());
                    this.A = r56Var3;
                    String u = u();
                    boolean v = v();
                    this.p = new d4((byte) 2, u, v);
                    if (v && d() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.p.c)));
                    }
                    g17 g17Var3 = this.r;
                    String str4 = this.p.c;
                    o35.t(str4);
                    this.p.getClass();
                    String str5 = this.F;
                    if (str5 == null) {
                        str5 = this.q.getClass().getName();
                    }
                    ed0 b = g17Var3.b(new jv6(str4, this.p.b), r56Var3, str5, null);
                    if (!(b.p == 0)) {
                        String str6 = this.p.c;
                        StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 34 + "com.google.android.gms".length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(str6);
                        sb2.append(" on com.google.android.gms");
                        Log.w("GmsClient", sb2.toString());
                        int i2 = b.p;
                        if (i2 == -1) {
                            i2 = 16;
                        }
                        if (b.q != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", b.q);
                        }
                        int i3 = this.K.get();
                        bb6 bb6Var = new bb6(this, i2, bundle);
                        xx5 xx5Var = this.t;
                        xx5Var.sendMessage(xx5Var.obtainMessage(7, i3, -1, bb6Var));
                    }
                } else if (i == 4) {
                    o35.t(iInterface);
                    IInterface iInterface2 = iInterface;
                    System.currentTimeMillis();
                }
            } finally {
            }
        }
    }
}
