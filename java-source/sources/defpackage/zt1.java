package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zt1 implements au1 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public zt1(int i) {
        this.a = i;
        if (i > 0) {
            return;
        }
        k72.a("Provided count should be larger than zero");
    }

    @Override // defpackage.au1
    public final ArrayList a(tu0 tu0Var, int i, int i2) {
        return h27.b(i, this.a, i2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zt1) {
            return this.a == ((zt1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.a;
    }
}
