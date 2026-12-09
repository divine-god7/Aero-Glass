package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Path;
import android.os.Build;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.DisplayCutout;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import android.widget.EdgeEffect;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class i7 {
    public static EdgeEffect a(Context context) {
        try {
            return new EdgeEffect(context, null);
        } catch (Throwable unused) {
            return new EdgeEffect(context);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0015, code lost:
    
        r4 = r4.getValue("android:text");
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r4 = r4.getText();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(defpackage.k7 r6, android.util.LongSparseArray r7) {
        /*
            int r0 = r7.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L5b
            long r2 = r7.keyAt(r1)
            java.lang.Object r4 = r7.get(r2)
            android.view.translation.ViewTranslationResponse r4 = defpackage.z6.n(r4)
            if (r4 == 0) goto L58
            android.view.translation.TranslationResponseValue r4 = defpackage.z6.m(r4)
            if (r4 == 0) goto L58
            java.lang.CharSequence r4 = defpackage.z6.o(r4)
            if (r4 == 0) goto L58
            r82 r5 = r6.c()
            int r2 = (int) r2
            java.lang.Object r2 = r5.b(r2)
            ab4 r2 = (defpackage.ab4) r2
            if (r2 == 0) goto L58
            ya4 r2 = r2.a
            if (r2 == 0) goto L58
            ta4 r2 = r2.d
            gb4 r3 = defpackage.sa4.l
            q83 r2 = r2.o
            java.lang.Object r2 = r2.g(r3)
            if (r2 != 0) goto L3f
            r2 = 0
        L3f:
            r1 r2 = (defpackage.r1) r2
            if (r2 == 0) goto L58
            lg1 r2 = r2.b
            bg1 r2 = (defpackage.bg1) r2
            if (r2 == 0) goto L58
            rg r3 = new rg
            java.lang.String r4 = r4.toString()
            r3.<init>(r4)
            java.lang.Object r2 = r2.k(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L58:
            int r1 = r1 + 1
            goto L5
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i7.b(k7, android.util.LongSparseArray):void");
    }

    public static Path c(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    public static float d(EdgeEffect edgeEffect) {
        try {
            return edgeEffect.getDistance();
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static void e(k7 k7Var, long[] jArr, Consumer consumer) {
        ya4 ya4Var;
        for (long j : jArr) {
            ab4 ab4Var = (ab4) k7Var.c().b((int) j);
            if (ab4Var != null && (ya4Var = ab4Var.a) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(k7Var.o.getAutofillId(), ya4Var.f);
                Object g = ya4Var.d.o.g(db4.A);
                if (g == null) {
                    g = null;
                }
                List list = (List) g;
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new rg(at2.a(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    public static float f(EdgeEffect edgeEffect, float f, float f2) {
        try {
            return edgeEffect.onPullDistance(f, f2);
        } catch (Throwable unused) {
            edgeEffect.onPull(f, f2);
            return 0.0f;
        }
    }

    public static void g(k7 k7Var, LongSparseArray longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (x92.j(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            b(k7Var, longSparseArray);
        } else {
            k7Var.o.post(new h7(k7Var, longSparseArray, (byte) 0));
        }
    }

    public static void h(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void i(Notification.Builder builder, int i) {
        builder.setForegroundServiceBehavior(i);
    }
}
