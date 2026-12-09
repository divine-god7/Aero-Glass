package defpackage;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetHostView;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ex3 extends AppWidgetHost {
    public final bg4 a;
    public zf1 b;
    public AppWidgetHostView c;

    public ex3(Context context, bg4 bg4Var) {
        super(context, 19527);
        this.a = bg4Var;
        this.b = new ut2((byte) 12);
    }

    public final void a() {
        clearViews();
    }

    @Override // android.appwidget.AppWidgetHost
    public final AppWidgetHostView onCreateView(Context context, int i, AppWidgetProviderInfo appWidgetProviderInfo) {
        context.getClass();
        AppWidgetHostView appWidgetHostView = this.c;
        return appWidgetHostView == null ? new i22(context) : appWidgetHostView;
    }

    @Override // android.appwidget.AppWidgetHost
    public final void onProvidersChanged() {
        this.b.a();
        this.a.r(t45.a);
    }
}
