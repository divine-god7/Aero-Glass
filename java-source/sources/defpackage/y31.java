package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y31 {
    public final b41 a;
    public final byte[] b;

    public y31(b41 b41Var, byte[] bArr) {
        if (b41Var == null) {
            kp.t("encoding is null");
            throw null;
        }
        if (bArr == null) {
            kp.t("bytes is null");
            throw null;
        }
        this.a = b41Var;
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y31)) {
            return false;
        }
        y31 y31Var = (y31) obj;
        if (this.a.equals(y31Var.a)) {
            return Arrays.equals(this.b, y31Var.b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
