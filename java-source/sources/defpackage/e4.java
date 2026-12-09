package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e4 {
    public py a;
    public d86 b;
    public boolean c;
    public final Object d = new Object();
    public by5 e;
    public final Context f;
    public final long g;

    public e4(Context context) {
        o35.t(context);
        Context applicationContext = context.getApplicationContext();
        this.f = applicationContext != null ? applicationContext : context;
        this.c = false;
        this.g = -1L;
    }

    public static d4 a(Context context) {
        e4 e4Var = new e4(context);
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            e4Var.c();
            d4 e = e4Var.e();
            d(e, SystemClock.elapsedRealtime() - elapsedRealtime, null);
            return e;
        } finally {
        }
    }

    public static void d(d4 d4Var, long j, Throwable th) {
        if (Math.random() <= 0.0d) {
            HashMap hashMap = new HashMap();
            hashMap.put("app_context", "1");
            if (d4Var != null) {
                hashMap.put("limit_ad_tracking", true != d4Var.b ? "0" : "1");
                String str = d4Var.c;
                if (str != null) {
                    hashMap.put("ad_id_size", Integer.toString(str.length()));
                }
            }
            if (th != null) {
                hashMap.put("error", th.getClass().getName());
            }
            hashMap.put("tag", "AdvertisingIdClient");
            hashMap.put("time_spent", Long.toString(j));
            new wn5(hashMap).start();
        }
    }

    public final void b() {
        o35.s("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.f == null || this.a == null) {
                    return;
                }
                try {
                    if (this.c) {
                        k44.l().u(this.f, this.a);
                    }
                } catch (Throwable th) {
                    Log.i("AdvertisingIdClient", "AdvertisingIdClient unbindService failed.", th);
                }
                this.c = false;
                this.b = null;
                this.a = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        o35.s("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (this.c) {
                    b();
                }
                Context context = this.f;
                try {
                    context.getPackageManager().getPackageInfo("com.android.vending", 0);
                    int b = jt1.b.b(context, 12451000);
                    if (b != 0 && b != 2) {
                        throw new IOException("Google Play services not available");
                    }
                    py pyVar = new py();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    try {
                        if (!k44.l().i0(context, context.getClass().getName(), intent, pyVar, 1, null)) {
                            throw new IOException("Connection failure");
                        }
                        this.a = pyVar;
                        try {
                            IBinder a = pyVar.a();
                            int i = s56.d;
                            IInterface queryLocalInterface = a.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                            this.b = queryLocalInterface instanceof d86 ? (d86) queryLocalInterface : new c36(a);
                            this.c = true;
                        } catch (InterruptedException unused) {
                            throw new IOException("Interrupted exception");
                        } catch (Throwable th) {
                            throw new IOException(th);
                        }
                    } finally {
                        IOException iOException = new IOException(th);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                    throw new nt1((byte) 0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final d4 e() {
        d4 d4Var;
        o35.s("Calling this from your main thread can lead to deadlock");
        synchronized (this) {
            try {
                if (!this.c) {
                    synchronized (this.d) {
                        by5 by5Var = this.e;
                        if (by5Var == null || !by5Var.r) {
                            throw new IOException("AdvertisingIdClient is not connected.");
                        }
                    }
                    try {
                        c();
                        if (!this.c) {
                            throw new IOException("AdvertisingIdClient cannot reconnect.");
                        }
                    } catch (Exception e) {
                        throw new IOException("AdvertisingIdClient cannot reconnect.", e);
                    }
                }
                o35.t(this.a);
                o35.t(this.b);
                try {
                    c36 c36Var = (c36) this.b;
                    c36Var.getClass();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    boolean z = true;
                    Parcel a = c36Var.a(obtain, 1);
                    String readString = a.readString();
                    a.recycle();
                    c36 c36Var2 = (c36) this.b;
                    c36Var2.getClass();
                    Parcel obtain2 = Parcel.obtain();
                    obtain2.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    int i = h06.a;
                    obtain2.writeInt(1);
                    Parcel a2 = c36Var2.a(obtain2, 2);
                    if (a2.readInt() == 0) {
                        z = false;
                    }
                    a2.recycle();
                    d4Var = new d4((byte) 0, readString, z);
                } catch (RemoteException e2) {
                    Log.i("AdvertisingIdClient", "GMS remote exception ", e2);
                    throw new IOException("Remote exception");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.d) {
            by5 by5Var2 = this.e;
            if (by5Var2 != null) {
                by5Var2.q.countDown();
                try {
                    this.e.join();
                } catch (InterruptedException unused) {
                }
            }
            long j = this.g;
            if (j > 0) {
                this.e = new by5(this, j);
            }
        }
        return d4Var;
    }

    public final void finalize() {
        b();
        super.finalize();
    }
}
