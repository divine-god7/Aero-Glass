package defpackage;

import java.io.Closeable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sq5 implements Closeable {
    public static final e61 p = new e61((byte) 2);
    public int o;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.o;
        if (i <= 0) {
            throw new AssertionError("Mismatched calls to RecursionDepth (possible error in core library)");
        }
        this.o = i - 1;
    }
}
