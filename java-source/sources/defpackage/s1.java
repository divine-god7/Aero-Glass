package defpackage;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class s1 extends ClickableSpan {
    public final int o;
    public final m2 p;
    public final int q;

    public s1(int i, m2 m2Var, int i2) {
        this.o = i;
        this.p = m2Var;
        this.q = i2;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.o);
        this.p.a.performAction(this.q, bundle);
    }
}
