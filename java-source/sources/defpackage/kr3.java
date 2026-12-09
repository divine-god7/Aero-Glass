package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class kr3 extends CancellationException {
    public final /* synthetic */ byte o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kr3(String str, byte b) {
        super(str);
        this.o = b;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.o) {
            case u42.s /* 0 */:
                setStackTrace(o46.a);
                break;
            default:
                setStackTrace(q46.a);
                break;
        }
        return this;
    }
}
