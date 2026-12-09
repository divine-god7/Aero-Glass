package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t91 implements rb4 {
    public final rb4 a;
    public final bg1 b;
    public final bg1 c;

    public t91(rb4 rb4Var, bg1 bg1Var, bg1 bg1Var2) {
        this.a = rb4Var;
        this.b = bg1Var;
        this.c = bg1Var2;
    }

    @Override // defpackage.rb4
    public final Iterator iterator() {
        return new s91(this);
    }
}
