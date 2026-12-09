package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.provider.Settings;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xb implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ dc p;

    public /* synthetic */ xb(dc dcVar, byte b) {
        this.o = b;
        this.p = dcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        dc dcVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = dcVar.i;
                Context context = dcVar.a;
                gr4 gr4Var = dcVar.q;
                dcVar.i = i + 1;
                if (i == 0) {
                    ContentResolver contentResolver = dcVar.c;
                    contentResolver.registerContentObserver(Settings.System.CONTENT_URI, true, (cc) gr4Var.getValue());
                    Iterator it = dc.u.iterator();
                    while (it.hasNext()) {
                        contentResolver.registerContentObserver(Settings.Global.getUriFor((String) it.next()), false, (cc) gr4Var.getValue());
                    }
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
                    intentFilter.addAction("android.app.action.INTERRUPTION_FILTER_CHANGED");
                    o35.V(context, dcVar.r, intentFilter, dcVar.a(), 4);
                    if (av6.t.o(context) != null) {
                        dcVar.f.registerTorchCallback(dcVar.t, dcVar.a());
                    }
                    ConnectivityManager connectivityManager = dcVar.g;
                    if (connectivityManager != null) {
                        connectivityManager.registerDefaultNetworkCallback(dcVar.s);
                    }
                    dcVar.b();
                    break;
                }
                break;
            case 1:
                int i2 = dcVar.i - 1;
                dcVar.i = i2;
                if (i2 == 0) {
                    dcVar.k = null;
                    dcVar.c.unregisterContentObserver((cc) dcVar.q.getValue());
                    dcVar.a.unregisterReceiver(dcVar.r);
                    if (av6.t.o(dcVar.a) != null) {
                        dcVar.f.unregisterTorchCallback(dcVar.t);
                    }
                    ConnectivityManager connectivityManager2 = dcVar.g;
                    if (connectivityManager2 != null) {
                        connectivityManager2.unregisterNetworkCallback(dcVar.s);
                        break;
                    }
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                AtomicReference atomicReference = dcVar.m;
                AudioManager audioManager = dcVar.d;
                Float f = (Float) atomicReference.getAndSet(null);
                if (f != null) {
                    audioManager.setStreamVolume(3, b33.W(f.floatValue() * audioManager.getStreamMaxVolume(3)), 0);
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Float f2 = (Float) dcVar.l.getAndSet(null);
                if (f2 != null) {
                    float floatValue = f2.floatValue();
                    try {
                        ContentResolver contentResolver2 = dcVar.c;
                        int i3 = dcVar.o;
                        Settings.System.putInt(contentResolver2, "screen_brightness", b33.y(b33.W(((float) Math.pow(b33.x(floatValue, 0.0f, 1.0f), 2.200000047683716d)) * i3), 1, i3));
                        break;
                    } catch (SecurityException unused) {
                        return;
                    }
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                List list = dc.u;
                dcVar.b();
                break;
            default:
                List list2 = dc.u;
                dcVar.b();
                break;
        }
    }
}
