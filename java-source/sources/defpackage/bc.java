package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bc extends ConnectivityManager.NetworkCallback {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        Integer num;
        byte b = this.a;
        Object obj = this.b;
        network.getClass();
        networkCapabilities.getClass();
        switch (b) {
            case u42.s /* 0 */:
                dc dcVar = (dc) obj;
                dcVar.a().post(new xb(dcVar, (byte) 5));
                break;
            default:
                w83 w83Var = (w83) obj;
                int i = 1;
                if (networkCapabilities.hasTransport(1)) {
                    int signalStrength = networkCapabilities.getSignalStrength();
                    if (signalStrength == Integer.MIN_VALUE || signalStrength >= -60) {
                        i = 3;
                    } else if (signalStrength >= -70) {
                        i = 2;
                    } else if (signalStrength < -80) {
                        i = 0;
                    }
                    num = Integer.valueOf(i);
                } else {
                    num = null;
                }
                w83Var.setValue(num);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        byte b = this.a;
        Object obj = this.b;
        network.getClass();
        switch (b) {
            case u42.s /* 0 */:
                dc dcVar = (dc) obj;
                dcVar.a().post(new xb(dcVar, (byte) 4));
                break;
            default:
                ((w83) obj).setValue(null);
                break;
        }
    }
}
