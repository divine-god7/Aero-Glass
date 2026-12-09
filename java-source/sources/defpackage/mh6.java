package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.os.Build;
import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mh6 {
    public static final kx3 a = new kx3(0, 0, (byte) 2);

    public static final p15 a(g24 g24Var, rg rgVar) {
        g24Var.getClass();
        int length = rgVar.p.length();
        String str = rgVar.p;
        int length2 = str.length();
        int min = Math.min(length, 100);
        for (int i = 0; i < min; i++) {
            c(i, length2, i);
        }
        c(length, length2, length);
        int min2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < min2; i2++) {
            d(i2, length, i2);
        }
        d(length2, length, length2);
        return new p15(rgVar, new kx3(str.length(), str.length(), (byte) 2));
    }

    public static void b(PendingIntent pendingIntent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 34) {
            pendingIntent.send();
            return;
        }
        try {
            ActivityOptions makeBasic = ActivityOptions.makeBasic();
            if (i >= 36) {
                makeBasic.setPendingIntentBackgroundActivityStartMode(4);
            } else {
                makeBasic.setPendingIntentBackgroundActivityStartMode(1);
            }
            pendingIntent.send(makeBasic.toBundle());
        } catch (PendingIntent.CanceledException e) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e);
        }
    }

    public static final void c(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder s = ru3.s("OffsetMapping.originalToTransformed returned invalid mapping: ", i3, " -> ", i, " is not in range of transformed text [0, ");
        s.append(i2);
        s.append("]");
        k72.c(s.toString());
    }

    public static final void d(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder s = ru3.s("OffsetMapping.transformedToOriginal returned invalid mapping: ", i3, " -> ", i, " is not in range of original text [0, ");
        s.append(i2);
        s.append("]");
        k72.c(s.toString());
    }
}
