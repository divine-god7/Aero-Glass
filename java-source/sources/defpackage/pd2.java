package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pd2 {
    public final HashMap a = new HashMap();
    public final int b;

    public pd2(int i) {
        this.b = i;
    }

    public static String a(int i, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i) {
                return str.substring(0, i);
            }
        }
        return str;
    }

    public final synchronized boolean b(String str) {
        String a = a(this.b, "com.crashlytics.version-control-info");
        if (this.a.size() >= 64 && !this.a.containsKey(a)) {
            Log.w("FirebaseCrashlytics", "Ignored entry \"com.crashlytics.version-control-info\" when adding custom keys. Maximum allowable: 64", null);
            return false;
        }
        String a2 = a(this.b, str);
        String str2 = (String) this.a.get(a);
        if (str2 == null ? a2 == null : str2.equals(a2)) {
            return false;
        }
        this.a.put(a, a2);
        return true;
    }

    public final synchronized void c(Map map) {
        try {
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw new IllegalArgumentException("Custom attribute key must not be null.");
                }
                String a = a(this.b, str);
                if (this.a.size() >= 64 && !this.a.containsKey(a)) {
                    i++;
                }
                String str2 = (String) entry.getValue();
                this.a.put(a, str2 == null ? "" : a(this.b, str2));
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " entries when adding custom keys. Maximum allowable: 64", null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
