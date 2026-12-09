package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ob4 extends u94 {
    public final /* synthetic */ AtomicReferenceArray v;

    public ob4(long j, ob4 ob4Var, int i) {
        super(j, ob4Var, i);
        this.v = new AtomicReferenceArray(nb4.f);
    }

    @Override // defpackage.u94
    public final int g() {
        return nb4.f;
    }

    @Override // defpackage.u94
    public final void h(int i, rh0 rh0Var) {
        this.v.set(i, nb4.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.s + ", hashCode=" + hashCode() + ']';
    }
}
