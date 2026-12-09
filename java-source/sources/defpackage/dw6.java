package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public enum dw6 implements p06 {
    /* JADX INFO: Fake field, exist only in values array */
    EF0("UNKNOWN_FORMAT"),
    /* JADX INFO: Fake field, exist only in values array */
    EF1("NV16"),
    /* JADX INFO: Fake field, exist only in values array */
    EF2("NV21"),
    /* JADX INFO: Fake field, exist only in values array */
    EF3("YV12"),
    /* JADX INFO: Fake field, exist only in values array */
    EF4("YUV_420_888"),
    /* JADX INFO: Fake field, exist only in values array */
    EF5("JPEG"),
    p("BITMAP"),
    /* JADX INFO: Fake field, exist only in values array */
    EF67("CM_SAMPLE_BUFFER_REF"),
    /* JADX INFO: Fake field, exist only in values array */
    EF74("UI_IMAGE"),
    /* JADX INFO: Fake field, exist only in values array */
    EF83("CV_PIXEL_BUFFER_REF");

    public final byte o;

    /* JADX WARN: Multi-variable type inference failed */
    dw6(String str) {
        this.o = r2;
    }

    @Override // defpackage.p06
    public final int zza() {
        return this.o;
    }
}
