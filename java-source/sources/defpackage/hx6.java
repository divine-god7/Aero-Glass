package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hx6 implements ServiceConnection {
    public final HashMap o = new HashMap();
    public byte p = 2;
    public boolean q;
    public IBinder r;
    public final jv6 s;
    public ComponentName t;
    public final /* synthetic */ g17 u;

    public hx6(g17 g17Var, jv6 jv6Var) {
        this.u = g17Var;
        this.s = jv6Var;
    }

    public final ed0 a(String str, Executor executor) {
        try {
            Intent a = bt5.a(this.u.b, this.s);
            this.p = (byte) 3;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            if (Build.VERSION.SDK_INT >= 31) {
                StrictMode.setVmPolicy(g06.a(new StrictMode.VmPolicy.Builder(vmPolicy)).build());
            }
            try {
                g17 g17Var = this.u;
                k44 k44Var = g17Var.d;
                Context context = g17Var.b;
                jv6 jv6Var = this.s;
                boolean i0 = k44Var.i0(context, str, a, this, 4225, executor);
                this.q = i0;
                if (i0) {
                    g17Var.c.sendMessageDelayed(g17Var.c.obtainMessage(1, jv6Var), g17Var.f);
                    ed0 ed0Var = ed0.t;
                    StrictMode.setVmPolicy(vmPolicy);
                    return ed0Var;
                }
                this.p = (byte) 2;
                try {
                    g17Var.d.u(g17Var.b, this);
                } catch (IllegalArgumentException unused) {
                }
                ed0 ed0Var2 = new ed0(16, null, null);
                StrictMode.setVmPolicy(vmPolicy);
                return ed0Var2;
            } catch (Throwable th) {
                StrictMode.setVmPolicy(vmPolicy);
                throw th;
            }
        } catch (sr5 e) {
            return e.o;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        g17 g17Var = this.u;
        synchronized (g17Var.a) {
            try {
                g17Var.c.removeMessages(1, this.s);
                this.r = iBinder;
                this.t = componentName;
                Iterator it = this.o.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.p = (byte) 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        g17 g17Var = this.u;
        synchronized (g17Var.a) {
            try {
                g17Var.c.removeMessages(1, this.s);
                this.r = null;
                this.t = componentName;
                Iterator it = this.o.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.p = (byte) 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
