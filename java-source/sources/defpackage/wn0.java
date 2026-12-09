package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public enum wn0 implements dc3 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("COLLECTION_UNKNOWN"),
    p("COLLECTION_SDK_NOT_INSTALLED"),
    q("COLLECTION_ENABLED"),
    r("COLLECTION_DISABLED"),
    /* JADX INFO: Fake field, exist only in values array */
    EF43("COLLECTION_DISABLED_REMOTE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF51("COLLECTION_SAMPLED");

    public final byte o;

    /* JADX WARN: Multi-variable type inference failed */
    wn0(String str) {
        this.o = r2;
    }

    @Override // defpackage.dc3
    public final int a() {
        return this.o;
    }
}
