package defpackage;

import android.net.ConnectivityManager;
import android.view.Window;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jb2 implements dx0 {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public jb2(boolean z, ex0 ex0Var, ConnectivityManager connectivityManager, bc bcVar) {
        this.b = z;
        this.c = connectivityManager;
        this.d = bcVar;
    }

    @Override // defpackage.dx0
    public final void a() {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        boolean z = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Window window = (Window) obj2;
                if (z) {
                    WeakHashMap weakHashMap = nb2.a;
                    Integer num = (Integer) weakHashMap.get(window);
                    int intValue = (num != null ? num.intValue() : 1) - 1;
                    if (intValue <= 0) {
                        weakHashMap.remove(window);
                        ((tn4) ((m04) obj).p).j(1);
                        break;
                    } else {
                        weakHashMap.put(window, Integer.valueOf(intValue));
                        break;
                    }
                }
                break;
            default:
                if (z) {
                    try {
                        ConnectivityManager connectivityManager = (ConnectivityManager) obj2;
                        if (connectivityManager != null) {
                            connectivityManager.unregisterNetworkCallback((bc) obj);
                            break;
                        }
                    } catch (Throwable unused) {
                        return;
                    }
                }
                break;
        }
    }

    public jb2(boolean z, Window window, m04 m04Var) {
        this.b = z;
        this.c = window;
        this.d = m04Var;
    }
}
