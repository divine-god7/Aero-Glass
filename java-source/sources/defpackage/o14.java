package defpackage;

import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o14 implements ThreadFactory {
    public static final /* synthetic */ o14 b = new o14(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ o14(byte b2) {
        this.a = b2;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case u42.s /* 0 */:
                return new n14(runnable, "fonts-androidx");
            default:
                Object obj = ow6.i;
                return new Thread(runnable, "ProcessStablePhenotypeFlag");
        }
    }
}
