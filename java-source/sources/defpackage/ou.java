package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ou {
    public final String a;
    public final Integer b;
    public final y31 c;
    public final long d;
    public final long e;
    public final Map f;
    public final Integer g;
    public final String h;
    public final byte[] i;
    public final byte[] j;
    public final List k;
    public final String l;

    public ou(String str, Integer num, y31 y31Var, long j, long j2, HashMap hashMap, Integer num2, String str2, byte[] bArr, byte[] bArr2, List list, String str3) {
        this.a = str;
        this.b = num;
        this.c = y31Var;
        this.d = j;
        this.e = j2;
        this.f = hashMap;
        this.g = num2;
        this.h = str2;
        this.i = bArr;
        this.j = bArr2;
        this.k = list;
        this.l = str3;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final nu c() {
        nu nuVar = new nu();
        String str = this.a;
        if (str == null) {
            kp.t("Null transportName");
            return null;
        }
        nuVar.a = str;
        nuVar.d = this.b;
        nuVar.e = this.g;
        nuVar.b = this.h;
        nuVar.j = this.i;
        nuVar.k = this.j;
        nuVar.l = this.k;
        nuVar.c = this.l;
        y31 y31Var = this.c;
        if (y31Var == null) {
            kp.t("Null encodedPayload");
            return null;
        }
        nuVar.f = y31Var;
        nuVar.g = Long.valueOf(this.d);
        nuVar.h = Long.valueOf(this.e);
        nuVar.i = new HashMap(this.f);
        return nuVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ou) {
            ou ouVar = (ou) obj;
            if (this.a.equals(ouVar.a)) {
                Integer num = ouVar.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.c.equals(ouVar.c) && this.d == ouVar.d && this.e == ouVar.e && this.f.equals(ouVar.f)) {
                        Integer num3 = ouVar.g;
                        Integer num4 = this.g;
                        if (num4 != null ? num4.equals(num3) : num3 == null) {
                            String str = ouVar.h;
                            String str2 = this.h;
                            if (str2 != null ? str2.equals(str) : str == null) {
                                if (Arrays.equals(this.i, ouVar.i) && Arrays.equals(this.j, ouVar.j)) {
                                    List list = ouVar.k;
                                    List list2 = this.k;
                                    if (list2 != null ? list2.equals(list) : list == null) {
                                        String str3 = ouVar.l;
                                        String str4 = this.l;
                                        if (str4 != null ? str4.equals(str3) : str3 == null) {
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
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int hashCode2 = (((hashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (hashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        int hashCode3 = (((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode()) * 1000003;
        Integer num2 = this.g;
        int hashCode4 = (hashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.h;
        int hashCode5 = (((((hashCode4 ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ Arrays.hashCode(this.i)) * 1000003) ^ Arrays.hashCode(this.j)) * 1000003;
        List list = this.k;
        int hashCode6 = (hashCode5 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        String str2 = this.l;
        return hashCode6 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventInternal{transportName=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", encodedPayload=");
        sb.append(this.c);
        sb.append(", eventMillis=");
        sb.append(this.d);
        sb.append(", uptimeMillis=");
        sb.append(this.e);
        sb.append(", autoMetadata=");
        sb.append(this.f);
        sb.append(", productId=");
        sb.append(this.g);
        sb.append(", pseudonymousId=");
        sb.append(this.h);
        sb.append(", experimentIdsClear=");
        sb.append(Arrays.toString(this.i));
        sb.append(", experimentIdsEncrypted=");
        sb.append(Arrays.toString(this.j));
        sb.append(", experimentIdsEncryptedList=");
        sb.append(this.k);
        sb.append(", pseudonymousIdUpdateReceiverClassName=");
        return ru3.q(sb, this.l, "}");
    }
}
