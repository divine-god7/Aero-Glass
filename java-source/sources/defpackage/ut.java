package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ut extends kj0 {
    public final String a;
    public final String b;
    public final List c;
    public final kj0 d;
    public final int e;

    public ut(String str, String str2, List list, kj0 kj0Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = kj0Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof kj0) {
            ut utVar = (ut) ((kj0) obj);
            if (this.a.equals(utVar.a)) {
                String str = utVar.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(utVar.c)) {
                        kj0 kj0Var = utVar.d;
                        kj0 kj0Var2 = this.d;
                        if (kj0Var2 != null ? kj0Var2.equals(kj0Var) : kj0Var == null) {
                            if (this.e == utVar.e) {
                                return true;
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
        String str = this.b;
        int hashCode2 = (((hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        kj0 kj0Var = this.d;
        return this.e ^ ((hashCode2 ^ (kj0Var != null ? kj0Var.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return nt4.b(this.e, "}", sb);
    }
}
