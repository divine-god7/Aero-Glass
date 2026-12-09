package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.install.zza;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g9 extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case u42.s /* 0 */:
                context.getClass();
                intent.getClass();
                ((zv3) this.b).c(t45.a);
                return;
            default:
                a06 a06Var = (a06) this.b;
                boolean equals = context.getPackageName().equals(intent.getStringExtra("package.name"));
                n13 n13Var = a06Var.a;
                if (!equals) {
                    n13Var.r("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
                    return;
                }
                n13Var.r("List of extras in received intent:", new Object[0]);
                for (String str : intent.getExtras().keySet()) {
                    a06Var.a.r("Key: %s; value: %s", str, intent.getExtras().get(str));
                }
                zza a = zza.a(intent, a06Var.a);
                a06Var.a.r("ListenerRegistryBroadcastReceiver.onReceive: %s", a);
                synchronized (a06Var) {
                    Iterator it = new HashSet(a06Var.d).iterator();
                    while (it.hasNext()) {
                        ((cs3) ((h82) it.next())).a(a);
                    }
                }
                return;
        }
    }
}
