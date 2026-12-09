package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public enum uq5 implements fs5 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("IAB_TCF_PURPOSE_UNKNOWN"),
    p("IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE"),
    q("IAB_TCF_PURPOSE_SELECT_BASIC_ADS"),
    r("IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE"),
    s("IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_CONTENT_PROFILE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF6("IAB_TCF_PURPOSE_SELECT_PERSONALISED_CONTENT"),
    t("IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF8("IAB_TCF_PURPOSE_MEASURE_CONTENT_PERFORMANCE"),
    u("IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS"),
    v("IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF11("IAB_TCF_PURPOSE_USE_LIMITED_DATA_TO_SELECT_CONTENT"),
    w("UNRECOGNIZED");

    public final int o;

    uq5(String str) {
        this.o = r2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.o);
    }

    @Override // defpackage.fs5
    public final int zza() {
        if (this != w) {
            return this.o;
        }
        byte[] bArr = ms5.a;
        kp.q("Can't get the number of an unknown enum value.");
        return 0;
    }
}
