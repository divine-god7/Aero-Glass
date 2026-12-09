package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xr0 implements rb4 {
    public final CharSequence a;
    public final int b;
    public final pg1 c;

    public xr0(CharSequence charSequence, int i, pg1 pg1Var) {
        charSequence.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = pg1Var;
    }

    @Override // defpackage.rb4
    public final Iterator iterator() {
        return new wr0(this);
    }
}
