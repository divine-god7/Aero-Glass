package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class a0 extends ViewGroup {
    public WeakReference o;
    public IBinder p;
    public jl5 q;
    public fc0 r;
    public wb0 s;
    public f9 t;
    public boolean u;
    public boolean v;
    public boolean w;

    public a0(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        u8 u8Var = new u8(this, (byte) 1);
        addOnAttachStateChangeListener(u8Var);
        k64 k64Var = new k64((byte) 3);
        or4.x(this).a.add(k64Var);
        this.t = new f9(this, u8Var, k64Var, (byte) 3);
    }

    private final void setParentContext(fc0 fc0Var) {
        if (this.r != fc0Var) {
            this.r = fc0Var;
            if (fc0Var != null) {
                this.o = null;
            }
            jl5 jl5Var = this.q;
            if (jl5Var != null) {
                jl5Var.a();
                this.q = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.p != iBinder) {
            this.p = iBinder;
            this.o = null;
        }
    }

    public abstract void a(int i, ih1 ih1Var);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i, layoutParams);
    }

    public final void b() {
        if (isAttachedToWindow()) {
            setPreviousAttachedWindowToken(getWindowToken());
            if (this.s == null) {
                n6 n6Var = null;
                if (getChildCount() != 0) {
                    View childAt = getChildAt(0);
                    if (childAt instanceof n6) {
                        n6Var = (n6) childAt;
                    }
                }
                if (n6Var != null) {
                    n6Var.setComposeViewContext(j(u42.u(this), n6Var.getComposeViewContext()));
                }
            }
            if (getShouldCreateCompositionOnAttachedToWindow()) {
                e();
            }
        }
    }

    public final void c() {
        if (!this.v) {
            throw new UnsupportedOperationException(ru3.o("Cannot add views to ", getClass().getSimpleName(), "; only Compose content is supported"));
        }
    }

    public final void d() {
        View childAt = getChildAt(0);
        n6 n6Var = childAt instanceof n6 ? (n6) childAt : null;
        if (n6Var != null && n6Var.R0) {
            n6Var.getComposeViewContext().b();
            n6Var.R0 = false;
        }
        jl5 jl5Var = this.q;
        if (jl5Var != null) {
            jl5Var.a();
        }
        this.q = null;
        requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e() {
        if (this.q == null) {
            boolean z = false;
            Object[] objArr = 0;
            try {
                this.v = true;
                Trace.beginSection("Compose:initializeView");
                try {
                    wb0 wb0Var = this.s;
                    if (wb0Var == null) {
                        wb0Var = h();
                    }
                    this.q = ml5.a(this, wb0Var, new ab0(1003123809, true, new y(this, objArr == true ? 1 : 0)));
                    Trace.endSection();
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } finally {
                this.v = false;
            }
        }
    }

    public void f(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i3 - i) - getPaddingRight(), (i4 - i2) - getPaddingBottom());
        }
    }

    public void g(int i, int i2) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i, i2);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i2)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m0getAutoClearFocusBehavior4UtRPd4() {
        Object tag = getTag(2131296328);
        xq xqVar = tag instanceof xq ? (xq) tag : null;
        if (xqVar != null) {
            return xqVar.b();
        }
        return 1;
    }

    public final wb0 getComposeViewContext$ui() {
        return this.s;
    }

    public final boolean getHasComposition() {
        return this.q != null;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.u;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.wb0 h() {
        /*
            r9 = this;
            int r0 = r9.getChildCount()
            r1 = 0
            if (r0 != 0) goto L9
        L7:
            r0 = r1
            goto L1c
        L9:
            r0 = 0
            android.view.View r0 = r9.getChildAt(r0)
            boolean r2 = r0 instanceof defpackage.n6
            if (r2 == 0) goto L15
            n6 r0 = (defpackage.n6) r0
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 == 0) goto L7
            wb0 r0 = r0.getComposeViewContext()
        L1c:
            android.view.View r4 = defpackage.u42.u(r9)
            wb0 r2 = defpackage.u42.w(r4)
            if (r2 != 0) goto L87
            fc0 r5 = r9.i()
            br2 r9 = defpackage.lo4.b(r4)
            if (r9 != 0) goto L3a
            if (r0 == 0) goto L37
            br2 r9 = r0.d()
            goto L38
        L37:
            r9 = r1
        L38:
            if (r9 == 0) goto L3c
        L3a:
            r6 = r9
            goto L42
        L3c:
            java.lang.String r9 = "Composed into the View which doesn't propagate ViewTreeLifecycleOwner!"
            defpackage.kp.w(r9)
            return r1
        L42:
            i64 r9 = defpackage.aq4.b(r4)
            if (r9 != 0) goto L56
            if (r0 == 0) goto L53
            r0.g()
            i64 r9 = r0.e
            r9.getClass()
            goto L54
        L53:
            r9 = r1
        L54:
            if (r9 == 0) goto L58
        L56:
            r7 = r9
            goto L5e
        L58:
            java.lang.String r9 = "Composed into the View which doesn't propagate ViewTreeSavedStateRegistryOwner!"
            defpackage.kp.w(r9)
            return r1
        L5e:
            i85 r9 = defpackage.w55.d(r4)
            if (r9 != 0) goto L6d
            if (r0 == 0) goto L6b
            r0.g()
            i85 r1 = r0.f
        L6b:
            r8 = r1
            goto L6e
        L6d:
            r8 = r9
        L6e:
            wb0 r2 = new wb0
            android.view.View r9 = defpackage.u42.u(r4)
            wb0 r3 = defpackage.u42.w(r9)
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            r9.<init>(r2)
            r0 = 2131296323(0x7f090043, float:1.821056E38)
            r4.setTag(r0, r9)
            return r2
        L87:
            wb0 r9 = r9.j(r4, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0.h():wb0");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        if (r3 > 0) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Type inference failed for: r0v0, types: [fc0] */
    /* JADX WARN: Type inference failed for: r0v1, types: [fc0] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [fc0] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [ly3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.fc0 i() {
        /*
            r5 = this;
            fc0 r0 = r5.r
            if (r0 != 0) goto L8c
            fc0 r0 = defpackage.cg5.a(r5)
            if (r0 == 0) goto Lb
            goto L20
        Lb:
            android.view.ViewParent r1 = r5.getParent()
        Lf:
            if (r0 != 0) goto L20
            boolean r2 = r1 instanceof android.view.View
            if (r2 == 0) goto L20
            android.view.View r1 = (android.view.View) r1
            fc0 r0 = defpackage.cg5.a(r1)
            android.view.ViewParent r1 = defpackage.ho4.b(r1)
            goto Lf
        L20:
            iy3 r1 = defpackage.iy3.p
            r2 = 0
            if (r0 == 0) goto L48
            boolean r3 = r0 instanceof defpackage.ly3
            if (r3 == 0) goto L3d
            r3 = r0
            ly3 r3 = (defpackage.ly3) r3
            kn4 r3 = r3.u
            java.lang.Object r3 = r3.getValue()
            iy3 r3 = (defpackage.iy3) r3
            int r3 = r3.compareTo(r1)
            if (r3 <= 0) goto L3b
            goto L3d
        L3b:
            r3 = r2
            goto L3e
        L3d:
            r3 = r0
        L3e:
            if (r3 == 0) goto L49
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r3)
            r5.o = r4
            goto L49
        L48:
            r0 = r2
        L49:
            if (r0 != 0) goto L8c
            java.lang.ref.WeakReference r0 = r5.o
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r0.get()
            fc0 r0 = (defpackage.fc0) r0
            if (r0 == 0) goto L6d
            boolean r3 = r0 instanceof defpackage.ly3
            if (r3 == 0) goto L6e
            r3 = r0
            ly3 r3 = (defpackage.ly3) r3
            kn4 r3 = r3.u
            java.lang.Object r3 = r3.getValue()
            iy3 r3 = (defpackage.iy3) r3
            int r3 = r3.compareTo(r1)
            if (r3 <= 0) goto L6d
            goto L6e
        L6d:
            r0 = r2
        L6e:
            if (r0 != 0) goto L8c
            ly3 r0 = defpackage.cg5.b(r5)
            kn4 r3 = r0.u
            java.lang.Object r3 = r3.getValue()
            iy3 r3 = (defpackage.iy3) r3
            int r1 = r3.compareTo(r1)
            if (r1 <= 0) goto L83
            r2 = r0
        L83:
            if (r2 == 0) goto L8c
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r2)
            r5.o = r1
        L8c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0.i():fc0");
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        return !this.w || super.isTransitionGroup();
    }

    public final wb0 j(View view, wb0 wb0Var) {
        fc0 i = i();
        br2 b = lo4.b(view);
        i85 d = w55.d(view);
        i64 b2 = aq4.b(view);
        if (i == wb0Var.c() && b == wb0Var.d()) {
            wb0Var.g();
            if (d == wb0Var.f) {
                wb0Var.g();
                i64 i64Var = wb0Var.e;
                i64Var.getClass();
                if (b2 == i64Var) {
                    return wb0Var;
                }
            }
        }
        if (i.k() != wb0Var.c().k()) {
            d();
        }
        if (b == null) {
            b = wb0Var.d();
        }
        br2 br2Var = b;
        if (b2 == null) {
            wb0Var.g();
            b2 = wb0Var.e;
            b2.getClass();
        }
        wb0 wb0Var2 = new wb0(wb0Var, view, i, br2Var, b2, d);
        view.setTag(2131296323, new WeakReference(wb0Var2));
        return wb0Var2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q83 q83Var = cg5.a;
        Object b = ho4.b(this);
        View view = this;
        while (b instanceof View) {
            View view2 = (View) b;
            if (view2.getId() == 16908290) {
                break;
            }
            view = view2;
            b = view2.getParent();
        }
        if (view.getParent() == null) {
            getHandler().postAtFrontOfQueue(new z(this, (byte) 0));
        } else {
            b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        f(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        e();
        g(i, i2);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i);
        }
    }

    /* renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m1setAutoClearFocusBehavior17tfJxM(int i) {
        setTag(2131296328, xq.a(i));
    }

    public final void setComposeViewContext$ui(wb0 wb0Var) {
        if (this.s != wb0Var) {
            if (wb0Var == null) {
                d();
            } else if (getChildCount() != 0) {
                View childAt = getChildAt(0);
                n6 n6Var = childAt instanceof n6 ? (n6) childAt : null;
                if (n6Var != null) {
                    if (n6Var.getCoroutineContext() != wb0Var.c().k()) {
                        d();
                    }
                    n6Var.setComposeViewContext(wb0Var);
                }
            }
            this.s = wb0Var;
        }
    }

    public final void setParentCompositionContext(fc0 fc0Var) {
        setParentContext(fc0Var);
    }

    public final void setShowLayoutBounds(boolean z) {
        this.u = z;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((n6) ((wj3) childAt)).setShowLayoutBounds(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z) {
        super.setTransitionGroup(z);
        this.w = true;
    }

    public final void setViewCompositionStrategy(w75 w75Var) {
        f9 f9Var = this.t;
        if (f9Var != null) {
            f9Var.a();
        }
        ((jm4) w75Var).getClass();
        u8 u8Var = new u8(this, (byte) 1);
        addOnAttachStateChangeListener(u8Var);
        k64 k64Var = new k64((byte) 3);
        or4.x(this).a.add(k64Var);
        this.t = new f9(this, u8Var, k64Var, (byte) 3);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        c();
        super.addView(view, i);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        c();
        return super.addViewInLayout(view, i, layoutParams, z);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        c();
        super.addView(view, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
