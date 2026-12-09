package defpackage;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.role.RoleManager;
import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import com.siddastic.launcher.overlay.OverlayService;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q10 extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ s10 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q10(s10 s10Var, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.t = s10Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        s10 s10Var = this.t;
        ne0 ne0Var = (ne0) obj;
        switch (b) {
            case u42.s /* 0 */:
                return new q10(s10Var, ne0Var, (byte) 0).t(t45Var);
            case 1:
                return new q10(s10Var, ne0Var, (byte) 1).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new q10(s10Var, ne0Var, (byte) 2).t(t45Var);
            default:
                return new q10(s10Var, ne0Var, (byte) 3).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        String str;
        Object k24Var;
        byte b = this.s;
        int i = 0;
        s10 s10Var = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                Set set = s10.h;
                Context context = s10Var.a;
                PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
                ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
                KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
                d75 d75Var = e75.a;
                e75 a = d75.a(d75Var);
                RoleManager roleManager = (RoleManager) context.getSystemService(RoleManager.class);
                String str2 = "Default home app " + (roleManager != null ? Boolean.valueOf(roleManager.isRoleHeld("android.app.role.HOME")) : null);
                String str3 = "Display over other apps " + Settings.canDrawOverlays(context);
                String str4 = "Notification access " + ((HashSet) yb3.a(context)).contains(context.getPackageName());
                aj3 aj3Var = OverlayService.R;
                String str5 = "Liquid OS Overlays (accessibility) " + aj3.a(context);
                Boolean valueOf = powerManager != null ? Boolean.valueOf(powerManager.isIgnoringBatteryOptimizations(context.getPackageName())) : null;
                Boolean valueOf2 = activityManager != null ? Boolean.valueOf(activityManager.isBackgroundRestricted()) : null;
                List list = cd2.a;
                String str6 = "Battery: optimization ignored " + valueOf + ", restricted in the background " + valueOf2 + ", Keep Running asked for " + cd2.d(context);
                String simpleName = a != null ? a.getClass().getSimpleName() : "none known";
                return w70.R(str2, str3, str4, str5, str6, "The maker's lock screen permissions: " + simpleName + ", given " + d75Var.b(context), "Screen lock set " + (keyguardManager != null ? Boolean.valueOf(keyguardManager.isDeviceSecure()) : null) + ", locked now " + (keyguardManager != null ? Boolean.valueOf(keyguardManager.isKeyguardLocked()) : null), "Post notifications " + (Build.VERSION.SDK_INT < 33 || s10.c(s10Var, "android.permission.POST_NOTIFICATIONS")), "Contacts " + s10.c(s10Var, "android.permission.READ_CONTACTS") + ", calendar " + s10.c(s10Var, "android.permission.READ_CALENDAR") + ", location " + s10.c(s10Var, "android.permission.ACCESS_COARSE_LOCATION") + ", activity recognition " + s10.c(s10Var, "android.permission.ACTIVITY_RECOGNITION"), "Modify system settings " + Settings.System.canWrite(context), "Camera flash " + context.getPackageManager().hasSystemFeature("android.hardware.camera.flash"));
            case 1:
                u42.R(obj);
                xb3 xb3Var = s10Var.e;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                kn4 kn4Var = xb3Var.c;
                kn4 kn4Var2 = xb3Var.e;
                String str7 = "Listener connected " + kn4Var.getValue();
                kn4 kn4Var3 = xb3Var.a;
                int size = ((Map) kn4Var3.getValue()).size();
                Collection values = ((Map) kn4Var3.getValue()).values();
                values.getClass();
                Iterator it = values.iterator();
                while (it.hasNext()) {
                    i += ((Number) it.next()).intValue();
                }
                String i2 = ru3.i(size, i, "Apps with dots ", ", notifications ");
                String i3 = ru3.i(((List) xb3Var.d.getValue()).size(), ((List) xb3Var.b.getValue()).size(), "On the Lock Screen ", ", calls and timers on the Island ");
                Long l = (Long) kn4Var2.getValue();
                if (l != null) {
                    str = ((elapsedRealtime - l.longValue()) / 1000) + " s";
                } else {
                    str = "none";
                }
                List R = w70.R(str7, i2, i3, "A call or alarm showing for " + str + ", counted as ringing " + m26.a((Long) kn4Var2.getValue(), elapsedRealtime));
                ez2 b2 = fz2.b(s10Var.a);
                return v70.G0(R, "Android's lock screen shows notifications " + b2.a + ", their contents " + b2.b + ", silent ones " + b2.c);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                fv0 fv0Var = s10Var.f;
                try {
                    int b3 = it1.d.b(fv0Var.a, jt1.a);
                    if (b3 == 0) {
                        k24Var = "available";
                    } else {
                        k24Var = "unavailable (" + new ed0(b3, null, null) + ")";
                    }
                } catch (Throwable th) {
                    k24Var = new k24(th);
                }
                Throwable a2 = l24.a(k24Var);
                Object obj2 = k24Var;
                if (a2 != null) {
                    obj2 = "unknown (" + a2 + ")";
                }
                String concat = "Google Play services ".concat((String) obj2);
                String str8 = "Looks stopped after one stopped the launcher " + fv0Var.h.o.getValue();
                String str9 = (String) fv0Var.l.o.getValue();
                if (str9 == null) {
                    str9 = "none since the launcher started";
                }
                return w70.R(concat, str8, "Last look: ".concat(str9));
            default:
                u42.R(obj);
                return w70.Q(String.valueOf(s10Var.g.k.o.getValue()));
        }
    }
}
