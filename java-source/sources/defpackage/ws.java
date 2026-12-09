package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ws extends ak0 {
    public final String b;
    public final String c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final zj0 k;
    public final dj0 l;
    public final aj0 m;

    public ws(String str, String str2, int i, String str3, String str4, String str5, String str6, String str7, String str8, zj0 zj0Var, dj0 dj0Var, aj0 aj0Var) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
        this.j = str8;
        this.k = zj0Var;
        this.l = dj0Var;
        this.m = aj0Var;
    }

    public final vs a() {
        vs vsVar = new vs();
        vsVar.a = this.b;
        vsVar.b = this.c;
        vsVar.c = this.d;
        vsVar.d = this.e;
        vsVar.e = this.f;
        vsVar.f = this.g;
        vsVar.g = this.h;
        vsVar.h = this.i;
        vsVar.i = this.j;
        vsVar.j = this.k;
        vsVar.k = this.l;
        vsVar.l = this.m;
        vsVar.m = (byte) 1;
        return vsVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ak0) {
            ws wsVar = (ws) ((ak0) obj);
            if (this.b.equals(wsVar.b) && this.c.equals(wsVar.c) && this.d == wsVar.d && this.e.equals(wsVar.e)) {
                String str = wsVar.f;
                String str2 = this.f;
                if (str2 != null ? str2.equals(str) : str == null) {
                    String str3 = wsVar.g;
                    String str4 = this.g;
                    if (str4 != null ? str4.equals(str3) : str3 == null) {
                        String str5 = wsVar.h;
                        String str6 = this.h;
                        if (str6 != null ? str6.equals(str5) : str5 == null) {
                            if (this.i.equals(wsVar.i) && this.j.equals(wsVar.j)) {
                                zj0 zj0Var = wsVar.k;
                                zj0 zj0Var2 = this.k;
                                if (zj0Var2 != null ? zj0Var2.equals(zj0Var) : zj0Var == null) {
                                    dj0 dj0Var = wsVar.l;
                                    dj0 dj0Var2 = this.l;
                                    if (dj0Var2 != null ? dj0Var2.equals(dj0Var) : dj0Var == null) {
                                        aj0 aj0Var = wsVar.m;
                                        aj0 aj0Var2 = this.m;
                                        if (aj0Var2 != null ? aj0Var2.equals(aj0Var) : aj0Var == null) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d) * 1000003) ^ this.e.hashCode()) * 1000003;
        String str = this.f;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.g;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.h;
        int hashCode4 = (((((hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003) ^ this.i.hashCode()) * 1000003) ^ this.j.hashCode()) * 1000003;
        zj0 zj0Var = this.k;
        int hashCode5 = (hashCode4 ^ (zj0Var == null ? 0 : zj0Var.hashCode())) * 1000003;
        dj0 dj0Var = this.l;
        int hashCode6 = (hashCode5 ^ (dj0Var == null ? 0 : dj0Var.hashCode())) * 1000003;
        aj0 aj0Var = this.m;
        return hashCode6 ^ (aj0Var != null ? aj0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.b + ", gmpAppId=" + this.c + ", platform=" + this.d + ", installationUuid=" + this.e + ", firebaseInstallationId=" + this.f + ", firebaseAuthenticationToken=" + this.g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.i + ", displayVersion=" + this.j + ", session=" + this.k + ", ndkPayload=" + this.l + ", appExitInfo=" + this.m + "}";
    }
}
