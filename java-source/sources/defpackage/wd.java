package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wd implements i33 {
    public final /* synthetic */ y75 a;
    public final /* synthetic */ gl2 b;

    public wd(y75 y75Var, gl2 gl2Var) {
        this.a = y75Var;
        this.b = gl2Var;
    }

    @Override // defpackage.i33
    public final int a(q92 q92Var, List list, int i) {
        y75 y75Var = this.a;
        ViewGroup.LayoutParams layoutParams = y75Var.getLayoutParams();
        layoutParams.getClass();
        y75Var.measure(zd.f(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return y75Var.getMeasuredHeight();
    }

    @Override // defpackage.i33
    public final int b(q92 q92Var, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        y75 y75Var = this.a;
        ViewGroup.LayoutParams layoutParams = y75Var.getLayoutParams();
        layoutParams.getClass();
        y75Var.measure(makeMeasureSpec, zd.f(0, i, layoutParams.height));
        return y75Var.getMeasuredWidth();
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        y75 y75Var = this.a;
        int childCount = y75Var.getChildCount();
        t31 t31Var = t31.o;
        if (childCount == 0) {
            return k33Var.z0(od0.j(j), od0.i(j), t31Var, new w5((byte) 8));
        }
        if (od0.j(j) != 0) {
            y75Var.getChildAt(0).setMinimumWidth(od0.j(j));
        }
        if (od0.i(j) != 0) {
            y75Var.getChildAt(0).setMinimumHeight(od0.i(j));
        }
        int j2 = od0.j(j);
        int h = od0.h(j);
        ViewGroup.LayoutParams layoutParams = y75Var.getLayoutParams();
        layoutParams.getClass();
        int f = zd.f(j2, h, layoutParams.width);
        int i = od0.i(j);
        int g = od0.g(j);
        ViewGroup.LayoutParams layoutParams2 = y75Var.getLayoutParams();
        layoutParams2.getClass();
        y75Var.measure(f, zd.f(i, g, layoutParams2.height));
        return k33Var.z0(y75Var.getMeasuredWidth(), y75Var.getMeasuredHeight(), t31Var, new sd(y75Var, this.b, (byte) 2));
    }

    @Override // defpackage.i33
    public final int d(q92 q92Var, List list, int i) {
        y75 y75Var = this.a;
        ViewGroup.LayoutParams layoutParams = y75Var.getLayoutParams();
        layoutParams.getClass();
        y75Var.measure(zd.f(0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return y75Var.getMeasuredHeight();
    }

    @Override // defpackage.i33
    public final int e(q92 q92Var, List list, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        y75 y75Var = this.a;
        ViewGroup.LayoutParams layoutParams = y75Var.getLayoutParams();
        layoutParams.getClass();
        y75Var.measure(makeMeasureSpec, zd.f(0, i, layoutParams.height));
        return y75Var.getMeasuredWidth();
    }
}
