package defpackage;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class w0 extends sx3 {
    @Override // defpackage.sx3
    public final int a(int i) {
        return nz5.k(e().nextInt(), i);
    }

    @Override // defpackage.sx3
    public final float b() {
        return e().nextFloat();
    }

    @Override // defpackage.sx3
    public final int c() {
        return e().nextInt();
    }

    public Random e() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        current.getClass();
        return current;
    }
}
