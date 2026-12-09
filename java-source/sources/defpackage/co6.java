package defpackage;

import android.appwidget.AppWidgetProviderInfo;
import android.os.Build;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class co6 {
    public static int a(ViewStructure viewStructure) {
        return viewStructure.addChildCount(1);
    }

    public static AutofillValue b(String str) {
        return AutofillValue.forText(ho6.b(str));
    }

    public static AutofillValue c(boolean z) {
        return AutofillValue.forToggle(z);
    }

    public static ViewStructure d(ViewStructure viewStructure, int i) {
        return viewStructure.newChild(i);
    }

    public static final ld5 e(AppWidgetProviderInfo appWidgetProviderInfo, float f) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int f2 = f(f, appWidgetProviderInfo.minWidth);
        int f3 = f(f, appWidgetProviderInfo.minHeight);
        boolean z = Build.VERSION.SDK_INT >= 31;
        int f4 = f(f, appWidgetProviderInfo.minResizeWidth);
        Integer valueOf = Integer.valueOf(f4);
        if (f4 <= 0) {
            valueOf = null;
        }
        if (valueOf == null || (i = valueOf.intValue()) > f2) {
            i = f2;
        }
        int f5 = f(f, appWidgetProviderInfo.minResizeHeight);
        Integer valueOf2 = f5 > 0 ? Integer.valueOf(f5) : null;
        if (valueOf2 == null || (i2 = valueOf2.intValue()) > f3) {
            i2 = f3;
        }
        if (z) {
            i8 = appWidgetProviderInfo.maxResizeWidth;
            i3 = f(f, i8);
        } else {
            i3 = 0;
        }
        if (z) {
            i7 = appWidgetProviderInfo.maxResizeHeight;
            i4 = f(f, i7);
        } else {
            i4 = 0;
        }
        int i9 = z ? appWidgetProviderInfo.targetCellWidth : 0;
        if (z) {
            i6 = appWidgetProviderInfo.targetCellHeight;
            i5 = i6;
        } else {
            i5 = 0;
        }
        int i10 = appWidgetProviderInfo.resizeMode;
        return new ld5(f2, f3, i, i2, i3, i4, i9, i5, (i10 & 1) != 0, (i10 & 2) != 0);
    }

    public static final int f(float f, int i) {
        return b33.W(i / f);
    }

    public static CharSequence g(AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        r12 = r11.loadDescription(r12);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.ic5 h(android.appwidget.AppWidgetProviderInfo r11, android.content.Context r12, long r13) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            r2 = 0
            r3 = 1
            if (r0 < r1) goto La
            r0 = r3
            goto Lb
        La:
            r0 = r2
        Lb:
            ic5 r4 = new ic5
            fd5 r5 = new fd5
            android.content.ComponentName r1 = r11.provider
            java.lang.String r1 = r1.getPackageName()
            r1.getClass()
            android.content.ComponentName r6 = r11.provider
            java.lang.String r6 = r6.getClassName()
            r6.getClass()
            r5.<init>(r13, r1, r6)
            android.content.pm.PackageManager r13 = r12.getPackageManager()
            java.lang.String r13 = r11.loadLabel(r13)
            if (r13 != 0) goto L30
            java.lang.String r13 = ""
        L30:
            r6 = r13
            android.content.res.Resources r13 = r12.getResources()
            android.util.DisplayMetrics r13 = r13.getDisplayMetrics()
            float r13 = r13.density
            ld5 r7 = e(r11, r13)
            r13 = 0
            if (r0 == 0) goto L4c
            java.lang.CharSequence r12 = defpackage.t04.n(r11, r12)
            if (r12 == 0) goto L4c
            java.lang.String r13 = r12.toString()
        L4c:
            r8 = r13
            android.content.ComponentName r12 = r11.configure
            if (r12 != 0) goto L55
            id5 r12 = defpackage.id5.o
        L53:
            r9 = r12
            goto L61
        L55:
            int r12 = r11.widgetFeatures
            r12 = r12 & 4
            if (r12 == 0) goto L5e
            id5 r12 = defpackage.id5.p
            goto L53
        L5e:
            id5 r12 = defpackage.id5.q
            goto L53
        L61:
            int r11 = r11.widgetFeatures
            r11 = r11 & r3
            if (r11 == 0) goto L68
            r10 = r3
            goto L69
        L68:
            r10 = r2
        L69:
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co6.h(android.appwidget.AppWidgetProviderInfo, android.content.Context, long):ic5");
    }
}
