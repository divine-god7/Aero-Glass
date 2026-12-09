package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z56 implements ThreadFactory {
    public final /* synthetic */ byte a;
    public final Object b;

    public z56(a86 a86Var) {
        this.a = (byte) 0;
        this.b = Executors.defaultThreadFactory();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Thread newThread = ((ThreadFactory) obj).newThread(runnable);
                newThread.setName("ScionFrontendApi");
                return newThread;
            case 1:
                return ((ThreadFactory) obj).newThread(new p54(runnable, (byte) 3));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Thread newThread2 = ((ThreadFactory) obj).newThread(runnable);
                newThread2.setName("ScionClientUpload");
                return newThread2;
            default:
                Thread newThread3 = Executors.defaultThreadFactory().newThread(new s51(runnable, (byte) 0));
                newThread3.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) obj).getAndIncrement());
                return newThread3;
        }
    }

    public /* synthetic */ z56(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public z56(mr6 mr6Var) {
        this.a = (byte) 2;
        this.b = Executors.defaultThreadFactory();
    }
}
