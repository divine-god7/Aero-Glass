package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nt1 extends Exception {
    public final /* synthetic */ byte o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nt1(String str, Throwable th) {
        super(str, th);
        this.o = (byte) 2;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        switch (this.o) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return this;
            default:
                return super.fillInStackTrace();
        }
    }
}
