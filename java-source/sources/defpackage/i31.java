package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class i31 {
    public byte a = 1;
    public final o43 b;
    public o43 c;
    public o43 d;
    public int e;
    public int f;

    public i31(o43 o43Var) {
        this.b = o43Var;
        this.c = o43Var;
    }

    public final void a() {
        this.a = (byte) 1;
        this.c = this.b;
        this.f = 0;
    }

    public final boolean b() {
        m43 b = this.c.b.b();
        int a = b.a(6);
        return !(a == 0 || ((ByteBuffer) b.r).get(a + b.o) == 0) || this.e == 65039;
    }
}
