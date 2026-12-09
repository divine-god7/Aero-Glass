package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class a06 {
    public final n13 a;
    public final IntentFilter b;
    public final Context c;
    public final HashSet d;
    public g9 e;

    public a06(Context context) {
        n13 n13Var = new n13("AppUpdateListenerRegistry");
        IntentFilter intentFilter = new IntentFilter("com.google.android.play.core.install.ACTION_INSTALL_STATUS");
        this.d = new HashSet();
        this.e = null;
        this.a = n13Var;
        this.b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext != null ? applicationContext : context;
    }

    public final void a() {
        g9 g9Var;
        HashSet hashSet = this.d;
        boolean isEmpty = hashSet.isEmpty();
        Context context = this.c;
        if (!isEmpty && this.e == null) {
            g9 g9Var2 = new g9(this, (byte) 1);
            this.e = g9Var2;
            int i = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.b;
            if (i >= 33) {
                context.registerReceiver(g9Var2, intentFilter, 2);
            } else {
                context.registerReceiver(g9Var2, intentFilter);
            }
        }
        if (!hashSet.isEmpty() || (g9Var = this.e) == null) {
            return;
        }
        context.unregisterReceiver(g9Var);
        this.e = null;
    }
}
