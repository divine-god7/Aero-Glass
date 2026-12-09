package defpackage;

import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i22 extends AppWidgetHostView {
    public static final boolean p;
    public final Handler o;

    static {
        p = Build.VERSION.SDK_INT >= 34;
    }

    public i22(Context context) {
        super(context);
        this.o = new Handler(Looper.getMainLooper());
    }

    public static final void a(i22 i22Var, int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        super.setAppWidget(i, appWidgetProviderInfo);
    }

    public static final void b(i22 i22Var, RemoteViews remoteViews) {
        super.updateAppWidget(remoteViews);
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void setAppWidget(int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        if (i == getAppWidgetId() && appWidgetProviderInfo == getAppWidgetInfo()) {
            return;
        }
        oq1 oq1Var = new oq1((Object) this, i, (Object) appWidgetProviderInfo, (byte) 2);
        if (x92.j(Looper.myLooper(), Looper.getMainLooper())) {
            oq1Var.a();
        } else {
            this.o.post(new u9(oq1Var, (byte) 4));
        }
    }

    @Override // android.appwidget.AppWidgetHostView
    public final void updateAppWidget(RemoteViews remoteViews) {
        ti1 ti1Var = new ti1(this, remoteViews, (byte) 15);
        if (x92.j(Looper.myLooper(), Looper.getMainLooper())) {
            ti1Var.a();
        } else {
            this.o.post(new u9(ti1Var, (byte) 4));
        }
    }
}
