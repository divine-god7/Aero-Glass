package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class he implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ he(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = i;
        this.s = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        Object obj = this.s;
        final int i = this.p;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((ke) obj3).s((i22) obj2, i, (AppWidgetProviderInfo) obj);
                return;
            default:
                final yu yuVar = (yu) obj3;
                final pv pvVar = (pv) obj2;
                Runnable runnable = (Runnable) obj;
                h54 h54Var = (h54) yuVar.f;
                byte b2 = 1;
                try {
                    try {
                        h54 h54Var2 = (h54) yuVar.c;
                        Objects.requireNonNull(h54Var2);
                        h54Var.l(new o55(h54Var2, b2));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) yuVar.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            h54Var.l(new fr4() { // from class: p55
                                @Override // defpackage.fr4
                                public final Object c() {
                                    ((ki0) yu.this.d).z(pvVar, i + 1, false);
                                    return null;
                                }
                            });
                        } else {
                            yuVar.a(pvVar, i);
                        }
                    } catch (er4 unused) {
                        ((ki0) yuVar.d).z(pvVar, i + 1, false);
                    }
                    runnable.run();
                    return;
                } catch (Throwable th) {
                    runnable.run();
                    throw th;
                }
        }
    }
}
