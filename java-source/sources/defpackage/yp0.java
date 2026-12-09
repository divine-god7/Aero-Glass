package defpackage;

import android.os.Build;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class yp0 {
    public static final Set a = aq.E0(new String[]{"oneplus", "oppo", "realme", "xiaomi", "redmi", "poco"});

    public static final boolean a() {
        String str = Build.MANUFACTURER;
        str.getClass();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = str.toLowerCase(locale);
        lowerCase.getClass();
        return a.contains(lowerCase);
    }
}
