package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g17 {
    public static final Object g = new Object();
    public static g17 h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile jn5 c;
    public final k44 d;
    public final short e;
    public final int f;

    public g17(Context context, Looper looper) {
        sz6 sz6Var = new sz6(this);
        this.b = context.getApplicationContext();
        jn5 jn5Var = new jn5(looper, sz6Var);
        Looper.getMainLooper();
        this.c = jn5Var;
        this.d = k44.l();
        this.e = (short) 5000;
        this.f = 300000;
    }

    public static g17 a(Context context) {
        g17 g17Var;
        synchronized (g) {
            try {
                g17Var = h;
                if (g17Var == null) {
                    g17Var = new g17(context.getApplicationContext(), context.getMainLooper());
                    h = g17Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return g17Var;
    }

    public final ed0 b(jv6 jv6Var, r56 r56Var, String str, Executor executor) {
        ed0 ed0Var;
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            try {
                hx6 hx6Var = (hx6) hashMap.get(jv6Var);
                if (executor == null) {
                    executor = null;
                }
                if (hx6Var == null) {
                    hx6Var = new hx6(this, jv6Var);
                    hx6Var.o.put(r56Var, r56Var);
                    ed0Var = hx6Var.a(str, executor);
                    hashMap.put(jv6Var, hx6Var);
                } else {
                    this.c.removeMessages(0, jv6Var);
                    if (hx6Var.o.containsKey(r56Var)) {
                        String jv6Var2 = jv6Var.toString();
                        StringBuilder sb = new StringBuilder(jv6Var2.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(jv6Var2);
                        throw new IllegalStateException(sb.toString());
                    }
                    hx6Var.o.put(r56Var, r56Var);
                    byte b = hx6Var.p;
                    if (b == 1) {
                        r56Var.onServiceConnected(hx6Var.t, hx6Var.r);
                    } else if (b == 2) {
                        ed0Var = hx6Var.a(str, executor);
                    }
                    ed0Var = null;
                }
                if (hx6Var.q) {
                    return ed0.t;
                }
                if (ed0Var == null) {
                    ed0Var = new ed0(-1, null, null);
                }
                return ed0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str, ServiceConnection serviceConnection, boolean z) {
        jv6 jv6Var = new jv6(str, z);
        o35.u(serviceConnection, "ServiceConnection must not be null");
        HashMap hashMap = this.a;
        synchronized (hashMap) {
            try {
                hx6 hx6Var = (hx6) hashMap.get(jv6Var);
                if (hx6Var == null) {
                    String jv6Var2 = jv6Var.toString();
                    StringBuilder sb = new StringBuilder(jv6Var2.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(jv6Var2);
                    throw new IllegalStateException(sb.toString());
                }
                if (!hx6Var.o.containsKey(serviceConnection)) {
                    String jv6Var3 = jv6Var.toString();
                    StringBuilder sb2 = new StringBuilder(jv6Var3.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(jv6Var3);
                    throw new IllegalStateException(sb2.toString());
                }
                hx6Var.o.remove(serviceConnection);
                if (hx6Var.o.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, jv6Var), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
