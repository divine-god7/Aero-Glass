package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class xh1 implements rb4 {
    public final zf1 a;
    public final bg1 b;

    public xh1(zf1 zf1Var, bg1 bg1Var) {
        this.a = zf1Var;
        this.b = bg1Var;
    }

    @Override // defpackage.rb4
    public final Iterator iterator() {
        return new wh1(this);
    }
}
