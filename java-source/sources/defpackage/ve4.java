package defpackage;

import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ve4 {
    public final View a;
    public final Vibrator b;

    public ve4(View view, Vibrator vibrator) {
        this.a = view;
        this.b = vibrator;
    }

    public final void a() {
        b(0.5f);
    }

    public final void b(float f) {
        int i;
        boolean areAllPrimitivesSupported;
        VibrationEffect.Composition startComposition;
        VibrationEffect.Composition addPrimitive;
        VibrationEffect compose;
        VibrationAttributes createForUsage;
        Vibrator vibrator = null;
        Vibrator vibrator2 = this.b;
        if (vibrator2 != null && Build.VERSION.SDK_INT >= 30 && vibrator2.hasVibrator()) {
            vibrator = vibrator2;
        }
        if (vibrator != null && (i = Build.VERSION.SDK_INT) >= 30) {
            areAllPrimitivesSupported = vibrator.areAllPrimitivesSupported(7);
            if (areAllPrimitivesSupported) {
                startComposition = VibrationEffect.startComposition();
                addPrimitive = startComposition.addPrimitive(7, f);
                compose = addPrimitive.compose();
                compose.getClass();
                try {
                    if (i >= 33) {
                        createForUsage = VibrationAttributes.createForUsage(18);
                        vibrator.vibrate(compose, createForUsage);
                    } else {
                        vibrator.vibrate(compose);
                    }
                    return;
                } catch (SecurityException unused) {
                }
            }
        }
        this.a.performHapticFeedback(4);
    }
}
