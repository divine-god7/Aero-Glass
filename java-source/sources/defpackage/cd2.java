package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cd2 {
    public static final List a = w70.R(new dm3("com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity"), new dm3("com.huawei.systemmanager", "com.huawei.systemmanager.optimize.process.ProtectActivity"));

    public static boolean a(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (so4.m(str3, str) || so4.m(str3, str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean b() {
        Build.MANUFACTURER.getClass();
        Build.BRAND.getClass();
        return !c(r0, r1).isEmpty();
    }

    public static List c(String str, String str2) {
        if (a(str, str2, "oppo", "realme", "oneplus")) {
            return w70.R(new dm3("com.oplus.battery", "com.oplus.startupapp.view.StartupAppListActivity"), new dm3("com.oplus.safecenter", "com.oplus.safecenter.startupapp.StartupAppListActivity"), new dm3("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity"), new dm3("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"), new dm3("com.oneplus.security", "com.oneplus.security.chainlaunch.view.ChainLaunchAppListActivity"));
        }
        if (a(str, str2, "samsung")) {
            return w70.Q(new dm3("com.samsung.android.lool", "com.samsung.android.sm.ui.battery.BatteryActivity"));
        }
        boolean a2 = a(str, str2, "honor");
        List list = a;
        return a2 ? v70.F0(w70.Q(new dm3("com.hihonor.systemmanager", "com.hihonor.systemmanager.startupmgr.ui.StartupNormalAppListActivity")), list) : a(str, str2, "huawei") ? list : a(str, str2, "tecno", "infinix", "itel") ? w70.Q(new dm3("com.transsion.phonemanager", "com.transsion.phonemanager.view.AutoStartAppListActivity")) : a(str, str2, "asus") ? w70.Q(new dm3("com.asus.mobilemanager", "com.asus.mobilemanager.autostart.AutoStartActivity")) : a(str, str2, "xiaomi") ? w70.Q(new dm3("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity")) : a(str, str2, "vivo", "iqoo") ? w70.R(new dm3("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"), new dm3("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.BgStartUpManager")) : s31.o;
    }

    public static boolean d(Context context) {
        context.getClass();
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
        boolean z = activityManager != null && activityManager.isBackgroundRestricted();
        PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
        return z || !(powerManager != null && powerManager.isIgnoringBatteryOptimizations(context.getPackageName()));
    }

    public static ArrayList e(Context context) {
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.BRAND;
        str2.getClass();
        context.getClass();
        List<dm3> c = c(str, str2);
        ArrayList arrayList = new ArrayList(w70.s(c, 10));
        for (dm3 dm3Var : c) {
            arrayList.add(new Intent().setClassName((String) dm3Var.o, (String) dm3Var.p));
        }
        if (a(str, str2, "samsung")) {
            arrayList = v70.F0(w70.Q(jm6.d(context)), arrayList);
        }
        return v70.G0(v70.G0(arrayList, new Intent("android.settings.IGNORE_BATTERY_OPTIMIZATION_SETTINGS")), jm6.d(context));
    }
}
