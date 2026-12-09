package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h95 implements i95 {
    public final byte[] a;

    public h95(byte[] bArr) {
        this.a = bArr;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h95) && Arrays.equals(((h95) obj).a, this.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }
}
