package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p54 implements Runnable {
    public final /* synthetic */ byte o;
    public final Runnable p;

    public /* synthetic */ p54(Runnable runnable, byte b) {
        this.o = b;
        this.p = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        Runnable runnable = this.p;
        switch (b) {
            case u42.s /* 0 */:
                try {
                    runnable.run();
                    break;
                } catch (Exception e) {
                    t47.b("Executor", "Background execution failure.", e);
                    return;
                }
            case 1:
                runnable.run();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Deque deque = (Deque) a53.p.get();
                o35.t(deque);
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                }
                break;
            default:
                a53.p.set(new ArrayDeque());
                runnable.run();
                break;
        }
    }

    public String toString() {
        switch (this.o) {
            case 1:
                return this.p.toString();
            default:
                return super.toString();
        }
    }
}
