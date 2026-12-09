package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sz6 implements Handler.Callback {
    public final /* synthetic */ g17 a;

    public /* synthetic */ sz6(g17 g17Var) {
        this.a = g17Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            g17 g17Var = this.a;
            synchronized (g17Var.a) {
                try {
                    jv6 jv6Var = (jv6) message.obj;
                    hx6 hx6Var = (hx6) g17Var.a.get(jv6Var);
                    if (hx6Var != null && hx6Var.o.isEmpty()) {
                        if (hx6Var.q) {
                            jv6 jv6Var2 = hx6Var.s;
                            g17 g17Var2 = hx6Var.u;
                            g17Var2.c.removeMessages(1, jv6Var2);
                            g17Var2.d.u(g17Var2.b, hx6Var);
                            hx6Var.q = false;
                            hx6Var.p = (byte) 2;
                        }
                        g17Var.a.remove(jv6Var);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        g17 g17Var3 = this.a;
        synchronized (g17Var3.a) {
            try {
                jv6 jv6Var3 = (jv6) message.obj;
                hx6 hx6Var2 = (hx6) g17Var3.a.get(jv6Var3);
                if (hx6Var2 != null && hx6Var2.p == 3) {
                    String valueOf = String.valueOf(jv6Var3);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = hx6Var2.t;
                    if (componentName == null) {
                        jv6Var3.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        jv6Var3.getClass();
                        componentName = new ComponentName("com.google.android.gms", "unknown");
                    }
                    hx6Var2.onServiceDisconnected(componentName);
                }
            } finally {
            }
        }
        return true;
    }
}
