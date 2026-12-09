package defpackage;

import android.app.NotificationManager;
import android.content.ContentResolver;
import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.provider.Settings;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dc {
    public static final List u = w70.R("airplane_mode_on", "wifi_on", "bluetooth_on");
    public static final float v = (float) Math.pow(b33.y(127, 0, 255) / 255.0f, 0.45454543828964233d);
    public final Context a;
    public final gr4 b;
    public final ContentResolver c;
    public final AudioManager d;
    public final NotificationManager e;
    public final CameraManager f;
    public final ConnectivityManager g;
    public final kn4 h;
    public int i;
    public boolean j;
    public volatile Boolean k;
    public final AtomicReference l;
    public final AtomicReference m;
    public final gr4 n;
    public int o;
    public final ay3 p;
    public final gr4 q;
    public final z7 r;
    public final bc s;
    public final r8 t;

    public dc(Context context) {
        ac acVar = ac.v;
        this.a = context;
        this.b = new gr4(acVar);
        ContentResolver contentResolver = context.getContentResolver();
        contentResolver.getClass();
        this.c = contentResolver;
        this.d = (AudioManager) context.getSystemService(AudioManager.class);
        this.e = (NotificationManager) context.getSystemService(NotificationManager.class);
        this.f = (CameraManager) context.getSystemService(CameraManager.class);
        this.g = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        kn4 f = o35.f(new tg0());
        this.h = f;
        this.l = new AtomicReference(null);
        this.m = new AtomicReference(null);
        this.n = new gr4(new f5((byte) 4));
        this.o = 255;
        this.p = or4.e(f);
        this.q = new gr4(new la(this, (byte) 3));
        byte b = 1;
        this.r = new z7(this, b);
        this.s = new bc(this, (byte) 0);
        this.t = new r8(this, b);
    }

    public final Handler a() {
        return (Handler) this.b.getValue();
    }

    public final void b() {
        float pow;
        int i = Settings.System.getInt(this.c, "screen_brightness", -1);
        int intValue = ((Number) this.n.getValue()).intValue();
        Integer valueOf = Integer.valueOf(intValue);
        if (intValue <= 0) {
            valueOf = null;
        }
        int intValue2 = valueOf != null ? valueOf.intValue() : 255;
        while (i > intValue2) {
            intValue2 = (intValue2 * 2) + 1;
        }
        this.o = intValue2;
        int streamMaxVolume = this.d.getStreamMaxVolume(3);
        if (streamMaxVolume < 1) {
            streamMaxVolume = 1;
        }
        boolean canWrite = Settings.System.canWrite(this.a);
        this.k = Boolean.valueOf(canWrite);
        kn4 kn4Var = this.h;
        boolean z = false;
        if (i < 0) {
            pow = v;
        } else {
            int i2 = this.o;
            pow = (float) Math.pow(b33.y(i, 0, i2) / i2, 0.45454543828964233d);
        }
        float f = pow;
        float streamVolume = this.d.getStreamVolume(3) / streamMaxVolume;
        Boolean valueOf2 = av6.t.o(this.a) != null ? Boolean.valueOf(this.j) : null;
        int currentInterruptionFilter = this.e.getCurrentInterruptionFilter();
        boolean z2 = (currentInterruptionFilter == 1 || currentInterruptionFilter == 0) ? false : true;
        boolean isNotificationPolicyAccessGranted = this.e.isNotificationPolicyAccessGranted();
        boolean z3 = this.d.getRingerMode() != 2;
        boolean z4 = Settings.System.getInt(this.c, "accelerometer_rotation", 1) == 0;
        boolean z5 = Settings.Global.getInt(this.c, "airplane_mode_on", 0) != 0;
        boolean z6 = Settings.Global.getInt(this.c, "wifi_on", 0) != 0;
        boolean z7 = Settings.Global.getInt(this.c, "bluetooth_on", 0) != 0;
        ConnectivityManager connectivityManager = this.g;
        if (connectivityManager != null) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            z = x92.j(networkCapabilities != null ? Boolean.valueOf(networkCapabilities.hasTransport(4)) : null, Boolean.TRUE);
        }
        tg0 tg0Var = new tg0(f, canWrite, streamVolume, valueOf2, z2, isNotificationPolicyAccessGranted, z3, z4, z5, z6, z7, z);
        kn4Var.getClass();
        kn4Var.k(null, tg0Var);
    }
}
