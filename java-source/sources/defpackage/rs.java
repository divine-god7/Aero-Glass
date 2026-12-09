package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rs {
    public final int a;
    public final long b;
    public final String c;

    public rs(int i, long j, String str) {
        if (i == 0) {
            kp.t("Null status");
            throw null;
        }
        this.a = i;
        this.b = j;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rs)) {
            return false;
        }
        rs rsVar = (rs) obj;
        if (!ru3.a(this.a, rsVar.a) || this.b != rsVar.b) {
            return false;
        }
        String str = rsVar.c;
        String str2 = this.c;
        return str2 == null ? str == null : str2.equals(str);
    }

    public final int hashCode() {
        int D = (ru3.D(this.a) ^ 1000003) * 1000003;
        long j = this.b;
        int i = (D ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        String str = this.c;
        return (str == null ? 0 : str.hashCode()) ^ i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackendResponse{status=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "INVALID_PAYLOAD" : "FATAL_ERROR" : "TRANSIENT_ERROR" : "OK");
        sb.append(", nextRequestWaitMillis=");
        sb.append(this.b);
        sb.append(", updatedPseudonymousId=");
        return ru3.q(sb, this.c, "}");
    }
}
