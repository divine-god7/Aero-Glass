package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ur4 implements rb4, n11 {
    public final rb4 a;
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public ur4(rb4 rb4Var, int i) {
        this.a = rb4Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // defpackage.n11
    public final rb4 a(int i) {
        return i >= this.b ? this : new ur4(this.a, i);
    }

    @Override // defpackage.rb4
    public final Iterator iterator() {
        return new k62(this);
    }
}
