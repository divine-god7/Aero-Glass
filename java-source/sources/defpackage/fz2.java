package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class fz2 {
    public static final List a = w70.R("lock_screen_show_notifications", "lock_screen_allow_private_notifications", "lock_screen_show_silent_notifications");

    public static final List a() {
        return a;
    }

    public static final ez2 b(Context context) {
        Integer num;
        Integer num2;
        Integer num3;
        ContentResolver contentResolver = context.getContentResolver();
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
        Integer num4 = null;
        boolean z = false;
        if (devicePolicyManager == null) {
            num = 0;
        } else {
            try {
                num = Integer.valueOf(devicePolicyManager.getKeyguardDisabledFeatures(null));
            } catch (SecurityException unused) {
                num = null;
            }
        }
        contentResolver.getClass();
        try {
            num2 = Integer.valueOf(Settings.Secure.getInt(contentResolver, "lock_screen_show_notifications", 1));
        } catch (IllegalArgumentException | SecurityException unused2) {
            num2 = null;
        }
        try {
            num3 = Integer.valueOf(Settings.Secure.getInt(contentResolver, "lock_screen_allow_private_notifications", 1));
        } catch (IllegalArgumentException | SecurityException unused3) {
            num3 = null;
        }
        try {
            num4 = Integer.valueOf(Settings.Secure.getInt(contentResolver, "lock_screen_show_silent_notifications", 1));
        } catch (IllegalArgumentException | SecurityException unused4) {
        }
        int intValue = num != null ? num.intValue() : 4;
        boolean z2 = (num2 == null || num2.intValue() == 0 || (intValue & 4) != 0) ? false : true;
        boolean z3 = (num3 == null || num3.intValue() == 0 || (intValue & 8) != 0) ? false : true;
        if (num4 != null && num4.intValue() != 0) {
            z = true;
        }
        return new ez2(z2, z3, z);
    }
}
