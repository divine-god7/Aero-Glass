package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x53 {
    public final long a;

    public /* synthetic */ x53(long j) {
        this.a = j;
    }

    public static final /* synthetic */ x53 a(long j) {
        return new x53(j);
    }

    public static long b(long j, long j2) {
        short intBitsToFloat = (short) Float.intBitsToFloat((int) (j2 >> 32));
        return ((j & 2147483647L) << 1) | 1 | (((((short) Float.intBitsToFloat((int) (j2 & 4294967295L))) & 65535) | (intBitsToFloat << 16)) << 32);
    }

    public static final boolean c(long j) {
        return (j & 1) != 0;
    }

    public static final long d(long j) {
        int i = (int) (j >>> 32);
        return (Float.floatToRawIntBits((short) (i & 65535)) & 4294967295L) | (Float.floatToRawIntBits((short) (i >>> 16)) << 32);
    }

    public static final long e(long j) {
        return (j >> 1) & 2147483647L;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x53) {
            return this.a == ((x53) obj).a;
        }
        return false;
    }

    public final /* synthetic */ long f() {
        return this.a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "IndirectPointerEventData(packedValue=" + this.a + ")";
    }
}
