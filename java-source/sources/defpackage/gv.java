package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gv extends u34 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public gv(long j, String str, String str2, String str3, String str4) {
        if (str == null) {
            kp.t("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            kp.t("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            kp.t("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u34)) {
            return false;
        }
        gv gvVar = (gv) ((u34) obj);
        return this.b.equals(gvVar.b) && this.c.equals(gvVar.c) && this.d.equals(gvVar.d) && this.e.equals(gvVar.e) && this.f == gvVar.f;
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        long j = this.f;
        return ((int) ((j >>> 32) ^ j)) ^ hashCode;
    }

    public final String toString() {
        return "RolloutAssignment{rolloutId=" + this.b + ", parameterKey=" + this.c + ", parameterValue=" + this.d + ", variantId=" + this.e + ", templateVersion=" + this.f + "}";
    }
}
