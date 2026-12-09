package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cs6 extends yl6 {
    public static final byte[] q = new byte[0];

    @Override // defpackage.yl6
    public final boolean S() {
        return false;
    }

    public final boolean V() {
        T();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((ui6) this.o).o.getSystemService("connectivity");
        NetworkInfo networkInfo = null;
        if (connectivityManager != null) {
            try {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return networkInfo != null && networkInfo.isConnected();
    }
}
