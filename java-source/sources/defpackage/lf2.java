package defpackage;

import android.media.AudioManager;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lf2 implements vu1 {
    public final View a;
    public final Vibrator b;
    public final float c;
    public final hk2 d;

    public lf2(View view, Vibrator vibrator, float f, hk2 hk2Var) {
        this.a = view;
        this.b = vibrator;
        this.c = f;
        this.d = hk2Var;
    }

    @Override // defpackage.vu1
    public final void a(int i) {
        int i2;
        int ordinal;
        int i3;
        VibrationEffect createPredefined;
        VibrationAttributes createForUsage;
        VibrationEffect.Composition startComposition;
        VibrationEffect.Composition addPrimitive;
        dm3 dm3Var;
        AudioManager audioManager;
        Integer num;
        dm3 dm3Var2 = null;
        uu1 uu1Var = (wu1.a(i, 0) || wu1.a(i, 6) || wu1.a(i, 23)) ? uu1.p : wu1.a(i, 13) ? uu1.q : wu1.a(i, 16) ? uu1.r : (wu1.a(i, 9) || wu1.a(i, 26) || wu1.a(i, 27) || wu1.a(i, 21) || wu1.a(i, 22) || wu1.a(i, 3) || wu1.a(i, 1) || wu1.a(i, 17)) ? uu1.o : null;
        if (uu1Var != null) {
            hk2 hk2Var = this.d;
            if (hk2Var != null && (audioManager = hk2Var.b) != null && audioManager.getRingerMode() == 2 && (num = (Integer) hk2Var.d.get(uu1Var)) != null) {
                hk2Var.c.play(num.intValue(), 1.0f, 1.0f, 1, 0, 1.0f);
            }
            float f = this.c;
            if (f <= 0.0f) {
                return;
            }
            Vibrator vibrator = this.b;
            if (vibrator == null || !vibrator.hasVibrator()) {
                vibrator = null;
            }
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 33 && vibrator != null) {
                iz1 iz1Var = new iz1(vibrator, (byte) 8);
                Float valueOf = Float.valueOf(1.0f);
                if (i4 >= 30) {
                    int ordinal2 = uu1Var.ordinal();
                    if (ordinal2 != 0) {
                        if (ordinal2 == 1) {
                            dm3Var = new dm3(1, Float.valueOf(0.8f));
                        } else if (ordinal2 == 2) {
                            dm3Var2 = new dm3(7, valueOf);
                        } else if (ordinal2 != 3) {
                            kp.r();
                            return;
                        } else if (i4 >= 31) {
                            dm3Var = new dm3(2, valueOf);
                        } else {
                            dm3Var2 = new dm3(1, valueOf);
                        }
                        dm3Var2 = dm3Var;
                    } else {
                        dm3Var2 = new dm3(7, Float.valueOf(0.5f));
                    }
                }
                try {
                    if (i4 >= 30 && dm3Var2 != null) {
                        Object obj = dm3Var2.o;
                        if (((Boolean) iz1Var.k(obj)).booleanValue()) {
                            startComposition = VibrationEffect.startComposition();
                            addPrimitive = startComposition.addPrimitive(((Number) obj).intValue(), b33.x(((Number) dm3Var2.p).floatValue() * f, 0.0f, 1.0f));
                            createPredefined = addPrimitive.compose();
                            createPredefined.getClass();
                            createForUsage = VibrationAttributes.createForUsage(18);
                            vibrator.vibrate(createPredefined, createForUsage);
                            return;
                        }
                    }
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            i3 = 0;
                        } else if (ordinal != 2) {
                            if (ordinal != 3) {
                                kp.r();
                                return;
                            }
                            i3 = 5;
                        }
                        createPredefined = VibrationEffect.createPredefined(i3);
                        createPredefined.getClass();
                        createForUsage = VibrationAttributes.createForUsage(18);
                        vibrator.vibrate(createPredefined, createForUsage);
                        return;
                    }
                    createForUsage = VibrationAttributes.createForUsage(18);
                    vibrator.vibrate(createPredefined, createForUsage);
                    return;
                } catch (SecurityException unused) {
                }
                ordinal = uu1Var.ordinal();
                i3 = 2;
                createPredefined = VibrationEffect.createPredefined(i3);
                createPredefined.getClass();
            }
            int ordinal3 = uu1Var.ordinal();
            if (ordinal3 != 0) {
                if (ordinal3 == 1) {
                    i2 = 0;
                } else if (ordinal3 != 2) {
                    if (ordinal3 != 3) {
                        kp.r();
                        return;
                    }
                    i2 = 1;
                }
                this.a.performHapticFeedback(i2);
            }
            i2 = 4;
            this.a.performHapticFeedback(i2);
        }
    }
}
