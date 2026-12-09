package defpackage;

import android.text.SegmentFinder;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gh extends SegmentFinder {
    public final /* synthetic */ c23 a;

    public gh(c23 c23Var) {
        this.a = c23Var;
    }

    public final int nextEndBoundary(int i) {
        return this.a.u(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.v(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.z(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.A(i);
    }
}
