package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qe extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qe(Object obj, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.t = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.t;
        ne0 ne0Var = (ne0) obj;
        switch (b) {
            case u42.s /* 0 */:
                new qe((re) obj2, ne0Var, (byte) 0).t(t45Var);
                return t45Var;
            default:
                return new qe((x10) obj2, ne0Var, (byte) 1).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object k24Var;
        boolean isCrossWindowBlurEnabled;
        byte b = this.s;
        Object obj2 = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                ((re) obj2).c();
                return t45.a;
            default:
                u42.R(obj);
                Context context = ((x10) obj2).a;
                iz3 iz3Var = f14.a;
                ws2 x = w70.x();
                Configuration configuration = context.getResources().getConfiguration();
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                x.add(Build.MANUFACTURER + " " + Build.MODEL + " (" + Build.DEVICE + "), Android " + Build.VERSION.RELEASE + ", API " + Build.VERSION.SDK_INT);
                String str = Build.VERSION.SECURITY_PATCH;
                String str2 = Build.DISPLAY;
                StringBuilder sb = new StringBuilder("Security patch ");
                sb.append(str);
                sb.append(", build ");
                sb.append(str2);
                x.add(sb.toString());
                byte b2 = 4;
                try {
                    InputStream inputStream = new ProcessBuilder("getprop").redirectErrorStream(true).start().getInputStream();
                    inputStream.getClass();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, c60.a), 8192);
                    try {
                        String d = jm4.d(bufferedReader);
                        bufferedReader.close();
                        k24Var = tb4.g0(new g81(new s15(new bq(d, b2), new zd3((byte) 22)), false, new c84((byte) 6)));
                    } finally {
                    }
                } catch (Throwable th) {
                    k24Var = new k24(th);
                }
                Throwable a = l24.a(k24Var);
                if (a != null) {
                    k24Var = w70.Q("getprop unavailable: " + a);
                }
                x.addAll((List) k24Var);
                int i = displayMetrics.widthPixels;
                int i2 = displayMetrics.heightPixels;
                int i3 = displayMetrics.densityDpi;
                int i4 = configuration.screenWidthDp;
                int i5 = configuration.screenHeightDp;
                float f = configuration.fontScale;
                StringBuilder s = ru3.s("Screen ", i, " × ", i2, " px, ");
                s.append(i3);
                s.append(" dpi, ");
                s.append(i4);
                s.append(" × ");
                s.append(i5);
                s.append(" dp, font scale ");
                s.append(f);
                x.add(s.toString());
                Locale locale = configuration.getLocales().get(0);
                String str3 = configuration.getLayoutDirection() == 1 ? "right to left" : "left to right";
                String languageTag = locale.toLanguageTag();
                String str4 = DateFormat.is24HourFormat(context) ? "24" : "12";
                StringBuilder t = ru3.t("Language ", languageTag, ", ", str3, ", ");
                t.append(str4);
                t.append("-hour clock");
                x.add(t.toString());
                x.add("Theme ".concat((configuration.uiMode & 48) == 32 ? "dark" : "light"));
                PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
                BatteryManager batteryManager = (BatteryManager) context.getSystemService(BatteryManager.class);
                Boolean bool = null;
                x.add("Battery " + (batteryManager != null ? Integer.valueOf(batteryManager.getIntProperty(4)) : null) + "%, charging " + (batteryManager != null ? Boolean.valueOf(batteryManager.isCharging()) : null) + ", battery saver " + (powerManager != null ? Boolean.valueOf(powerManager.isPowerSaveMode()) : null));
                ActivityManager activityManager = (ActivityManager) context.getSystemService(ActivityManager.class);
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                if (activityManager != null) {
                    activityManager.getMemoryInfo(memoryInfo);
                }
                x.add("Memory " + (memoryInfo.totalMem / 1048576) + " MB, " + (memoryInfo.availMem / 1048576) + " MB free, low " + memoryInfo.lowMemory + ", low-RAM phone " + (activityManager != null ? Boolean.valueOf(activityManager.isLowRamDevice()) : null) + ", app limit " + (activityManager != null ? Integer.valueOf(activityManager.getMemoryClass()) : null) + " MB");
                if (Build.VERSION.SDK_INT >= 31) {
                    WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
                    if (windowManager != null) {
                        isCrossWindowBlurEnabled = windowManager.isCrossWindowBlurEnabled();
                        bool = Boolean.valueOf(isCrossWindowBlurEnabled);
                    }
                    x.add("Blur behind windows ".concat(x92.j(bool, Boolean.TRUE) ? "on" : "off"));
                }
                return w70.q(x);
        }
    }
}
