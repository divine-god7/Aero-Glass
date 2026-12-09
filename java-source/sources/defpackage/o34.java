package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o34 extends ViewGroup {
    public final byte o;
    public final ArrayList p;
    public final ArrayList q;
    public final q72 r;
    public int s;

    public o34(Context context) {
        super(context);
        this.o = (byte) 5;
        ArrayList arrayList = new ArrayList();
        this.p = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.q = arrayList2;
        this.r = new q72();
        setClipChildren(false);
        p34 p34Var = new p34(context);
        addView(p34Var);
        arrayList.add(p34Var);
        arrayList2.add(p34Var);
        this.s = 1;
        setTag(2131296365, Boolean.TRUE);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
