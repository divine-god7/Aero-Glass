package defpackage;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.window.OnBackInvokedCallback;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xt3 extends a0 {
    public static final zd3 R = new zd3((byte) 19);
    public final View A;
    public final boolean B;
    public final t57 C;
    public final WindowManager D;
    public final WindowManager.LayoutParams E;
    public zt3 F;
    public pk2 G;
    public final tm3 H;
    public final tm3 I;
    public x82 J;
    public final ov0 K;
    public final Rect L;
    public final xj4 M;
    public eh N;
    public final tm3 O;
    public boolean P;
    public final int[] Q;
    public zf1 x;
    public au3 y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xt3(zf1 zf1Var, au3 au3Var, String str, View view, tu0 tu0Var, zt3 zt3Var, UUID uuid, boolean z) {
        super(view.getContext());
        byte b = 22;
        t57 yt3Var = Build.VERSION.SDK_INT >= 30 ? new yt3(b) : new t57(b);
        this.x = zf1Var;
        this.y = au3Var;
        this.z = str;
        this.A = view;
        this.B = z;
        this.C = yt3Var;
        Object systemService = view.getContext().getSystemService("window");
        systemService.getClass();
        this.D = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        au3 au3Var2 = this.y;
        boolean b2 = bb.b(view);
        boolean z2 = au3Var2.b;
        int i = au3Var2.a;
        if (z2 && b2) {
            i |= 8192;
        } else if (z2 && !b2) {
            i &= -8193;
        }
        layoutParams.flags = i;
        layoutParams.type = this.y.f;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(2131755315));
        this.E = layoutParams;
        this.F = zt3Var;
        this.G = pk2.o;
        this.H = ux5.x(null);
        this.I = ux5.x(null);
        this.K = mj4.b(new vf3(this, (byte) 3));
        this.L = new Rect();
        this.M = new xj4(new qa(this, (byte) 2));
        setId(R.id.content);
        setTag(2131296469, lo4.b(view));
        setTag(2131296473, w55.d(view));
        setTag(2131296472, aq4.b(view));
        setTag(2131296341, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(tu0Var.D(8.0f));
        setOutlineProvider(new wt3());
        this.O = ux5.x(qp5.a);
        this.Q = new int[2];
    }

    private final pg1 getContent() {
        return (pg1) this.O.getValue();
    }

    private final x82 getDisplayBounds() {
        int i = this.y.a & 512;
        View view = this.A;
        Rect rect = this.L;
        t57 t57Var = this.C;
        if (i == 0) {
            t57Var.getClass();
            view.getWindowVisibleDisplayFrame(rect);
        } else {
            t57Var.q(view, rect);
        }
        return new x82(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final ok2 getParentLayoutCoordinates() {
        return (ok2) this.I.getValue();
    }

    public static final boolean k(xt3 xt3Var) {
        ok2 parentLayoutCoordinates = xt3Var.getParentLayoutCoordinates();
        if (parentLayoutCoordinates == null || !parentLayoutCoordinates.e0()) {
            parentLayoutCoordinates = null;
        }
        return (parentLayoutCoordinates == null || xt3Var.m21getPopupContentSizebOM6tXw() == null) ? false : true;
    }

    private final void setContent(pg1 pg1Var) {
        this.O.setValue(pg1Var);
    }

    private final void setParentLayoutCoordinates(ok2 ok2Var) {
        this.I.setValue(ok2Var);
    }

    @Override // defpackage.a0
    public final void a(int i, ih1 ih1Var) {
        ih1Var.e0(-857613600);
        int i2 = (ih1Var.h(this) ? 4 : 2) | i;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            getContent().f(ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pw2(this, i, (byte) 18);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.y.c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                zf1 zf1Var = this.x;
                if (zf1Var != null) {
                    zf1Var.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // defpackage.a0
    public final void f(boolean z, int i, int i2, int i3, int i4) {
        super.f(z, i, i2, i3, i4);
        this.y.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.E;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.C.getClass();
        this.D.updateViewLayout(this, layoutParams);
    }

    @Override // defpackage.a0
    public final void g(int i, int i2) {
        this.y.getClass();
        x82 displayBounds = getDisplayBounds();
        super.g(View.MeasureSpec.makeMeasureSpec(displayBounds.c - displayBounds.a, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(displayBounds.d - displayBounds.b, Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.K.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.E;
    }

    public final pk2 getParentLayoutDirection() {
        return this.G;
    }

    /* renamed from: getPopupContentSize-bOM6tXw, reason: not valid java name */
    public final b92 m21getPopupContentSizebOM6tXw() {
        return (b92) this.H.getValue();
    }

    public final zt3 getPositionProvider() {
        return this.F;
    }

    @Override // defpackage.a0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.P;
    }

    public final String getTestTag() {
        return this.z;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void l(gh1 gh1Var, ab0 ab0Var) {
        setParentCompositionContext(gh1Var);
        setContent(ab0Var);
        this.P = true;
    }

    public final void m(zf1 zf1Var, au3 au3Var, String str, pk2 pk2Var) {
        int i;
        this.x = zf1Var;
        this.z = str;
        if (!x92.j(this.y, au3Var)) {
            au3Var.getClass();
            this.y = au3Var;
            boolean b = bb.b(this.A);
            boolean z = au3Var.b;
            int i2 = au3Var.a;
            if (z && b) {
                i2 |= 8192;
            } else if (z && !b) {
                i2 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.E;
            layoutParams.flags = i2;
            this.C.getClass();
            this.D.updateViewLayout(this, layoutParams);
        }
        int ordinal = pk2Var.ordinal();
        if (ordinal != 0) {
            i = 1;
            if (ordinal != 1) {
                g24.c();
                return;
            }
        } else {
            i = 0;
        }
        super.setLayoutDirection(i);
    }

    public final void n() {
        ok2 parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.e0()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates == null) {
                return;
            }
            long S = parentLayoutCoordinates.S();
            long c = this.B ? parentLayoutCoordinates.c(0L) : parentLayoutCoordinates.j(0L);
            long round = (Math.round(Float.intBitsToFloat((int) (c >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (c & 4294967295L))) & 4294967295L);
            int i = (int) (round >> 32);
            int i2 = (int) (round & 4294967295L);
            x82 x82Var = new x82(i, i2, ((int) (S >> 32)) + i, ((int) (S & 4294967295L)) + i2);
            if (x82Var.equals(this.J)) {
                return;
            }
            this.J = x82Var;
            p();
        }
    }

    public final void o(ok2 ok2Var) {
        setParentLayoutCoordinates(ok2Var);
        n();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [eh] */
    @Override // defpackage.a0, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.M.e();
        if (!this.y.c || Build.VERSION.SDK_INT < 33) {
            return;
        }
        eh ehVar = this.N;
        if (ehVar == null) {
            final zf1 zf1Var = this.x;
            ?? r1 = new OnBackInvokedCallback() { // from class: eh
                public final void onBackInvoked() {
                    zf1 zf1Var2 = zf1.this;
                    if (zf1Var2 != null) {
                        zf1Var2.a();
                    }
                }
            };
            this.N = r1;
            ehVar = r1;
        }
        h2.d(this, ehVar);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xj4 xj4Var = this.M;
        q3 q3Var = xj4Var.h;
        if (q3Var != null) {
            q3Var.a();
        }
        xj4Var.a();
        if (Build.VERSION.SDK_INT >= 33) {
            h2.e(this, this.N);
        }
        this.N = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.y.d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            zf1 zf1Var = this.x;
            if (zf1Var != null) {
                zf1Var.a();
                return true;
            }
        } else {
            if (motionEvent == null || motionEvent.getAction() != 4) {
                return super.onTouchEvent(motionEvent);
            }
            zf1 zf1Var2 = this.x;
            if (zf1Var2 != null) {
                zf1Var2.a();
            }
        }
        return true;
    }

    public final void p() {
        b92 m21getPopupContentSizebOM6tXw;
        final x82 x82Var = this.J;
        if (x82Var == null || (m21getPopupContentSizebOM6tXw = m21getPopupContentSizebOM6tXw()) == null) {
            return;
        }
        final long j = m21getPopupContentSizebOM6tXw.a;
        x82 displayBounds = getDisplayBounds();
        final long j2 = ((displayBounds.d - displayBounds.b) & 4294967295L) | ((displayBounds.c - displayBounds.a) << 32);
        final dz3 dz3Var = new dz3();
        dz3Var.o = 0L;
        this.M.d(this, R, new zf1() { // from class: vt3
            @Override // defpackage.zf1
            public final Object a() {
                xt3 xt3Var = this;
                dz3.this.o = xt3Var.F.b(x82Var, j2, xt3Var.G, j);
                return t45.a;
            }
        });
        long j3 = dz3Var.o;
        WindowManager.LayoutParams layoutParams = this.E;
        layoutParams.x = (int) (j3 >> 32);
        layoutParams.y = (int) (j3 & 4294967295L);
        boolean z = this.y.e;
        t57 t57Var = this.C;
        if (z) {
            t57Var.getClass();
            setSystemGestureExclusionRects(w70.W(new Rect(0, 0, (int) (j2 >> 32), (int) (j2 & 4294967295L))));
        }
        t57Var.getClass();
        this.D.updateViewLayout(this, layoutParams);
    }

    public final void setParentLayoutDirection(pk2 pk2Var) {
        this.G = pk2Var;
    }

    /* renamed from: setPopupContentSize-fhxjrPA, reason: not valid java name */
    public final void m22setPopupContentSizefhxjrPA(b92 b92Var) {
        this.H.setValue(b92Var);
    }

    public final void setPositionProvider(zt3 zt3Var) {
        this.F = zt3Var;
    }

    public final void setTestTag(String str) {
        this.z = str;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public a0 getSubCompositionView() {
        return this;
    }
}
