package defpackage;

import android.app.Activity;
import android.app.ActivityOptions;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.SizeF;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ke implements gc5 {
    public final ex3 a;
    public final AppWidgetManager b;
    public final UserManager c;
    public final float d;
    public final Executor e;
    public final yx3 f;
    public final ConcurrentHashMap g;
    public final boolean h;
    public final LinkedHashMap i;
    public final tz5 j;
    public boolean k;
    public boolean l;

    public ke(Context context) {
        bg4 f = x92.f(1, 5, null);
        ex3 ex3Var = new ex3(context, f);
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        appWidgetManager.getClass();
        Object systemService = context.getSystemService((Class<Object>) UserManager.class);
        if (systemService == null) {
            kp.w("Required value was null.");
            throw null;
        }
        float f2 = context.getResources().getDisplayMetrics().density;
        ExecutorService a = gn6.a();
        this.a = ex3Var;
        this.b = appWidgetManager;
        this.c = (UserManager) systemService;
        this.d = f2;
        this.e = a;
        this.f = new yx3(f);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.g = concurrentHashMap;
        ex3Var.b = new je(concurrentHashMap);
        this.h = Build.VERSION.SDK_INT >= 36 && ge.b() >= 3600001;
        this.i = new LinkedHashMap();
        this.j = new tz5((byte) 6);
    }

    public static Bundle t() {
        ActivityOptions pendingIntentBackgroundActivityStartMode;
        ActivityOptions pendingIntentBackgroundActivityStartMode2;
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            pendingIntentBackgroundActivityStartMode2 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(4);
            return pendingIntentBackgroundActivityStartMode2.toBundle();
        }
        if (i < 34) {
            return null;
        }
        pendingIntentBackgroundActivityStartMode = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1);
        Bundle bundle = pendingIntentBackgroundActivityStartMode.toBundle();
        bundle.getClass();
        return bundle;
    }

    @Override // defpackage.gc5
    public final ld5 a(int i) {
        Integer valueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.g;
        AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) concurrentHashMap.get(valueOf);
        if (appWidgetProviderInfo == null) {
            appWidgetProviderInfo = this.b.getAppWidgetInfo(i);
            Integer valueOf2 = Integer.valueOf(i);
            if (appWidgetProviderInfo != null) {
                concurrentHashMap.put(valueOf2, appWidgetProviderInfo);
            } else {
                concurrentHashMap.remove(valueOf2);
            }
        }
        if (appWidgetProviderInfo != null) {
            return co6.e(appWidgetProviderInfo, this.d);
        }
        return null;
    }

    @Override // defpackage.gc5
    public final ha1 b() {
        return this.f;
    }

    @Override // defpackage.gc5
    public final void c(View view, boolean z) {
        view.getClass();
        if ((view instanceof AppWidgetHostView) && this.h) {
            AppWidgetHostView appWidgetHostView = (AppWidgetHostView) view;
            if (z) {
                appWidgetHostView.startVisibilityTracking();
            } else {
                appWidgetHostView.stopVisibilityTracking();
            }
        }
    }

    @Override // defpackage.gc5
    public final Intent d(int i, fd5 fd5Var) {
        fd5Var.getClass();
        Intent putExtra = new Intent("android.appwidget.action.APPWIDGET_BIND").putExtra("appWidgetId", i).putExtra("appWidgetProvider", new ComponentName(fd5Var.b(), fd5Var.a()));
        UserHandle userForSerialNumber = this.c.getUserForSerialNumber(fd5Var.c());
        if (userForSerialNumber != null) {
            putExtra.putExtra("appWidgetProviderProfile", userForSerialNumber);
        }
        putExtra.getClass();
        return putExtra;
    }

    @Override // defpackage.gc5
    public final void e() {
        if (this.l) {
            this.l = false;
            this.e.execute(new ie(this, (byte) 0));
        }
    }

    @Override // defpackage.gc5
    public final ld5 f(int i) {
        AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) this.g.get(Integer.valueOf(i));
        if (appWidgetProviderInfo != null) {
            return co6.e(appWidgetProviderInfo, this.d);
        }
        return null;
    }

    @Override // defpackage.gc5
    public final Set g() {
        int[] appWidgetIds = this.a.getAppWidgetIds();
        appWidgetIds.getClass();
        int length = appWidgetIds.length;
        if (length == 0) {
            return x31.o;
        }
        if (length == 1) {
            return ux5.I(Integer.valueOf(appWidgetIds[0]));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(v23.Y(appWidgetIds.length));
        for (int i : appWidgetIds) {
            linkedHashSet.add(Integer.valueOf(i));
        }
        return linkedHashSet;
    }

    @Override // defpackage.gc5
    public final boolean h(int i, fd5 fd5Var) {
        fd5Var.getClass();
        this.g.remove(Integer.valueOf(i));
        UserHandle userForSerialNumber = this.c.getUserForSerialNumber(fd5Var.c());
        if (userForSerialNumber == null) {
            return false;
        }
        return this.b.bindAppWidgetIdIfAllowed(i, userForSerialNumber, new ComponentName(fd5Var.b(), fd5Var.a()), null);
    }

    @Override // defpackage.gc5
    public final void i(Context context) {
        context.getClass();
        LinkedHashMap y = this.j.y(gn6.d(context));
        if (y == null) {
            return;
        }
        this.e.execute(new h7(this, y, (byte) 1));
    }

    @Override // defpackage.gc5
    public final boolean j(int i) {
        AppWidgetProviderInfo appWidgetInfo = this.b.getAppWidgetInfo(i);
        ConcurrentHashMap concurrentHashMap = this.g;
        Integer valueOf = Integer.valueOf(i);
        if (appWidgetInfo != null) {
            concurrentHashMap.put(valueOf, appWidgetInfo);
        } else {
            concurrentHashMap.remove(valueOf);
        }
        return appWidgetInfo != null;
    }

    @Override // defpackage.gc5
    public final int k() {
        return this.a.allocateAppWidgetId();
    }

    @Override // defpackage.gc5
    public final void l(int i) {
        this.g.remove(Integer.valueOf(i));
        this.a.deleteAppWidgetId(i);
    }

    @Override // defpackage.gc5
    public final boolean m(Activity activity, int i, int i2) {
        try {
            this.a.startAppWidgetConfigureActivityForResult(activity, i, 0, i2, t());
            return true;
        } catch (ActivityNotFoundException | IllegalArgumentException | SecurityException unused) {
            return false;
        }
    }

    @Override // defpackage.gc5
    public final View n(Context context, int i) {
        Integer valueOf = Integer.valueOf(i);
        ConcurrentHashMap concurrentHashMap = this.g;
        AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) concurrentHashMap.get(valueOf);
        if (appWidgetProviderInfo == null) {
            appWidgetProviderInfo = this.b.getAppWidgetInfo(i);
            Integer valueOf2 = Integer.valueOf(i);
            if (appWidgetProviderInfo != null) {
                concurrentHashMap.put(valueOf2, appWidgetProviderInfo);
            } else {
                concurrentHashMap.remove(valueOf2);
            }
        }
        AppWidgetProviderInfo appWidgetProviderInfo2 = appWidgetProviderInfo;
        if (appWidgetProviderInfo2 == null) {
            return null;
        }
        i22 i22Var = new i22(context);
        i22Var.setAppWidget(i, appWidgetProviderInfo2);
        this.j.u(i, gn6.d(context), i22Var);
        this.e.execute(new he((byte) 0, i, this, i22Var, appWidgetProviderInfo2));
        return i22Var;
    }

    @Override // defpackage.gc5
    public final void o(View view, int i, float f, float f2, int i2) {
        SizeF sizeF = new SizeF(f, f2);
        Integer valueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.i;
        if (x92.j(linkedHashMap.get(valueOf), sizeF)) {
            return;
        }
        linkedHashMap.put(Integer.valueOf(i), sizeF);
        Bundle bundle = new Bundle();
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 37) {
            bundle.putInt("appWidgetDisplayId", i2);
        }
        if (i3 >= 31 && (view instanceof AppWidgetHostView)) {
            ((AppWidgetHostView) view).updateAppWidgetSize(bundle, w70.Q(sizeF));
            return;
        }
        Integer valueOf2 = Integer.valueOf(b33.W(f));
        Integer valueOf3 = Integer.valueOf(b33.W(f2));
        int intValue = valueOf2.intValue();
        int intValue2 = valueOf3.intValue();
        bundle.putInt("appWidgetMinWidth", intValue);
        bundle.putInt("appWidgetMaxWidth", intValue);
        bundle.putInt("appWidgetMinHeight", intValue2);
        bundle.putInt("appWidgetMaxHeight", intValue2);
        this.b.updateAppWidgetOptions(i, bundle);
    }

    @Override // defpackage.gc5
    public final void p() {
        if (this.l) {
            return;
        }
        this.l = true;
        this.e.execute(new z(this, (byte) 3));
    }

    @Override // defpackage.gc5
    public final boolean q(int i) {
        AppWidgetProviderInfo appWidgetInfo = this.b.getAppWidgetInfo(i);
        return (appWidgetInfo == null || appWidgetInfo.configure == null || (appWidgetInfo.widgetFeatures & 1) == 0) ? false : true;
    }

    @Override // defpackage.gc5
    public final void r() {
        this.j.l();
        this.e.execute(new ie(this, (byte) 1));
    }

    public final void s(AppWidgetHostView appWidgetHostView, int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        appWidgetHostView.getClass();
        ex3 ex3Var = this.a;
        ex3Var.c = appWidgetHostView;
        try {
            ex3Var.createView(appWidgetHostView.getContext(), i, appWidgetProviderInfo);
            ex3Var.c = null;
            this.k = true;
        } catch (Throwable th) {
            ex3Var.c = null;
            throw th;
        }
    }
}
