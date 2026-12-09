package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lv {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final byte e;
    public final q72 f;

    /* JADX WARN: Multi-variable type inference failed */
    public lv(String str, String str2, String str3, String str4, int i, q72 q72Var) {
        if (str == null) {
            kp.t("Null appIdentifier");
            throw null;
        }
        this.a = str;
        if (str2 == null) {
            kp.t("Null versionCode");
            throw null;
        }
        this.b = str2;
        if (str3 == null) {
            kp.t("Null versionName");
            throw null;
        }
        this.c = str3;
        if (str4 == null) {
            kp.t("Null installUuid");
            throw null;
        }
        this.d = str4;
        this.e = i;
        this.f = q72Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lv) {
            lv lvVar = (lv) obj;
            return this.a.equals(lvVar.a) && this.b.equals(lvVar.b) && this.c.equals(lvVar.c) && this.d.equals(lvVar.d) && this.e == lvVar.e && this.f == lvVar.f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() ^ ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e) * 1000003);
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.a + ", versionCode=" + this.b + ", versionName=" + this.c + ", installUuid=" + this.d + ", deliveryMechanism=" + ((int) this.e) + ", developmentPlatformProvider=" + this.f + "}";
    }
}
