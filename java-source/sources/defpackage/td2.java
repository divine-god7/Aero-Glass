package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class td2 implements zg1, Serializable {
    public final byte o;

    /* JADX WARN: Multi-variable type inference failed */
    public td2(int i) {
        this.o = i;
    }

    @Override // defpackage.zg1
    public final int c() {
        return this.o;
    }

    public final String toString() {
        fz3.a.getClass();
        return gz3.a(this);
    }
}
