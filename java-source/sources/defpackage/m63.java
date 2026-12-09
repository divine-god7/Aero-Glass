package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m63 implements i33 {
    public final l63 a;

    public m63(l63 l63Var) {
        this.a = l63Var;
    }

    @Override // defpackage.i33
    public final int a(q92 q92Var, List list, int i) {
        return this.a.a(q92Var, a57.a(q92Var), i);
    }

    @Override // defpackage.i33
    public final int b(q92 q92Var, List list, int i) {
        return this.a.b(q92Var, a57.a(q92Var), i);
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        return this.a.c(k33Var, a57.a(k33Var), j);
    }

    @Override // defpackage.i33
    public final int d(q92 q92Var, List list, int i) {
        return this.a.d(q92Var, a57.a(q92Var), i);
    }

    @Override // defpackage.i33
    public final int e(q92 q92Var, List list, int i) {
        return this.a.e(q92Var, a57.a(q92Var), i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m63) && x92.j(this.a, ((m63) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.a + ")";
    }
}
