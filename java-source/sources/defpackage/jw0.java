package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jw0 implements Executor {
    public static final jw0 p = new jw0(0);
    public static final /* synthetic */ jw0 q = new jw0(1);
    public final /* synthetic */ byte o;

    public /* synthetic */ jw0(byte b) {
        this.o = b;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.o) {
            case u42.s /* 0 */:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
