package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wo {
    public final String a;
    public final l5 b;

    public wo(String str, l5 l5Var) {
        String str2 = Build.MODEL;
        String str3 = Build.VERSION.RELEASE;
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.a = str;
        this.b = l5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wo)) {
            return false;
        }
        wo woVar = (wo) obj;
        if (!x92.j(this.a, woVar.a)) {
            return false;
        }
        String str = Build.MODEL;
        if (!x92.j(str, str)) {
            return false;
        }
        String str2 = Build.VERSION.RELEASE;
        return x92.j(str2, str2) && this.b.equals(woVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((uz2.p.hashCode() + nt4.a((((Build.MODEL.hashCode() + (this.a.hashCode() * 31)) * 31) + 49441081) * 31, 31, Build.VERSION.RELEASE)) * 31);
    }

    public final String toString() {
        return "ApplicationInfo(appId=" + this.a + ", deviceModel=" + Build.MODEL + ", sessionSdkVersion=4.0.1, osVersion=" + Build.VERSION.RELEASE + ", logEnvironment=" + uz2.p + ", androidAppInfo=" + this.b + ')';
    }
}
