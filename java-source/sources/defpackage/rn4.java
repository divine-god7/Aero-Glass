package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class rn4 implements qn4 {
    public final mq o = new mq(0);

    public final boolean f(int i) {
        return (this.o.get() & i) != 0;
    }

    public final void g(int i) {
        mq mqVar;
        int i2;
        do {
            mqVar = this.o;
            i2 = mqVar.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!mqVar.compareAndSet(i2, i2 | i));
    }
}
