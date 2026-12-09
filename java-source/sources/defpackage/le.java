package defpackage;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.UserHandle;
import android.os.UserManager;
import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class le implements md5 {
    public final Context a;
    public final AppWidgetManager b;
    public final UserManager c;
    public volatile Map d;

    public le(Context context) {
        this.a = context;
        this.b = AppWidgetManager.getInstance(context);
        Object systemService = context.getSystemService((Class<Object>) UserManager.class);
        if (systemService == null) {
            kp.w("Required value was null.");
            throw null;
        }
        this.c = (UserManager) systemService;
        this.d = t31.o;
    }

    @Override // defpackage.md5
    public final RemoteViews a(fd5 fd5Var) {
        UserHandle userForSerialNumber;
        int i;
        int i2;
        int i3;
        RemoteViews remoteViews;
        fd5Var.getClass();
        AppWidgetProviderInfo d = d(fd5Var);
        if (d == null || (userForSerialNumber = this.c.getUserForSerialNumber(fd5Var.c())) == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            i3 = d.generatedPreviewCategories;
            if ((i3 & 1) != 0) {
                try {
                    remoteViews = this.b.getWidgetPreview(d.provider, userForSerialNumber, 1);
                } catch (RuntimeException unused) {
                    remoteViews = null;
                }
                if (remoteViews != null) {
                    return remoteViews;
                }
            }
        }
        if (Build.VERSION.SDK_INT < 31) {
            return null;
        }
        i = d.previewLayout;
        if (i == 0) {
            return null;
        }
        try {
            String packageName = d.provider.getPackageName();
            i2 = d.previewLayout;
            return new RemoteViews(packageName, i2);
        } catch (IllegalArgumentException unused2) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.md5
    public final List b(long j) {
        List list;
        List list2 = s31.o;
        UserHandle userForSerialNumber = this.c.getUserForSerialNumber(j);
        if (userForSerialNumber == null) {
            return list2;
        }
        try {
            list = this.b.getInstalledProvidersForProfile(userForSerialNumber);
        } catch (RuntimeException unused) {
            list = null;
        }
        if (list != null) {
            list2 = list;
        }
        Map map = this.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) ((dm3) entry.getKey()).o).longValue() != j) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        List list3 = list2;
        int Y = v23.Y(w70.s(list3, 10));
        if (Y < 16) {
            Y = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(Y);
        for (Object obj : list3) {
            linkedHashMap2.put(new dm3(Long.valueOf(j), ((AppWidgetProviderInfo) obj).provider), obj);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
        linkedHashMap3.putAll(linkedHashMap2);
        this.d = linkedHashMap3;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list3) {
            if ((((AppWidgetProviderInfo) obj2).widgetCategory & 1) != 0) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            if ((((AppWidgetProviderInfo) obj3).widgetFeatures & 2) == 0) {
                arrayList2.add(obj3);
            }
        }
        ArrayList arrayList3 = new ArrayList(w70.s(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj4 = arrayList2.get(i);
            i++;
            AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) obj4;
            appWidgetProviderInfo.getClass();
            arrayList3.add(co6.h(appWidgetProviderInfo, this.a, j));
        }
        return arrayList3;
    }

    @Override // defpackage.md5
    public final Bitmap c(fd5 fd5Var, int i, int i2) {
        Drawable loadPreviewImage;
        fd5Var.getClass();
        AppWidgetProviderInfo d = d(fd5Var);
        if (d == null || (loadPreviewImage = d.loadPreviewImage(this.a, 0)) == null) {
            return null;
        }
        int intrinsicWidth = loadPreviewImage.getIntrinsicWidth();
        Integer valueOf = Integer.valueOf(intrinsicWidth);
        if (intrinsicWidth <= 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : i;
        int intrinsicHeight = loadPreviewImage.getIntrinsicHeight();
        Integer valueOf2 = intrinsicHeight > 0 ? Integer.valueOf(intrinsicHeight) : null;
        float f = intValue;
        float intValue2 = valueOf2 != null ? valueOf2.intValue() : i2;
        float min = Math.min(1.0f, Math.min(i / f, i2 / intValue2));
        int W = b33.W(f * min);
        if (W < 1) {
            W = 1;
        }
        int W2 = b33.W(intValue2 * min);
        return su6.a(loadPreviewImage, W, W2 >= 1 ? W2 : 1);
    }

    public final AppWidgetProviderInfo d(fd5 fd5Var) {
        List<AppWidgetProviderInfo> list;
        ComponentName componentName = new ComponentName(fd5Var.b(), fd5Var.a());
        AppWidgetProviderInfo appWidgetProviderInfo = (AppWidgetProviderInfo) this.d.get(new dm3(Long.valueOf(fd5Var.c()), componentName));
        if (appWidgetProviderInfo != null) {
            return appWidgetProviderInfo;
        }
        UserHandle userForSerialNumber = this.c.getUserForSerialNumber(fd5Var.c());
        Object obj = null;
        if (userForSerialNumber == null) {
            return null;
        }
        try {
            list = this.b.getInstalledProvidersForPackage(fd5Var.b(), userForSerialNumber);
        } catch (RuntimeException unused) {
            list = null;
        }
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (x92.j(((AppWidgetProviderInfo) next).provider, componentName)) {
                obj = next;
                break;
            }
        }
        return (AppWidgetProviderInfo) obj;
    }
}
