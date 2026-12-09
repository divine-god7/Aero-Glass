package defpackage;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class bf5 extends af5 {
    public bf5(ff5 ff5Var, WindowInsets windowInsets) {
        super(ff5Var, windowInsets);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public List<Rect> f(int i) {
        List<Rect> boundingRects;
        boundingRects = this.c.getBoundingRects(ef5.a(i));
        return boundingRects;
    }

    @Override // defpackage.ue5, defpackage.cf5
    public List<Rect> g(int i) {
        List<Rect> boundingRectsIgnoringVisibility;
        boundingRectsIgnoringVisibility = this.c.getBoundingRectsIgnoringVisibility(ef5.a(i));
        return boundingRectsIgnoringVisibility;
    }

    public bf5(ff5 ff5Var, bf5 bf5Var) {
        super(ff5Var, bf5Var);
    }

    @Override // defpackage.ue5, defpackage.cf5
    public void q() {
    }
}
