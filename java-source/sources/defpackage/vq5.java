package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public enum vq5 implements fs5 {
    p("PURPOSE_RESTRICTION_NOT_ALLOWED"),
    q("PURPOSE_RESTRICTION_REQUIRE_CONSENT"),
    r("PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST"),
    s("PURPOSE_RESTRICTION_UNDEFINED"),
    t("UNRECOGNIZED");

    public final int o;

    vq5(String str) {
        this.o = r2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.o);
    }

    @Override // defpackage.fs5
    public final int zza() {
        if (this != t) {
            return this.o;
        }
        byte[] bArr = ms5.a;
        kp.q("Can't get the number of an unknown enum value.");
        return 0;
    }
}
