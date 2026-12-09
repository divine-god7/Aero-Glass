package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zu extends vz2 {
    public final long a;
    public final Integer b;
    public final x90 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final ka3 h;
    public final v51 i;

    public zu(long j, Integer num, x90 x90Var, long j2, byte[] bArr, String str, long j3, ka3 ka3Var, v51 v51Var) {
        this.a = j;
        this.b = num;
        this.c = x90Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = ka3Var;
        this.i = v51Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof vz2) {
            vz2 vz2Var = (vz2) obj;
            zu zuVar = (zu) vz2Var;
            if (this.a == zuVar.a) {
                Integer num = zuVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    x90 x90Var = zuVar.c;
                    x90 x90Var2 = this.c;
                    if (x90Var2 != null ? x90Var2.equals(x90Var) : x90Var == null) {
                        if (this.d == zuVar.d) {
                            if (Arrays.equals(this.e, vz2Var instanceof zu ? ((zu) vz2Var).e : zuVar.e)) {
                                String str = zuVar.f;
                                String str2 = this.f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.g == zuVar.g) {
                                        ka3 ka3Var = zuVar.h;
                                        ka3 ka3Var2 = this.h;
                                        if (ka3Var2 != null ? ka3Var2.equals(ka3Var) : ka3Var == null) {
                                            v51 v51Var = zuVar.i;
                                            v51 v51Var2 = this.i;
                                            if (v51Var2 != null ? v51Var2.equals(v51Var) : v51Var == null) {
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
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode = (i ^ (num == null ? 0 : num.hashCode())) * 1000003;
        x90 x90Var = this.c;
        int hashCode2 = (hashCode ^ (x90Var == null ? 0 : x90Var.hashCode())) * 1000003;
        long j2 = this.d;
        int hashCode3 = (((hashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int hashCode4 = (hashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i2 = (hashCode4 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        ka3 ka3Var = this.h;
        int hashCode5 = (i2 ^ (ka3Var == null ? 0 : ka3Var.hashCode())) * 1000003;
        v51 v51Var = this.i;
        return hashCode5 ^ (v51Var != null ? v51Var.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + "}";
    }
}
