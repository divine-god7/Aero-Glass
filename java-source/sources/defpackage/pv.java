package defpackage;

import android.util.Base64;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pv {
    public final String a;
    public final byte[] b;
    public final jv3 c;

    public pv(String str, byte[] bArr, jv3 jv3Var) {
        this.a = str;
        this.b = bArr;
        this.c = jv3Var;
    }

    public static ki0 a() {
        ki0 ki0Var = new ki0((byte) 5, false);
        ki0Var.r = jv3.o;
        return ki0Var;
    }

    public final pv b(jv3 jv3Var) {
        ki0 a = a();
        a.A(this.a);
        if (jv3Var == null) {
            kp.t("Null priority");
            return null;
        }
        a.r = jv3Var;
        a.p = this.b;
        return a.a();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pv) {
            pv pvVar = (pv) obj;
            if (this.a.equals(pvVar.a) && Arrays.equals(this.b, pvVar.b) && this.c.equals(pvVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String encodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        return ru3.q(sb, encodeToString, ")");
    }
}
