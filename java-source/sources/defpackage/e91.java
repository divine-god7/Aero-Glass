package defpackage;

import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class e91 {
    public final CountDownLatch a;
    public li0 b = null;

    public e91(CountDownLatch countDownLatch) {
        this.a = countDownLatch;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e91)) {
            return false;
        }
        e91 e91Var = (e91) obj;
        return this.a.equals(e91Var.a) && x92.j(this.b, e91Var.b);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        li0 li0Var = this.b;
        return hashCode + (li0Var == null ? 0 : li0Var.hashCode());
    }

    public final String toString() {
        return "Dependency(latch=" + this.a + ", subscriber=" + this.b + ')';
    }
}
