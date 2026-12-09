package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zd extends ViewGroup implements ib0, xj3, yc3 {
    public static final w5 O = new w5(6);
    public i64 A;
    public final int[] B;
    public long C;
    public ff5 D;
    public bg1 E;
    public final ud F;
    public final ud G;
    public bg1 H;
    public final int[] I;
    public int J;
    public int K;
    public final av1 L;
    public boolean M;
    public final gl2 N;
    public final da3 o;
    public final View p;
    public final wj3 q;
    public zf1 r;
    public boolean s;
    public zf1 t;
    public zf1 u;
    public g53 v;
    public bg1 w;
    public tu0 x;
    public bg1 y;
    public br2 z;

    public zd(Context context, gh1 gh1Var, int i, da3 da3Var, View view, wj3 wj3Var) {
        super(context);
        this.o = da3Var;
        this.p = view;
        this.q = wj3Var;
        q83 q83Var = cg5.a;
        setTag(2131296324, gh1Var);
        byte b = 0;
        setSaveFromParentEnabled(false);
        addView(view);
        y75 y75Var = (y75) this;
        vd vdVar = new vd(y75Var);
        int i2 = v75.a;
        me5.a(this, vdVar);
        q75.b(this, this);
        this.r = new f5((byte) 5);
        this.t = new f5((byte) 6);
        this.u = new f5((byte) 7);
        d53 d53Var = d53.a;
        this.v = d53Var;
        this.x = n63.d();
        this.B = new int[2];
        this.C = 0L;
        this.F = new ud(y75Var, b);
        byte b2 = 1;
        this.G = new ud(y75Var, b2);
        this.I = new int[2];
        this.J = Integer.MIN_VALUE;
        this.K = Integer.MIN_VALUE;
        this.L = new av1((byte) 22);
        byte b3 = 3;
        gl2 gl2Var = new gl2(3);
        gl2Var.C = y75Var;
        g53 b4 = va4.b(e44.O(d53Var, ec.a, da3Var), true, new w5((byte) 7));
        et3 et3Var = new et3();
        et3Var.a = new td(y75Var, (byte) 2);
        ya yaVar = new ya();
        ya yaVar2 = et3Var.b;
        if (yaVar2 != null) {
            yaVar2.p = null;
        }
        et3Var.b = yaVar;
        yaVar.p = et3Var;
        setOnRequestDisallowInterceptTouchEvent$ui(yaVar);
        g53 f = d7.F(d7.p(b4.f(et3Var), new rd(y75Var, gl2Var, y75Var)), new sd(y75Var, gl2Var, b)).f(new g00(new td(y75Var, b)));
        gl2Var.e0(this.v.f(f));
        this.w = new m(gl2Var, f, b3);
        gl2Var.a0(this.x);
        this.y = new w((Object) gl2Var, (byte) 9);
        gl2Var.a0 = new sd(y75Var, gl2Var, b2);
        gl2Var.b0 = new td(y75Var, b2);
        gl2Var.d0(new wd(y75Var, gl2Var));
        this.N = gl2Var;
    }

    public static v72 d(v72 v72Var, int i, int i2, int i3, int i4) {
        int i5 = v72Var.a - i;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = v72Var.b - i2;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = v72Var.c - i3;
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = v72Var.d - i4;
        return v72.b(i5, i6, i7, i8 >= 0 ? i8 : 0);
    }

    public static int f(int i, int i2, int i3) {
        return (i3 >= 0 || i == i2) ? View.MeasureSpec.makeMeasureSpec(b33.y(i3, i, i2), 1073741824) : (i3 != -2 || i2 == Integer.MAX_VALUE) ? (i3 != -1 || i2 == Integer.MAX_VALUE) ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(i2, 1073741824) : View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE);
    }

    private final yj3 getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            h72.b("Expected AndroidViewHolder to be attached when observing reads.");
        }
        return ((n6) this.q).getSnapshotObserver();
    }

    public static final void i(y75 y75Var) {
        if (y75Var.s && y75Var.isAttachedToWindow() && y75Var.p.getParent() == y75Var) {
            yj3 snapshotObserver = y75Var.getSnapshotObserver();
            snapshotObserver.a.d(y75Var, O, y75Var.r);
        }
    }

    @Override // defpackage.xj3
    public final boolean F() {
        return isAttachedToWindow();
    }

    @Override // defpackage.ib0
    public final void a() {
        this.u.a();
    }

    @Override // defpackage.yc3
    public final ff5 b(View view, ff5 ff5Var) {
        this.D = new ff5(ff5Var);
        return e(ff5Var);
    }

    @Override // defpackage.ib0
    public final void c() {
        this.t.a();
        removeAllViewsInLayout();
    }

    public final ff5 e(ff5 ff5Var) {
        cf5 cf5Var = ff5Var.a;
        v72 i = cf5Var.i(-1);
        v72 v72Var = v72.e;
        if (!i.equals(v72Var) || !cf5Var.j(-9).equals(v72Var) || cf5Var.h() != null) {
            n72 n72Var = this.N.T.c;
            if (n72Var.p0.B) {
                long M = u42.M(n72Var.U(0L));
                int i2 = (int) (M >> 32);
                if (i2 < 0) {
                    i2 = 0;
                }
                int i3 = (int) (M & 4294967295L);
                if (i3 < 0) {
                    i3 = 0;
                }
                long S = w70.B(n72Var).S();
                int i4 = (int) (S >> 32);
                int i5 = (int) (S & 4294967295L);
                long j = n72Var.q;
                long M2 = u42.M(n72Var.U((Float.floatToRawIntBits((int) (j >> 32)) << 32) | (Float.floatToRawIntBits((int) (j & 4294967295L)) & 4294967295L)));
                int i6 = i4 - ((int) (M2 >> 32));
                if (i6 < 0) {
                    i6 = 0;
                }
                int i7 = i5 - ((int) (4294967295L & M2));
                int i8 = i7 >= 0 ? i7 : 0;
                if (i2 != 0 || i3 != 0 || i6 != 0 || i8 != 0) {
                    return ff5Var.a.r(i2, i3, i6, i8);
                }
            }
        }
        return ff5Var;
    }

    public final void g() {
        View view = this.p;
        if (view.getParent() != this) {
            addView(view);
        } else {
            this.t.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        int[] iArr = this.I;
        getLocationInWindow(iArr);
        int i = iArr[0];
        region.op(i, iArr[1], getWidth() + i, getHeight() + iArr[1], Region.Op.DIFFERENCE);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final tu0 getDensity() {
        return this.x;
    }

    public final View getInteropView() {
        return this.p;
    }

    public final gl2 getLayoutNode() {
        return this.N;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        ViewGroup.LayoutParams layoutParams = this.p.getLayoutParams();
        return layoutParams == null ? new ViewGroup.LayoutParams(-1, -1) : layoutParams;
    }

    public final br2 getLifecycleOwner() {
        return this.z;
    }

    public final g53 getModifier() {
        return this.v;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        this.L.getClass();
        return 0;
    }

    public final bg1 getOnDensityChanged$ui() {
        return this.y;
    }

    public final bg1 getOnModifierChanged$ui() {
        return this.w;
    }

    public final bg1 getOnRequestDisallowInterceptTouchEvent$ui() {
        return this.H;
    }

    public final zf1 getRelease() {
        return this.u;
    }

    public final zf1 getReset() {
        return this.t;
    }

    public final i64 getSavedStateRegistryOwner() {
        return this.A;
    }

    public final zf1 getUpdate() {
        return this.r;
    }

    public final View getView() {
        return this.p;
    }

    public final void h() {
        int i;
        int i2 = this.J;
        if (i2 == Integer.MIN_VALUE || (i = this.K) == Integer.MIN_VALUE) {
            return;
        }
        measure(i2, i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        if (!this.M) {
            this.N.C();
            return null;
        }
        this.p.postOnAnimation(new u9(this.G, (byte) 2));
        return null;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.p.isNestedScrollingEnabled();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.F.a();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        if (!this.M) {
            this.N.C();
        } else {
            this.p.postOnAnimation(new u9(this.G, (byte) 2));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getSnapshotObserver().a.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.p.layout(0, 0, i3 - i, i4 - i2);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        View view = this.p;
        if (view.getParent() != this) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            return;
        }
        if (view.getVisibility() == 8) {
            setMeasuredDimension(0, 0);
            return;
        }
        view.measure(i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
        this.J = i;
        this.K = i2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.p.isNestedScrollingEnabled()) {
            return false;
        }
        kp0.M(this.o.c(), null, new xd(z, this, dm6.a(f * (-1.0f), f2 * (-1.0f)), null), 3);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        if (!this.p.isNestedScrollingEnabled()) {
            return false;
        }
        kp0.M(this.o.c(), null, new yd(this, dm6.a(f * (-1.0f), f2 * (-1.0f)), null, (byte) 0), 3);
        return false;
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        bg1 bg1Var = this.E;
        if (bg1Var == null) {
            return true;
        }
        bg1Var.k(rect != null ? new vy3(rect.left, rect.top, rect.right, rect.bottom) : null);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        bg1 bg1Var = this.H;
        if (bg1Var != null) {
            bg1Var.k(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(tu0 tu0Var) {
        if (tu0Var != this.x) {
            this.x = tu0Var;
            bg1 bg1Var = this.y;
            if (bg1Var != null) {
                bg1Var.k(tu0Var);
            }
        }
    }

    public final void setLifecycleOwner(br2 br2Var) {
        if (br2Var != this.z) {
            this.z = br2Var;
            setTag(2131296469, br2Var);
        }
    }

    public final void setModifier(g53 g53Var) {
        if (g53Var != this.v) {
            this.v = g53Var;
            bg1 bg1Var = this.w;
            if (bg1Var != null) {
                bg1Var.k(g53Var);
            }
        }
    }

    public final void setOnDensityChanged$ui(bg1 bg1Var) {
        this.y = bg1Var;
    }

    public final void setOnModifierChanged$ui(bg1 bg1Var) {
        this.w = bg1Var;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui(bg1 bg1Var) {
        this.H = bg1Var;
    }

    public final void setRelease(zf1 zf1Var) {
        this.u = zf1Var;
    }

    public final void setReset(zf1 zf1Var) {
        this.t = zf1Var;
    }

    public final void setSavedStateRegistryOwner(i64 i64Var) {
        if (i64Var != this.A) {
            this.A = i64Var;
            setTag(2131296472, i64Var);
        }
    }

    public final void setUpdate(zf1 zf1Var) {
        this.r = zf1Var;
        this.s = true;
        this.F.a();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }
}
