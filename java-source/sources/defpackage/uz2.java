package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public enum uz2 implements dc3 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("LOG_ENVIRONMENT_UNKNOWN"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("LOG_ENVIRONMENT_AUTOPUSH"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("LOG_ENVIRONMENT_STAGING"),
    p("LOG_ENVIRONMENT_PROD");

    public final byte o;

    /* JADX WARN: Multi-variable type inference failed */
    uz2(String str) {
        this.o = r2;
    }

    @Override // defpackage.dc3
    public final int a() {
        return this.o;
    }
}
