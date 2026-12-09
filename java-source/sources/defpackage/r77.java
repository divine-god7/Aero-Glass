package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r77 {
    public int a;
    public final int b;
    public r77 c;
    public final HashMap d = new HashMap(0);

    public r77(int i, int i2) {
        if (i > i2) {
            kp.k();
            throw null;
        }
        this.a = i;
        this.b = i2;
        this.c = null;
    }

    public final String toString() {
        int identityHashCode = System.identityHashCode(this);
        return ge.h(identityHashCode, "Node", new StringBuilder(String.valueOf(identityHashCode).length() + 4));
    }
}
