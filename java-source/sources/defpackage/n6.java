package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n6 extends ViewGroup implements wj3, i44, eq0, mi3, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, jc1 {
    public static Class W0;
    public static Method X0;
    public static Method Y0;
    public static final h83 Z0 = new h83();
    public static c6 a1;
    public static Method b1;
    public final mc1 A;
    public xc A0;
    public rh0 B;
    public MotionEvent B0;
    public final c8 C;
    public long C0;
    public final tm3 D;
    public final f44 D0;
    public final ov0 E;
    public final h83 E0;
    public final y72 F;
    public float F0;
    public final gl2 G;
    public float G0;
    public final s73 H;
    public float H0;
    public final xy3 I;
    public float I0;
    public final bb4 J;
    public final k6 J0;
    public final u6 K;
    public final z5 K0;
    public k7 L;
    public boolean L0;
    public final v8 M;
    public pg1 M0;
    public final uv N;
    public final z62 N0;
    public final h83 O;
    public final s5 O0;
    public h83 P;
    public final s5 P0;
    public boolean Q;
    public boolean Q0;
    public boolean R;
    public boolean R0;
    public final y53 S;
    public boolean S0;
    public final h60 T;
    public final n13 T0;
    public final tm3 U;
    public View U0;
    public final ov0 V;
    public final j6 V0;
    public final m5 W;
    public final n5 a0;
    public boolean b0;
    public final yj3 c0;
    public boolean d0;
    public ee e0;
    public od0 f0;
    public boolean g0;
    public final f33 h0;
    public long i0;
    public final int[] j0;
    public final float[] k0;
    public final Matrix l0;
    public final float[] m0;
    public final float[] n0;
    public final tm3 o;
    public long o0;
    public long p;
    public boolean p0;
    public final boolean q;
    public long q0;
    public o62 r;
    public bg1 r0;
    public gr2 s;
    public iv4 s0;
    public hr2 t;
    public fv4 t0;
    public hx0 u;
    public final AtomicReference u0;
    public r24 v;
    public qr0 v0;
    public final rp w;
    public final w83 w0;
    public final z5 x;
    public final tm3 x0;
    public final tm3 y;
    public u72 y0;
    public final View z;
    public final h53 z0;

    public n6(Context context, wb0 wb0Var) {
        super(context);
        this.o = ux5.x(wb0Var);
        this.p = 9205357640488583168L;
        this.q = true;
        this.v = g70.F;
        this.w = new rp();
        byte b = 0;
        this.x = new z5(this, (byte) 0);
        this.y = new tm3(kp0.h(context), za6.t);
        this.A = new mc1(this, this);
        this.B = wb0Var.c().k();
        this.C = new c8();
        this.D = ux5.x(Boolean.FALSE);
        this.E = mj4.b(new s5(this, (byte) 2));
        this.F = new y72();
        gl2 gl2Var = new gl2(3);
        gl2Var.d0(j44.c);
        gl2Var.a0(getDensity());
        gl2Var.f0(getViewConfiguration());
        gl2Var.e0(new l6(this).f(((mc1) getFocusOwner()).e).f(m17getDragAndDropManager().c));
        this.G = gl2Var;
        s73 s73Var = s82.a;
        this.H = new s73();
        this.I = new xy3(getLayoutNodes(), this);
        this.J = new bb4(getRoot(), new v31(), getLayoutNodes());
        u6 u6Var = new u6(this);
        this.K = u6Var;
        this.L = new k7(this, new i6(0, this, d7.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, (byte) 0));
        this.M = new v8(this);
        this.N = new uv();
        this.O = new h83();
        this.S = new y53();
        gl2 root = getRoot();
        h60 h60Var = new h60();
        h60Var.b = root;
        h60Var.c = new qv1(root.T.c);
        h60Var.d = new n13((byte) 9);
        h60Var.e = new tv1();
        this.T = h60Var;
        this.U = ux5.x(new Configuration(context.getResources().getConfiguration()));
        this.V = mj4.b(new s5(this, (byte) 3));
        this.W = new m5(this, getAutofillTree());
        this.a0 = new n5(new f44((Object) context, (byte) 11), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        this.c0 = new yj3(new a6(this, (byte) 0));
        this.h0 = new f33(getRoot());
        this.i0 = 9223372034707292159L;
        this.j0 = new int[]{0, 0};
        this.k0 = c33.a();
        this.l0 = new Matrix();
        this.m0 = c33.a();
        this.n0 = c33.a();
        this.o0 = -1L;
        this.q0 = 9187343241974906880L;
        this.u0 = new AtomicReference(null);
        this.w0 = wb0Var.p;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        int[] iArr = hc1.a;
        pk2 pk2Var = pk2.o;
        pk2 pk2Var2 = layoutDirection != 0 ? layoutDirection != 1 ? null : pk2.p : pk2Var;
        this.x0 = ux5.x(pk2Var2 != null ? pk2Var2 : pk2Var);
        this.z0 = new h53(this);
        this.D0 = new f44((byte) 20);
        this.E0 = new h83();
        this.F0 = Float.NaN;
        this.G0 = Float.NaN;
        this.H0 = Float.NaN;
        this.I0 = Float.NaN;
        this.J0 = new k6(this);
        this.K0 = new z5(this, (byte) 1);
        this.M0 = new b6(this);
        this.N0 = new z62(context, new a6(this, (byte) 1));
        this.O0 = new s5(this, (byte) 4);
        this.P0 = new s5(this, b);
        addOnAttachStateChangeListener(this.L);
        setWillNotDraw(false);
        setFocusable(true);
        c7.a.a(this, 1, false);
        setFocusableInTouchMode(true);
        setClipChildren(false);
        v75.a(this, u6Var);
        setOnDragListener(m17getDragAndDropManager());
        w6.a.a(this);
        if (o()) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(2131296365, Boolean.TRUE);
            this.z = view;
            addView(view, -1);
        }
        this.T0 = Build.VERSION.SDK_INT >= 31 ? new n13((byte) 11) : null;
        this.V0 = new j6(this);
    }

    public static void c(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof n6) {
                ((n6) childAt).x();
            } else if (childAt instanceof ViewGroup) {
                c((ViewGroup) childAt);
            }
        }
    }

    public static long d(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return size;
        }
        if (mode == 0) {
            return 2147483647L;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    public static final boolean g(n6 n6Var, KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    private final e40 getCanvasHolder() {
        return getComposeViewContext().u;
    }

    private final boolean getDerivedIsAttached() {
        return ((Boolean) this.E.getValue()).booleanValue();
    }

    private final iv4 getLegacyTextInputServiceAndroid() {
        iv4 iv4Var = this.s0;
        if (iv4Var != null) {
            return iv4Var;
        }
        iv4 iv4Var2 = new iv4(getView(), this, new u5(this));
        this.s0 = iv4Var2;
        return iv4Var2;
    }

    private final wb0 get_composeViewContext() {
        return (wb0) this.o.getValue();
    }

    public static final boolean j(n6 n6Var, MotionEvent motionEvent) {
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    public static void m(gl2 gl2Var) {
        gl2Var.D();
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            m((gl2) objArr[i2]);
        }
    }

    public static boolean o() {
        return Build.VERSION.SDK_INT >= 35;
    }

    public static boolean p(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || !z53.a.a(motionEvent, i);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    private final void setAttached(boolean z) {
        this.D.setValue(Boolean.valueOf(z));
    }

    private void setDensity(tu0 tu0Var) {
        this.y.setValue(tu0Var);
    }

    private void setLayoutDirection(pk2 pk2Var) {
        this.x0.setValue(pk2Var);
    }

    private final void set_composeViewContext(wb0 wb0Var) {
        this.o.setValue(wb0Var);
    }

    public final void A(gl2 gl2Var, boolean z, boolean z2) {
        kl2 kl2Var = gl2Var.U;
        ha2 ha2Var = ha2.r;
        f33 f33Var = this.h0;
        if (!z) {
            f33Var.getClass();
            int ordinal = kl2Var.d.ordinal();
            if (ordinal == 0 || ordinal == 1 || ordinal == 2 || ordinal == 3) {
                return;
            }
            if (ordinal != 4) {
                kp.r();
                return;
            }
            gl2 u = gl2Var.u();
            boolean z3 = u == null || u.J();
            if (!z2) {
                if (gl2Var.q()) {
                    return;
                }
                if (gl2Var.p() && gl2Var.J() == z3 && gl2Var.J() == kl2Var.p.H) {
                    return;
                }
            }
            h33 h33Var = kl2Var.p;
            h33Var.J = true;
            h33Var.K = true;
            if (!gl2Var.e0 && h33Var.H && z3) {
                if ((u == null || !u.p()) && (u == null || !u.q())) {
                    ((sk) f33Var.d).a(gl2Var, ha2Var);
                }
                if (f33Var.b) {
                    return;
                }
                H(null);
                return;
            }
            return;
        }
        sk skVar = (sk) f33Var.d;
        int ordinal2 = kl2Var.d.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                return;
            }
            if (ordinal2 != 2) {
                if (ordinal2 == 3) {
                    return;
                }
                if (ordinal2 != 4) {
                    kp.r();
                    return;
                }
            }
        }
        if ((kl2Var.e || kl2Var.f) && !z2) {
            return;
        }
        kl2Var.f = true;
        kl2Var.g = true;
        h33 h33Var2 = kl2Var.p;
        h33Var2.J = true;
        h33Var2.K = true;
        if (gl2Var.e0) {
            return;
        }
        gl2 u2 = gl2Var.u();
        if (x92.j(gl2Var.K(), Boolean.TRUE) && ((u2 == null || !u2.U.e) && (u2 == null || !u2.U.f))) {
            skVar.a(gl2Var, ha2.p);
        } else if (gl2Var.J() && ((u2 == null || !u2.p()) && (u2 == null || !u2.q()))) {
            skVar.a(gl2Var, ha2Var);
        }
        if (f33Var.b) {
            return;
        }
        H(null);
    }

    public final void B() {
        u6 u6Var = this.K;
        u6Var.L = true;
        Handler handler = u6Var.r.getHandler();
        if (u6Var.o() && !u6Var.W && handler != null) {
            u6Var.W = true;
            handler.post(u6Var.Y);
        }
        k7 k7Var = this.L;
        k7Var.t = true;
        Handler handler2 = k7Var.o.getHandler();
        if (!k7Var.d() || k7Var.z || handler2 == null) {
            return;
        }
        k7Var.z = true;
        handler2.post(k7Var.A);
    }

    public final void C(ViewStructure viewStructure) {
        n5 m16getAutofillManager = m16getAutofillManager();
        if (m16getAutofillManager != null) {
            gl2 gl2Var = m16getAutofillManager.p.a;
            AutofillId autofillId = m16getAutofillManager.u;
            String str = m16getAutofillManager.s;
            xy3 xy3Var = m16getAutofillManager.r;
            ry5.a(viewStructure, gl2Var, autofillId, str, xy3Var);
            Object[] objArr = hc3.a;
            h83 h83Var = new h83(2);
            h83Var.a(gl2Var);
            h83Var.a(viewStructure);
            while (h83Var.j()) {
                Object l = h83Var.l(h83Var.b - 1);
                l.getClass();
                ViewStructure viewStructure2 = (ViewStructure) l;
                Object l2 = h83Var.l(h83Var.b - 1);
                l2.getClass();
                List n = ((gl2) l2).n();
                int size = n.size();
                for (int i = 0; i < size; i++) {
                    gl2 gl2Var2 = (gl2) ((y83) n).get(i);
                    if (!gl2Var2.e0 && gl2Var2.I() && gl2Var2.J()) {
                        ta4 w = gl2Var2.w();
                        if (w != null) {
                            q83 q83Var = w.o;
                            if (q83Var.b(sa4.g) || q83Var.b(sa4.h) || q83Var.b(db4.q) || q83Var.b(db4.r) || (Build.VERSION.SDK_INT >= 34 && q83Var.b(u42.n))) {
                                ViewStructure d = co6.d(viewStructure2, co6.a(viewStructure2));
                                ry5.a(d, gl2Var2, autofillId, str, xy3Var);
                                h83Var.a(gl2Var2);
                                h83Var.a(d);
                            }
                        }
                        h83Var.a(gl2Var2);
                        h83Var.a(viewStructure2);
                    }
                }
            }
        }
        m5 m15getAutofill = m15getAutofill();
        if (m15getAutofill != null) {
            sl6.c(m15getAutofill, viewStructure);
        }
    }

    public final void D() {
        if (this.p0) {
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (currentAnimationTimeMillis != this.o0) {
            this.o0 = currentAnimationTimeMillis;
            r20 r20Var = r20.a;
            Matrix matrix = this.l0;
            float[] fArr = this.m0;
            int[] iArr = this.j0;
            r20Var.a(this, fArr, matrix, iArr);
            e44.G(fArr, this.n0);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(iArr);
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            float f3 = iArr[0];
            float f4 = f2 - iArr[1];
            this.q0 = (Float.floatToRawIntBits(f - f3) << 32) | (Float.floatToRawIntBits(f4) & 4294967295L);
        }
    }

    public final void E(MotionEvent motionEvent) {
        this.o0 = AnimationUtils.currentAnimationTimeMillis();
        Matrix matrix = this.l0;
        int[] iArr = this.j0;
        r20 r20Var = r20.a;
        float[] fArr = this.m0;
        r20Var.a(this, fArr, matrix, iArr);
        e44.G(fArr, this.n0);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        long b = c33.b((Float.floatToRawIntBits(y) & 4294967295L) | (Float.floatToRawIntBits(x) << 32), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (b >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (b & 4294967295L));
        this.q0 = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    public final boolean F() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void G(zf1 zf1Var) {
        rp rpVar = this.w;
        boolean isEmpty = rpVar.isEmpty();
        rpVar.addLast(zf1Var);
        if (isEmpty) {
            Handler handler = getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(this.x);
            } else {
                kp.q("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    public final void H(gl2 gl2Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (gl2Var != null) {
            while (gl2Var != null && gl2Var.r() == el2.o) {
                if (!this.g0) {
                    gl2 u = gl2Var.u();
                    if (u == null) {
                        break;
                    }
                    long j = u.T.c.r;
                    if (od0.f(j) && od0.e(j)) {
                        break;
                    }
                }
                gl2Var = gl2Var.u();
            }
            if (gl2Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long I(long j) {
        D();
        float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.q0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.q0 & 4294967295L));
        return c33.b((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), this.n0);
    }

    public final int J(MotionEvent motionEvent) {
        Object obj;
        if (this.Q0) {
            this.Q0 = false;
            mp2 mp2Var = getComposeViewContext().t;
            int metaState = motionEvent.getMetaState();
            tm3 tm3Var = ce5.a;
            oo6.c().setValue(new ft3(metaState));
        }
        y53 y53Var = this.S;
        q72 c = y53Var.c(this, motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        h60 h60Var = this.T;
        Object obj2 = null;
        if (c == null) {
            if (!h60Var.a) {
                m03 m03Var = (m03) ((n13) h60Var.d).o;
                int i = m03Var.r;
                Object[] objArr = m03Var.q;
                for (int i2 = 0; i2 < i; i2++) {
                    objArr[i2] = null;
                }
                m03Var.r = 0;
                m03Var.o = false;
                ((qv1) h60Var.c).c();
            }
            return ny5.a(false, false, false);
        }
        List m = c.m();
        int size = m.size() - 1;
        if (size >= 0) {
            while (true) {
                int i3 = size - 1;
                obj = ((ArrayList) m).get(size);
                if (!((zs3) obj).a() || (actionMasked != 0 && actionMasked != 5)) {
                    if (i3 < 0) {
                        break;
                    }
                    size = i3;
                }
            }
            obj2 = obj;
        }
        zs3 zs3Var = (zs3) obj2;
        if (zs3Var != null) {
            this.p = zs3Var.f();
        }
        int a = h60Var.a(c, this, q(motionEvent));
        c.F();
        if ((actionMasked != 0 && actionMasked != 5) || (a & 1) != 0) {
            return a;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        y53Var.c.delete(pointerId);
        y53Var.b.delete(pointerId);
        return a;
    }

    public final void K(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int i2 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i2 = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            i2 = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (i2 >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerPropertiesArr[i3] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i4 = 0; i4 < pointerCount; i4++) {
            pointerCoordsArr[i4] = new MotionEvent.PointerCoords();
        }
        int i5 = 0;
        while (i5 < pointerCount) {
            int i6 = ((i2 < 0 || i2 > i5) ? 0 : 1) + i5;
            motionEvent.getPointerProperties(i6, pointerPropertiesArr[i5]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i5];
            motionEvent.getPointerCoords(i6, pointerCoords);
            float f = pointerCoords.x;
            long t = t((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (t >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (t & 4294967295L));
            i5++;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        q72 c = this.S.c(this, obtain);
        c.getClass();
        this.T.a(c, this, true);
        obtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L(defpackage.pg1 r5, defpackage.pe0 r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.m6
            if (r0 == 0) goto L13
            r0 = r6
            m6 r0 = (defpackage.m6) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            m6 r0 = new m6
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L2b
            if (r1 == r2) goto L27
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return
        L27:
            defpackage.u42.R(r6)
            goto L47
        L2b:
            defpackage.u42.R(r6)
            w r6 = new w
            r1 = 4
            r6.<init>(r4, r1)
            r0.t = r2
            en0 r1 = new en0
            r2 = 0
            java.util.concurrent.atomic.AtomicReference r4 = r4.u0
            r1.<init>(r6, r4, r5, r2)
            java.lang.Object r4 = defpackage.n63.o(r1, r0)
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L47
            return
        L47:
            defpackage.kp.o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6.L(pg1, pe0):void");
    }

    public final void M(Configuration configuration) {
        Configuration configuration2 = getConfiguration();
        if (x92.j(configuration2, configuration)) {
            return;
        }
        setConfiguration(new Configuration(configuration));
        if (configuration2.fontScale == configuration.fontScale && configuration2.densityDpi == configuration.densityDpi) {
            return;
        }
        setDensity(kp0.h(getContext()));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void N() {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6.N():void");
    }

    public final void O(float f) {
        if (o()) {
            if (f > 0.0f) {
                if (Float.isNaN(this.F0) || f > this.F0) {
                    this.F0 = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.G0) || f < this.G0) {
                    this.G0 = f;
                }
            }
        }
    }

    @Override // defpackage.jc1
    public final void a(zc1 zc1Var, zc1 zc1Var2) {
        wa3 wa3Var;
        boolean z;
        wa3 wa3Var2;
        boolean z2;
        if (zc1Var != null) {
            zc1 zc1Var3 = zc1Var;
            if (!zc1Var3.o.B) {
                h72.b("visitAncestors called on an unattached node");
            }
            f53 f53Var = zc1Var3.o;
            gl2 X = x92.X(zc1Var);
            r83 r83Var = null;
            ArrayList arrayList = null;
            while (X != null) {
                if ((X.T.f.r & 2097152) != 0) {
                    while (f53Var != null) {
                        if ((f53Var.q & 2097152) != 0) {
                            f53 f53Var2 = f53Var;
                            z83 z83Var = null;
                            while (f53Var2 != null) {
                                if (f53Var2 instanceof x62) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(f53Var2);
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 && (f53Var2.q & 2097152) != 0 && (f53Var2 instanceof gr0)) {
                                    int i = 0;
                                    for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                        if ((f53Var3.q & 2097152) != 0) {
                                            i++;
                                            if (i == 1) {
                                                f53Var2 = f53Var3;
                                            } else {
                                                if (z83Var == null) {
                                                    z83Var = new z83(new f53[16]);
                                                }
                                                if (f53Var2 != null) {
                                                    z83Var.b(f53Var2);
                                                    f53Var2 = null;
                                                }
                                                z83Var.b(f53Var3);
                                            }
                                        }
                                    }
                                    if (i == 1) {
                                    }
                                }
                                f53Var2 = x92.O(z83Var);
                            }
                        }
                        f53Var = f53Var.s;
                    }
                }
                X = X.u();
                f53Var = (X == null || (wa3Var2 = X.T) == null) ? null : wa3Var2.e;
            }
            if (arrayList == null) {
                return;
            }
            if (zc1Var2 != null) {
                if (!zc1Var2.o.B) {
                    h72.b("visitAncestors called on an unattached node");
                }
                f53 f53Var4 = zc1Var2.o;
                gl2 X2 = x92.X(zc1Var2);
                r83 r83Var2 = null;
                while (X2 != null) {
                    if ((X2.T.f.r & 2097152) != 0) {
                        while (f53Var4 != null) {
                            if ((f53Var4.q & 2097152) != 0) {
                                f53 f53Var5 = f53Var4;
                                z83 z83Var2 = null;
                                while (f53Var5 != null) {
                                    if (f53Var5 instanceof x62) {
                                        if (r83Var2 == null) {
                                            r83 r83Var3 = v64.a;
                                            r83Var2 = new r83();
                                        }
                                        r83Var2.a(f53Var5);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (f53Var5.q & 2097152) != 0 && (f53Var5 instanceof gr0)) {
                                        int i2 = 0;
                                        for (f53 f53Var6 = ((gr0) f53Var5).D; f53Var6 != null; f53Var6 = f53Var6.t) {
                                            if ((f53Var6.q & 2097152) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    f53Var5 = f53Var6;
                                                } else {
                                                    if (z83Var2 == null) {
                                                        z83Var2 = new z83(new f53[16]);
                                                    }
                                                    if (f53Var5 != null) {
                                                        z83Var2.b(f53Var5);
                                                        f53Var5 = null;
                                                    }
                                                    z83Var2.b(f53Var6);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    f53Var5 = x92.O(z83Var2);
                                }
                            }
                            f53Var4 = f53Var4.s;
                        }
                    }
                    X2 = X2.u();
                    f53Var4 = (X2 == null || (wa3Var = X2.T) == null) ? null : wa3Var.e;
                }
                r83Var = r83Var2;
            }
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                x62 x62Var = (x62) arrayList.get(i3);
                if (!(r83Var != null ? r83Var.c(x62Var) : false)) {
                    x62Var.I();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        zc1 zc1Var = ((mc1) getFocusOwner()).c;
        if (!zc1Var.B) {
            return;
        }
        if (!zc1Var.o.B) {
            h72.b("visitSubtreeIf called on an unattached node");
        }
        z83 z83Var = new z83(new f53[16]);
        f53 f53Var = zc1Var.o;
        f53 f53Var2 = f53Var.t;
        if (f53Var2 == null) {
            x92.h(z83Var, f53Var);
        } else {
            z83Var.b(f53Var2);
        }
        while (true) {
            int i3 = z83Var.q;
            if (i3 == 0) {
                return;
            }
            f53 f53Var3 = (f53) z83Var.k(i3 - 1);
            if ((f53Var3.r & 1024) != 0) {
                for (f53 f53Var4 = f53Var3; f53Var4 != null && f53Var4.B; f53Var4 = f53Var4.t) {
                    if ((f53Var4.q & 1024) != 0) {
                        f53 f53Var5 = f53Var4;
                        z83 z83Var2 = null;
                        while (f53Var5 != null) {
                            int i4 = 0;
                            if (f53Var5 instanceof zc1) {
                                zc1 zc1Var2 = (zc1) f53Var5;
                                if (zc1Var2.B && zc1Var2.g1().b()) {
                                    super.addFocusables(arrayList, i, i2);
                                    zc1 zc1Var3 = ((mc1) getFocusOwner()).c;
                                    if (zc1Var3.B) {
                                        if (!zc1Var3.o.B) {
                                            h72.b("visitSubtreeIf called on an unattached node");
                                        }
                                        z83 z83Var3 = new z83(new f53[16]);
                                        f53 f53Var6 = zc1Var3.o;
                                        f53 f53Var7 = f53Var6.t;
                                        if (f53Var7 == null) {
                                            x92.h(z83Var3, f53Var6);
                                        } else {
                                            z83Var3.b(f53Var7);
                                        }
                                        while (true) {
                                            int i5 = z83Var3.q;
                                            if (i5 == 0) {
                                                break;
                                            }
                                            f53 f53Var8 = (f53) z83Var3.k(i5 - 1);
                                            if ((f53Var8.r & 1024) != 0) {
                                                for (f53 f53Var9 = f53Var8; f53Var9 != null && f53Var9.B; f53Var9 = f53Var9.t) {
                                                    if ((f53Var9.q & 1024) != 0) {
                                                        f53 f53Var10 = f53Var9;
                                                        z83 z83Var4 = null;
                                                        while (f53Var10 != null) {
                                                            if (f53Var10 instanceof zc1) {
                                                                zc1 zc1Var4 = (zc1) f53Var10;
                                                                if (zc1Var4.B) {
                                                                    oc1 g1 = zc1Var4.g1();
                                                                    if (zc1Var4.B && !zc1Var4.C && g1.b()) {
                                                                        return;
                                                                    }
                                                                }
                                                            } else if ((f53Var10.q & 1024) != 0 && (f53Var10 instanceof gr0)) {
                                                                int i6 = 0;
                                                                for (f53 f53Var11 = ((gr0) f53Var10).D; f53Var11 != null; f53Var11 = f53Var11.t) {
                                                                    if ((f53Var11.q & 1024) != 0) {
                                                                        i6++;
                                                                        if (i6 == 1) {
                                                                            f53Var10 = f53Var11;
                                                                        } else {
                                                                            if (z83Var4 == null) {
                                                                                z83Var4 = new z83(new f53[16]);
                                                                            }
                                                                            if (f53Var10 != null) {
                                                                                z83Var4.b(f53Var10);
                                                                                f53Var10 = null;
                                                                            }
                                                                            z83Var4.b(f53Var11);
                                                                        }
                                                                    }
                                                                }
                                                                if (i6 == 1) {
                                                                }
                                                            }
                                                            f53Var10 = x92.O(z83Var4);
                                                        }
                                                    }
                                                }
                                            }
                                            x92.h(z83Var3, f53Var8);
                                        }
                                    }
                                    if (arrayList != null) {
                                        arrayList.remove(this);
                                        return;
                                    }
                                    return;
                                }
                            } else if ((f53Var5.q & 1024) != 0 && (f53Var5 instanceof gr0)) {
                                for (f53 f53Var12 = ((gr0) f53Var5).D; f53Var12 != null; f53Var12 = f53Var12.t) {
                                    if ((f53Var12.q & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            f53Var5 = f53Var12;
                                        } else {
                                            if (z83Var2 == null) {
                                                z83Var2 = new z83(new f53[16]);
                                            }
                                            if (f53Var5 != null) {
                                                z83Var2.b(f53Var5);
                                                f53Var5 = null;
                                            }
                                            z83Var2.b(f53Var12);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            f53Var5 = x92.O(z83Var2);
                        }
                    }
                }
            }
            x92.h(z83Var, f53Var3);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        ta4 w;
        bg1 bg1Var;
        bg1 bg1Var2;
        n5 m16getAutofillManager = m16getAutofillManager();
        if (m16getAutofillManager != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int keyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                gl2 gl2Var = (gl2) m16getAutofillManager.p.c.b(keyAt);
                if (gl2Var != null && (w = gl2Var.w()) != null) {
                    q83 q83Var = w.o;
                    Object g = q83Var.g(sa4.g);
                    if (g == null) {
                        g = null;
                    }
                    r1 r1Var = (r1) g;
                    if (r1Var != null && (bg1Var2 = (bg1) r1Var.b) != null) {
                    }
                    Object g2 = q83Var.g(sa4.h);
                    r1 r1Var2 = (r1) (g2 != null ? g2 : null);
                    if (r1Var2 != null && (bg1Var = (bg1) r1Var2.b) != null) {
                    }
                }
            }
        }
        m5 m15getAutofill = m15getAutofill();
        if (m15getAutofill != null) {
            sl6.b(m15getAutofill, sparseArray);
        }
    }

    public final void b(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int d;
        u6 u6Var = this.K;
        if (x92.j(str, u6Var.R)) {
            int d2 = u6Var.P.d(i);
            if (d2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, d2);
                return;
            }
            return;
        }
        if (!x92.j(str, u6Var.S) || (d = u6Var.Q.d(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, d);
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.K.f(false, i, this.p);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.K.f(true, i, this.p);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        h83 h83Var = this.O;
        if (!isAttachedToWindow()) {
            m(getRoot());
        }
        u(true);
        ej4.h().m();
        this.Q = true;
        Trace.beginSection("AndroidOwner:draw");
        try {
            e40 canvasHolder = getCanvasHolder();
            o5 o5Var = canvasHolder.a;
            Canvas canvas2 = o5Var.a;
            o5Var.a = canvas;
            getRoot().i(o5Var, null);
            canvasHolder.a.a = canvas2;
            if (h83Var.j()) {
                int i = h83Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    ((vt1) ((uj3) h83Var.g(i2))).g();
                }
            }
            int i3 = b85.o;
            h83Var.d();
            this.Q = false;
            Trace.endSection();
            h83 h83Var2 = this.P;
            if (h83Var2 != null) {
                h83Var.b(h83Var2);
                h83Var2.d();
            }
            if (o()) {
                if (Float.compare(this.F0, this.H0) != 0) {
                    float f = this.F0;
                    this.H0 = f;
                    hh.a(this, f);
                }
                View view = this.z;
                if (view != null) {
                    if (Float.compare(this.G0, this.I0) != 0) {
                        float f2 = this.G0;
                        this.I0 = f2;
                        hh.a(view, f2);
                    }
                    if (!Float.isNaN(this.G0)) {
                        view.invalidate();
                        drawChild(canvas, view, getDrawingTime());
                    }
                }
                this.F0 = Float.NaN;
                this.G0 = Float.NaN;
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:596:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:613:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:616:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:617:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x038a  */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22, types: [f53] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [f53] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v25 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r40) {
        /*
            Method dump skipped, instructions count: 1759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x015f, code lost:
    
        if (r(r25) == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d6, code lost:
    
        r10 = Integer.MIN_VALUE;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        byte b = 0;
        if (!isFocused()) {
            return ((mc1) getFocusOwner()).d(keyEvent, new v5(this, keyEvent, b));
        }
        mp2 mp2Var = getComposeViewContext().t;
        int metaState = keyEvent.getMetaState();
        tm3 tm3Var = ce5.a;
        oo6.c().setValue(new ft3(metaState));
        return ((mc1) getFocusOwner()).d(keyEvent, new uv0((byte) 14)) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        wa3 wa3Var;
        if (isFocused()) {
            mc1 mc1Var = (mc1) getFocusOwner();
            if (mc1Var.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                zc1 b = dy6.b(mc1Var.c);
                if (b != null) {
                    if (!b.o.B) {
                        h72.b("visitAncestors called on an unattached node");
                    }
                    f53 f53Var = b.o;
                    gl2 X = x92.X(b);
                    while (X != null) {
                        if ((X.T.f.r & 131072) != 0) {
                            while (f53Var != null) {
                                if ((f53Var.q & 131072) != 0) {
                                    f53 f53Var2 = f53Var;
                                    z83 z83Var = null;
                                    while (f53Var2 != null) {
                                        if ((f53Var2.q & 131072) != 0 && (f53Var2 instanceof gr0)) {
                                            int i = 0;
                                            for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                                if ((f53Var3.q & 131072) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        f53Var2 = f53Var3;
                                                    } else {
                                                        if (z83Var == null) {
                                                            z83Var = new z83(new f53[16]);
                                                        }
                                                        if (f53Var2 != null) {
                                                            z83Var.b(f53Var2);
                                                            f53Var2 = null;
                                                        }
                                                        z83Var.b(f53Var3);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        f53Var2 = x92.O(z83Var);
                                    }
                                }
                                f53Var = f53Var.s;
                            }
                        }
                        X = X.u();
                        f53Var = (X == null || (wa3Var = X.T) == null) ? null : wa3Var.e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        this.S0 = true;
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            this.S0 = false;
            C(viewStructure);
        } catch (Throwable th) {
            this.S0 = false;
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Object a;
        zc1 f;
        if (this.L0) {
            z5 z5Var = this.K0;
            removeCallbacks(z5Var);
            MotionEvent motionEvent2 = this.B0;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.L0 = false;
            } else {
                z5Var.run();
            }
        }
        if (!p(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || r(motionEvent))) {
            int i = i(motionEvent);
            if ((i & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            boolean z = motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5;
            boolean z2 = motionEvent.isFromSource(8194) || motionEvent.isFromSource(1048584);
            if (z && z2) {
                Object parent = getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null || (a = view.getTag(2131296328)) == null) {
                    a = xq.a(1);
                }
                if (a.equals(xq.a(1)) && (f = ((mc1) getFocusOwner()).f()) != null) {
                    cb3 W = x92.W(f);
                    if (!w70.B(W).N(W, true).a((Float.floatToRawIntBits(motionEvent.getX()) << 32) | (Float.floatToRawIntBits(motionEvent.getY()) & 4294967295L))) {
                        ((mc1) getFocusOwner()).b(8, false, true);
                    }
                }
            }
            if ((i & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.eq0
    public final void e(br2 br2Var) {
        hr2 hr2Var = this.t;
        if (hr2Var != null) {
            l13 l13Var = (l13) hr2Var.a.p;
            if (l13Var.o && !l13Var.q) {
                y30 y30Var = hr2Var.d;
                if (y30Var != null) {
                    y30Var.cancel();
                }
                hr2Var.d = null;
                return;
            }
            if (l13Var.p) {
                return;
            }
            if (!l13Var.q) {
                du3.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
            }
            if (!l13Var.r.i()) {
                du3.a("Attempted to start retaining exited values with pending exited values");
            }
            l13Var.q = false;
        }
    }

    public final View findViewByAccessibilityIdTraversal(int i) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (invoke instanceof View) {
                return (View) invoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        vy3 a;
        if (view == null || this.h0.a) {
            return super.focusSearch(view, i);
        }
        View rootView = getRootView();
        rootView.getClass();
        View findNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i);
        if (findNextFocus == null || !d7.i(this, findNextFocus)) {
            findNextFocus = null;
        }
        if (view == this) {
            zc1 b = dy6.b(((mc1) getFocusOwner()).c);
            a = b != null ? dy6.c(b) : null;
            if (a == null) {
                a = hc1.a(view, this);
            }
        } else {
            a = hc1.a(view, this);
        }
        ac1 d = hc1.d(i);
        int d2 = d != null ? d.d() : 6;
        ez3 ez3Var = new ez3();
        if (((mc1) getFocusOwner()).e(d2, a, new t5(ez3Var, (byte) 0)) == null) {
            return view;
        }
        if (ez3Var.o == null) {
            if (findNextFocus == null) {
                return super.focusSearch(view, i);
            }
        } else if (findNextFocus == null || dx6.a(d2) || jl6.h(dy6.c((zc1) ez3Var.o), hc1.a(findNextFocus, this), a, d2)) {
            return this;
        }
        return findNextFocus;
    }

    public a2 getAccessibilityManager() {
        return getComposeViewContext().k;
    }

    public final ee getAndroidViewsHandler$ui() {
        if (this.e0 == null) {
            ee eeVar = new ee(getContext());
            this.e0 = eeVar;
            addView(eeVar, -1);
            requestLayout();
        }
        ee eeVar2 = this.e0;
        eeVar2.getClass();
        return eeVar2;
    }

    public uv getAutofillTree() {
        return this.N;
    }

    public b70 getClipboard() {
        return getComposeViewContext().n;
    }

    public c70 getClipboardManager() {
        return getComposeViewContext().m;
    }

    public final wb0 getComposeViewContext() {
        return get_composeViewContext();
    }

    public final boolean getComposeViewContextIncrementedDuringInit$ui() {
        return this.R0;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.U.getValue();
    }

    public final k7 getContentCaptureManager$ui() {
        return this.L;
    }

    public rh0 getCoroutineContext() {
        return this.B;
    }

    public tu0 getDensity() {
        return (tu0) this.y.getValue();
    }

    public vy3 getEmbeddedViewFocusRect() {
        if (isFocused()) {
            zc1 b = dy6.b(((mc1) getFocusOwner()).c);
            if (b != null) {
                return dy6.c(b);
            }
            return null;
        }
        View findFocus = findFocus();
        if (findFocus != null) {
            return hc1.a(findFocus, this);
        }
        return null;
    }

    public kc1 getFocusOwner() {
        return this.A;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        vy3 embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.a);
            rect.top = Math.round(embeddedViewFocusRect.b);
            rect.right = Math.round(embeddedViewFocusRect.c);
            rect.bottom = Math.round(embeddedViewFocusRect.d);
            return;
        }
        if (x92.j(((mc1) getFocusOwner()).e(6, null, new w5((byte) 0)), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public od1 getFontFamilyResolver() {
        return (od1) this.w0.getValue();
    }

    public nd1 getFontLoader() {
        return getComposeViewContext().o;
    }

    public final gr2 getFrameEndScheduler$ui() {
        return this.s;
    }

    public rt1 getGraphicsContext() {
        return this.M;
    }

    public vu1 getHapticFeedBack() {
        return getComposeViewContext().q;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return ((sk) this.h0.d).x() || !this.w.isEmpty();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public u72 getInputModeManager() {
        u72 u72Var = this.y0;
        if (u72Var == null) {
            u72Var = new u72(isInTouchMode() ? 1 : 2);
            this.y0 = u72Var;
        }
        return u72Var;
    }

    public final y72 getInsetsListener() {
        return this.F;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.o0;
    }

    @Override // android.view.View, android.view.ViewParent
    public pk2 getLayoutDirection() {
        return (pk2) this.x0.getValue();
    }

    public du2 getLocaleList() {
        return (du2) this.V.getValue();
    }

    public long getMeasureIteration() {
        if (this.h0.a) {
            return 1L;
        }
        h72.a("measureIteration should be only used during the measure/layout pass");
        return 1L;
    }

    public h53 getModifierLocalManager() {
        return this.z0;
    }

    public n6 getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    public zq3 getPlacementScope() {
        tf2 tf2Var = br3.a;
        return new v03(this, (byte) 1);
    }

    public final pg1 getPlayNavigationSoundEffect$ui() {
        return this.M0;
    }

    public ws3 getPointerIconService() {
        return this.V0;
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final o62 m13getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.r;
    }

    public xy3 getRectManager() {
        return this.I;
    }

    public r24 getRetainedValuesStore() {
        return this.v;
    }

    public gl2 getRoot() {
        return this.G;
    }

    public final hx0 getSavedStateRegistry() {
        hx0 hx0Var = this.u;
        if (hx0Var != null) {
            return hx0Var;
        }
        wb0 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        i64 i64Var = composeViewContext.e;
        i64Var.getClass();
        Object parent = getParent();
        parent.getClass();
        View view = (View) parent;
        Object tag = view.getTag(2131296341);
        LinkedHashMap linkedHashMap = null;
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            str = String.valueOf(view.getId());
        }
        String c = nt4.c("SaveableStateRegistry:", str);
        f44 c2 = i64Var.c();
        Bundle m = c2.m(c);
        if (m != null) {
            linkedHashMap = new LinkedHashMap();
            for (String str2 : m.keySet()) {
                ArrayList parcelableArrayList = m.getParcelableArrayList(str2);
                parcelableArrayList.getClass();
                linkedHashMap.put(str2, parcelableArrayList);
            }
        }
        j1 j1Var = new j1((byte) 18);
        t11 t11Var = y54.a;
        x54 x54Var = new x54(linkedHashMap, j1Var);
        boolean z = false;
        if (c2.u(c) == null) {
            try {
                c2.B(c, new ea0(x54Var, (byte) 1));
                z = true;
            } catch (IllegalArgumentException unused) {
            }
        }
        hx0 hx0Var2 = new hx0(x54Var, new ix0(z, c2, c));
        this.u = hx0Var2;
        return hx0Var2;
    }

    public final boolean getScrollCaptureInProgress() {
        n13 n13Var;
        if (Build.VERSION.SDK_INT >= 31 && (n13Var = this.T0) != null && ((Boolean) ((tm3) n13Var.o).getValue()).booleanValue()) {
            return true;
        }
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof n6) {
                return ((n6) parent).getScrollCaptureInProgress();
            }
        }
        return false;
    }

    public bb4 getSemanticsOwner() {
        return this.J;
    }

    public il2 getSharedDrawScope() {
        return getComposeViewContext().s;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? ch.a.a(this) : this.d0;
    }

    public yj3 getSnapshotObserver() {
        return this.c0;
    }

    public yj4 getSoftwareKeyboardController() {
        qr0 qr0Var = this.v0;
        if (qr0Var != null) {
            return qr0Var;
        }
        qr0 qr0Var2 = new qr0(getTextInputService());
        this.v0 = qr0Var2;
        return qr0Var2;
    }

    public fv4 getTextInputService() {
        fv4 fv4Var = this.t0;
        if (fv4Var != null) {
            return fv4Var;
        }
        fv4 fv4Var2 = new fv4(getLegacyTextInputServiceAndroid());
        this.t0 = fv4Var2;
        return fv4Var2;
    }

    public jw4 getTextToolbar() {
        xc xcVar = this.A0;
        if (xcVar != null) {
            return xcVar;
        }
        xc xcVar2 = new xc(this);
        this.A0 = xcVar2;
        return xcVar2;
    }

    public final h44 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public x75 getViewConfiguration() {
        return getComposeViewContext().r;
    }

    public be5 getWindowInfo() {
        return getComposeViewContext().t;
    }

    public final void h(gl2 gl2Var, boolean z) {
        this.h0.h(gl2Var, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01b2 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:97:0x019e, B:103:0x01aa, B:105:0x01b2, B:106:0x01bc, B:110:0x01b5), top: B:96:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b5 A[Catch: all -> 0x01cd, TryCatch #3 {all -> 0x01cd, blocks: (B:97:0x019e, B:103:0x01aa, B:105:0x01b2, B:106:0x01bc, B:110:0x01b5), top: B:96:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x004e A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:121:0x0034, B:123:0x003e, B:128:0x004e, B:131:0x007d, B:133:0x0081, B:135:0x0090, B:137:0x0096, B:13:0x00a1, B:21:0x00b4, B:23:0x00ba, B:88:0x018e, B:89:0x019a, B:138:0x0056, B:144:0x0062, B:147:0x006a), top: B:120:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e8 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f9 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x012d A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0137 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0152 A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016a A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x017c A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017f A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:26:0x00ca, B:33:0x00db, B:37:0x00e8, B:38:0x00eb, B:40:0x00ef, B:42:0x00f5, B:44:0x00f9, B:45:0x00ff, B:48:0x0107, B:51:0x010f, B:52:0x011b, B:54:0x0121, B:56:0x0127, B:58:0x012d, B:59:0x0133, B:61:0x0137, B:62:0x013b, B:67:0x014e, B:69:0x0152, B:70:0x0159, B:76:0x016a, B:77:0x0174, B:79:0x017c, B:80:0x017f, B:86:0x0186), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018e A[Catch: all -> 0x0076, TRY_ENTER, TryCatch #0 {all -> 0x0076, blocks: (B:121:0x0034, B:123:0x003e, B:128:0x004e, B:131:0x007d, B:133:0x0081, B:135:0x0090, B:137:0x0096, B:13:0x00a1, B:21:0x00b4, B:23:0x00ba, B:88:0x018e, B:89:0x019a, B:138:0x0056, B:144:0x0062, B:147:0x006a), top: B:120:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n6.i(android.view.MotionEvent):int");
    }

    @Override // defpackage.eq0
    public final void k(br2 br2Var) {
        y30 y30Var;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(o35.K());
        }
        hr2 hr2Var = this.t;
        if (hr2Var != null) {
            gr2 gr2Var = this.s;
            gr2Var.getClass();
            l13 l13Var = (l13) hr2Var.a.p;
            if (!l13Var.o || l13Var.q) {
                return;
            }
            try {
                y30Var = ((ll5) gr2Var).o.v(new e9(hr2Var, (byte) 15));
            } catch (CancellationException unused) {
                if (!l13Var.p) {
                    if (l13Var.q) {
                        du3.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    l13Var.a();
                    l13Var.q = true;
                }
                y30Var = null;
            }
            y30 y30Var2 = hr2Var.d;
            if (y30Var2 != null) {
                y30Var2.cancel();
            }
            hr2Var.d = y30Var;
        }
    }

    public final void n(gl2 gl2Var) {
        this.h0.w(gl2Var, false);
        z83 z = gl2Var.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            n((gl2) objArr[i2]);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        r24 r24Var;
        Object obj;
        super.onAttachedToWindow();
        if (!getRoot().I()) {
            getRoot().d(this);
        }
        setAttached(true);
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(o35.K());
        }
        this.F.onViewAttachedToWindow(this);
        if (!this.R0) {
            getComposeViewContext().e();
        }
        int i = 0;
        this.R0 = false;
        n(getRoot());
        m(getRoot());
        getSnapshotObserver().a.e();
        n6 outOfFrameExecutor = getOutOfFrameExecutor();
        if (outOfFrameExecutor == null) {
            kp.w("Expected the view to be attached to window.");
            return;
        }
        outOfFrameExecutor.G(new s5(this, r0));
        getComposeViewContext().d();
        wb0 composeViewContext = getComposeViewContext();
        composeViewContext.g();
        i85 i85Var = composeViewContext.f;
        gr2 gr2Var = this.s;
        if (i85Var == null || gr2Var == null) {
            r24Var = null;
        } else {
            h85 g = i85Var.g();
            g85 g85Var = new g85();
            mk0 mk0Var = mk0.b;
            g.getClass();
            mk0Var.getClass();
            y8 y8Var = new y8(g, g85Var, mk0Var);
            o60 a = fz3.a(ir2.class);
            String b = a.b();
            if (b == null) {
                kp.q("Local and anonymous classes can not be ViewModels");
                return;
            }
            ir2 ir2Var = (ir2) y8Var.f(a, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(b));
            Object parent = getParent();
            parent.getClass();
            int id = ((View) parent).getId();
            s73 s73Var = ir2Var.b;
            Object b2 = s73Var.b(id);
            if (b2 == null) {
                b2 = new h83(1);
                s73Var.i(id, b2);
            }
            h83 h83Var = (h83) b2;
            Object[] objArr = h83Var.a;
            int i2 = h83Var.b;
            while (true) {
                if (i >= i2) {
                    obj = null;
                    break;
                }
                obj = objArr[i];
                if (!((hr2) obj).c) {
                    break;
                } else {
                    i++;
                }
            }
            hr2 hr2Var = (hr2) obj;
            if (hr2Var == null) {
                hr2Var = new hr2();
                h83Var.a(hr2Var);
            }
            hr2Var.c = true;
            this.t = hr2Var;
            r24Var = hr2Var.b;
        }
        if (r24Var == null) {
            r24Var = g70.F;
        }
        this.v = r24Var;
        bg1 bg1Var = this.r0;
        if (bg1Var != null) {
            bg1Var.k(getComposeViewContext());
            this.r0 = null;
        }
        er2 h = getComposeViewContext().d().h();
        h.a(this);
        h.a(this.L);
        getInputModeManager().a.setValue(new s72(isInTouchMode() ? (byte) 1 : (byte) 2));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        getViewTreeObserver().addOnScrollChangedListener(this);
        getViewTreeObserver().addOnTouchModeChangeListener(this);
        if (Build.VERSION.SDK_INT >= 31) {
            a7.a.b(this);
        }
        n5 m16getAutofillManager = m16getAutofillManager();
        if (m16getAutofillManager != null) {
            ((mc1) getFocusOwner()).g.a(m16getAutofillManager);
            getSemanticsOwner().d.a(m16getAutofillManager);
        }
        ((mc1) getFocusOwner()).g.a(this);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        yc4 yc4Var = (yc4) this.u0.get();
        oa oaVar = (oa) (yc4Var != null ? yc4Var.b : null);
        if (oaVar == null) {
            return getLegacyTextInputServiceAndroid().d;
        }
        yc4 yc4Var2 = (yc4) oaVar.r.get();
        r72 r72Var = (r72) (yc4Var2 != null ? yc4Var2.b : null);
        return r72Var != null && r72Var.b();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        M(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        yc4 yc4Var = (yc4) this.u0.get();
        oa oaVar = (oa) (yc4Var != null ? yc4Var.b : null);
        if (oaVar == null) {
            iv4 legacyTextInputServiceAndroid = getLegacyTextInputServiceAndroid();
            if (legacyTextInputServiceAndroid.d) {
                pi6.b(editorInfo, legacyTextInputServiceAndroid.h, legacyTextInputServiceAndroid.g);
                pi6.a(editorInfo);
                py3 py3Var = new py3(legacyTextInputServiceAndroid.g, new tz5(legacyTextInputServiceAndroid, (byte) 13), legacyTextInputServiceAndroid.h.c);
                legacyTextInputServiceAndroid.i.add(new WeakReference(py3Var));
                return py3Var;
            }
        } else {
            yc4 yc4Var2 = (yc4) oaVar.r.get();
            r72 r72Var = (r72) (yc4Var2 != null ? yc4Var2.b : null);
            if (r72Var != null) {
                return r72Var.a(editorInfo);
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        k7 k7Var = this.L;
        k7Var.getClass();
        i7.e(k7Var, jArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setAttached(false);
        this.F.onViewDetachedFromWindow(this);
        View view = this.z;
        if (o() && view != null) {
            removeView(view);
        }
        h83 h83Var = Z0;
        synchronized (h83Var) {
            h83Var.k(this);
        }
        getComposeViewContext().b();
        xj4 xj4Var = getSnapshotObserver().a;
        q3 q3Var = xj4Var.h;
        if (q3Var != null) {
            q3Var.a();
        }
        xj4Var.a();
        er2 h = getComposeViewContext().d().h();
        h.f(this.L);
        h.f(this);
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        getViewTreeObserver().removeOnScrollChangedListener(this);
        getViewTreeObserver().removeOnTouchModeChangeListener(this);
        hr2 hr2Var = this.t;
        if (hr2Var != null) {
            hr2Var.c = false;
        }
        this.t = null;
        if (Build.VERSION.SDK_INT >= 31) {
            a7.a.a(this);
        }
        n5 m16getAutofillManager = m16getAutofillManager();
        if (m16getAutofillManager != null) {
            getSemanticsOwner().d.k(m16getAutofillManager);
            ((mc1) getFocusOwner()).g.k(m16getAutofillManager);
        }
        xy3 rectManager = getRectManager();
        rectManager.g = rectManager.d.b(0L, 0L, null, 0, 0);
        getRectManager().a();
        xy3 rectManager2 = getRectManager();
        x5 x5Var = rectManager2.i;
        if (x5Var != null) {
            rectManager2.b.removeCallbacks(x5Var);
            rectManager2.i = null;
        }
        ((mc1) getFocusOwner()).g.k(this);
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        mc1 mc1Var = (mc1) getFocusOwner();
        by6.e(mc1Var.c, true);
        if (mc1Var.f() != null) {
            zc1 f = mc1Var.f();
            mc1Var.i(null);
            if (f != null) {
                f.f1(uc1.o, uc1.q);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.o0 = 0L;
        N();
        int i = Build.VERSION.SDK_INT;
        if (32 > i || i >= 34) {
            return;
        }
        M(getResources().getConfiguration());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Trace.beginSection("AndroidOwner:onLayout");
        try {
            this.o0 = 0L;
            this.h0.m(this.O0);
            this.f0 = null;
            N();
            if (this.e0 != null) {
                Trace.beginSection("AndroidOwner:viewLayout");
                getAndroidViewsHandler$ui().layout(0, 0, i3 - i, i4 - i2);
                Trace.endSection();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        f33 f33Var = this.h0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!getRoot().I()) {
                getRoot().d(this);
            }
            if (!isAttachedToWindow()) {
                n(getRoot());
            }
            long d = d(i);
            long d2 = d(i2);
            long D = e44.D((int) (d >>> 32), (int) (d & 4294967295L), (int) (d2 >>> 32), (int) (4294967295L & d2));
            od0 od0Var = this.f0;
            if (od0Var == null) {
                this.f0 = new od0(D);
                this.g0 = false;
            } else if (!od0.b(od0Var.a, D)) {
                this.g0 = true;
            }
            f33Var.x(D);
            f33Var.o();
            setMeasuredDimension(getRoot().U.p.o, getRoot().U.p.p);
            if (this.e0 != null) {
                Trace.beginSection("AndroidOwner:androidViewMeasure");
                getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().U.p.o, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().U.p.p, 1073741824));
                Trace.endSection();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure == null || this.S0) {
            return;
        }
        C(viewStructure);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        vs3 vs3Var;
        int toolType = motionEvent.getToolType(i);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (vs3Var = ((j6) getPointerIconService()).a) == null) ? super.onResolvePointerIcon(motionEvent, i) : b7.b(getContext(), vs3Var);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.q) {
            int[] iArr = hc1.a;
            pk2 pk2Var = pk2.o;
            pk2 pk2Var2 = i != 0 ? i != 1 ? null : pk2.p : pk2Var;
            if (pk2Var2 != null) {
                pk2Var = pk2Var2;
            }
            setLayoutDirection(pk2Var);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        n13 n13Var;
        if (Build.VERSION.SDK_INT < 31 || (n13Var = this.T0) == null) {
            return;
        }
        bb4 semanticsOwner = getSemanticsOwner();
        rh0 coroutineContext = getCoroutineContext();
        z83 z83Var = new z83(new r74[16]);
        u36.b(semanticsOwner.a(), 0, new q74(z83Var));
        Arrays.sort(z83Var.o, 0, z83Var.q, or4.k(new zd3((byte) 28), new zd3((byte) 29)));
        int i = z83Var.q;
        r74 r74Var = (r74) (i == 0 ? null : z83Var.o[i - 1]);
        if (r74Var == null) {
            return;
        }
        ob0 ob0Var = new ob0(r74Var.b(), r74Var.c(), n63.c(coroutineContext), n13Var, this);
        ok2 a = r74Var.a();
        vy3 N = w70.B(a).N(a, true);
        long a2 = r74Var.c().a();
        ScrollCaptureTarget m = t04.m(this, i16.b(w70.c0(N)), new Point((int) (a2 >> 32), (int) (a2 & 4294967295L)), ob0Var);
        m.setScrollBounds(i16.b(r74Var.c()));
        consumer.accept(m);
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        N();
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z) {
        getInputModeManager().a.setValue(new s72(z ? 1 : 2));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        k7 k7Var = this.L;
        k7Var.getClass();
        i7.g(k7Var, longSparseArray);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        boolean K;
        this.Q0 = true;
        super.onWindowFocusChanged(z);
        if (!z || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (K = o35.K())) {
            return;
        }
        setShowLayoutBounds(K);
        m(getRoot());
    }

    public final boolean q(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean r(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.B0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, Rect rect) {
        byte b = 1;
        if (!isFocused()) {
            ac1 d = hc1.d(i);
            int d2 = d != null ? d.d() : 7;
            Boolean e = ((mc1) getFocusOwner()).e(d2, rect != null ? new vy3(rect.left, rect.top, rect.right, rect.bottom) : null, new y5(d2, (byte) 0));
            Boolean bool = Boolean.TRUE;
            if (!x92.j(e, bool)) {
                if (!x92.j(((mc1) getFocusOwner()).e(d2, null, new y5(d2, b)), bool)) {
                    if (hasFocus() && dx6.a(d2)) {
                        return ((mc1) getFocusOwner()).h(d2);
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void s(float[] fArr) {
        D();
        c33.e(fArr, this.m0);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.q0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.q0 & 4294967295L));
        float[] fArr2 = this.k0;
        c33.d(fArr2);
        c33.f(fArr2, intBitsToFloat, intBitsToFloat2);
        float o = d7.o(fArr2, 0, fArr, 0);
        float o2 = d7.o(fArr2, 0, fArr, 1);
        float o3 = d7.o(fArr2, 0, fArr, 2);
        float o4 = d7.o(fArr2, 0, fArr, 3);
        float o5 = d7.o(fArr2, 1, fArr, 0);
        float o6 = d7.o(fArr2, 1, fArr, 1);
        float o7 = d7.o(fArr2, 1, fArr, 2);
        float o8 = d7.o(fArr2, 1, fArr, 3);
        float o9 = d7.o(fArr2, 2, fArr, 0);
        float o10 = d7.o(fArr2, 2, fArr, 1);
        float o11 = d7.o(fArr2, 2, fArr, 2);
        float o12 = d7.o(fArr2, 2, fArr, 3);
        float o13 = d7.o(fArr2, 3, fArr, 0);
        float o14 = d7.o(fArr2, 3, fArr, 1);
        float o15 = d7.o(fArr2, 3, fArr, 2);
        float o16 = d7.o(fArr2, 3, fArr, 3);
        fArr[0] = o;
        fArr[1] = o2;
        fArr[2] = o3;
        fArr[3] = o4;
        fArr[4] = o5;
        fArr[5] = o6;
        fArr[6] = o7;
        fArr[7] = o8;
        fArr[8] = o9;
        fArr[9] = o10;
        fArr[10] = o11;
        fArr[11] = o12;
        fArr[12] = o13;
        fArr[13] = o14;
        fArr[14] = o15;
        fArr[15] = o16;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j) {
        this.K.v = j;
    }

    public final void setComposeViewContext(wb0 wb0Var) {
        if (getCoroutineContext() != wb0Var.c().k() && !((y83) getRoot().n()).isEmpty()) {
            h72.a("Changing ComposeViewContext cannot change the coroutine context without disposing of the composition first.");
        }
        xi4 x = x92.x();
        bg1 e = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        try {
            wb0 wb0Var2 = get_composeViewContext();
            if (wb0Var != wb0Var2) {
                if (isAttachedToWindow()) {
                    wb0Var2.b();
                    wb0Var.e();
                }
                set_composeViewContext(wb0Var);
                setCoroutineContext(wb0Var.c().k());
            }
        } finally {
            x92.Z(x, I, e);
        }
    }

    public final void setComposeViewContextIncrementedDuringInit$ui(boolean z) {
        this.R0 = z;
    }

    public final void setConfiguration(Configuration configuration) {
        this.U.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(k7 k7Var) {
        this.L = k7Var;
    }

    public void setCoroutineContext(rh0 rh0Var) {
        this.B = rh0Var;
    }

    public final void setFrameEndScheduler$ui(gr2 gr2Var) {
        this.s = gr2Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j) {
        this.o0 = j;
    }

    public final void setOnReadyForComposition(bg1 bg1Var) {
        getDerivedIsAttached();
        if (isAttachedToWindow() || this.R0) {
            bg1Var.k(getComposeViewContext());
        } else {
            this.r0 = bg1Var;
        }
    }

    public final void setPlayNavigationSoundEffect$ui(pg1 pg1Var) {
        this.M0 = pg1Var;
    }

    /* renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m14setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(o62 o62Var) {
        this.r = o62Var;
    }

    public void setShowLayoutBounds(boolean z) {
        this.d0 = z;
    }

    public void setUncaughtExceptionHandler(h44 h44Var) {
        this.h0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final long t(long j) {
        D();
        long b = c33.b(j, this.m0);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.q0 >> 32)) + Float.intBitsToFloat((int) (b >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.q0 & 4294967295L)) + Float.intBitsToFloat((int) (b & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public final void u(boolean z) {
        f33 f33Var = this.h0;
        if (((sk) f33Var.d).x() || ((z83) ((f44) f33Var.e).p).q != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            try {
                if (f33Var.m(z ? this.O0 : this.P0)) {
                    requestLayout();
                }
                f33Var.c(false);
                getRectManager().a();
                if (this.R) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.R = false;
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void v(gl2 gl2Var, long j) {
        f33 f33Var = this.h0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            f33Var.n(gl2Var, j);
            if (!((sk) f33Var.d).x()) {
                f33Var.c(false);
                getRectManager().a();
                this.P0.a();
                if (this.R) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.R = false;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    public final boolean w(int i) {
        if (!ac1.b(i, 7) && !ac1.b(i, 8)) {
            Integer c = hc1.c(i);
            if (c == null) {
                throw ru3.d("Invalid focus direction");
            }
            int intValue = c.intValue();
            zc1 f = ((mc1) getFocusOwner()).f();
            if (f == null) {
                kp.w("findNextViewInEmbeddedView called when owner does not have anything focused.");
                return false;
            }
            Integer c2 = hc1.c(i);
            if (c2 == null) {
                throw ru3.d("Invalid focus direction");
            }
            int intValue2 = c2.intValue();
            y75 y75Var = x92.X(f).C;
            View interopView = y75Var != null ? y75Var.getInteropView() : null;
            View findFocus = findFocus();
            FocusFinder focusFinder = FocusFinder.getInstance();
            View rootView = getRootView();
            rootView.getClass();
            View findNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, findFocus, intValue2);
            if (findNextFocus == null || interopView == null || !d7.i(interopView, findNextFocus)) {
                findNextFocus = null;
            }
            if (findNextFocus != null) {
                return hc1.b(findNextFocus, Integer.valueOf(intValue), null);
            }
        }
        return false;
    }

    public final void x() {
        h83 h83Var;
        Object[] objArr;
        if (this.b0) {
            xj4 xj4Var = getSnapshotObserver().a;
            tf2 tf2Var = new tf2((byte) 15);
            synchronized (xj4Var.g) {
                try {
                    z83 z83Var = xj4Var.f;
                    int i = z83Var.q;
                    int i2 = 0;
                    int i3 = 0;
                    while (true) {
                        objArr = z83Var.o;
                        if (i2 >= i) {
                            break;
                        }
                        wj4 wj4Var = (wj4) objArr[i2];
                        wj4Var.d(tf2Var);
                        if (!wj4Var.f.j()) {
                            i3++;
                        } else if (i3 > 0) {
                            Object[] objArr2 = z83Var.o;
                            objArr2[i2 - i3] = objArr2[i2];
                        }
                        i2++;
                    }
                    int i4 = i - i3;
                    Arrays.fill(objArr, i4, i, (Object) null);
                    z83Var.q = i4;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.b0 = false;
        }
        ee eeVar = this.e0;
        if (eeVar != null) {
            c(eeVar);
        }
        n5 m16getAutofillManager = m16getAutofillManager();
        if (m16getAutofillManager != null) {
            t73 t73Var = m16getAutofillManager.v;
            if (t73Var.d == 0 && m16getAutofillManager.w) {
                m16getAutofillManager.o.t().commit();
                m16getAutofillManager.w = false;
            }
            if (t73Var.d != 0) {
                m16getAutofillManager.w = true;
            }
        }
        while (this.E0.j() && this.E0.g(0) != null) {
            int i5 = this.E0.b;
            int i6 = 0;
            while (true) {
                h83Var = this.E0;
                if (i6 < i5) {
                    zf1 zf1Var = (zf1) h83Var.g(i6);
                    this.E0.o(i6, null);
                    if (zf1Var != null) {
                        zf1Var.a();
                    }
                    i6++;
                }
            }
            h83Var.m(0, i5);
        }
    }

    public final void y(gl2 gl2Var) {
        u6 u6Var = this.K;
        u6Var.L = true;
        if (u6Var.o()) {
            u6Var.p(gl2Var);
        }
        k7 k7Var = this.L;
        k7Var.t = true;
        if (k7Var.d()) {
            k7Var.u.c(t45.a);
        }
    }

    public final void z(gl2 gl2Var, boolean z, boolean z2, boolean z3) {
        gl2 u;
        gl2 u2;
        f33 f33Var = this.h0;
        if (!z) {
            if (f33Var.w(gl2Var, z2) && z3) {
                H(gl2Var);
                return;
            }
            return;
        }
        sk skVar = (sk) f33Var.d;
        gl2 gl2Var2 = gl2Var.v;
        kl2 kl2Var = gl2Var.U;
        if (gl2Var2 == null) {
            h72.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int ordinal = kl2Var.d.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                return;
            }
            if (ordinal != 2 && ordinal != 3) {
                if (ordinal != 4) {
                    kp.r();
                    return;
                }
                if (!kl2Var.e || z2) {
                    kl2Var.e = true;
                    kl2Var.p.I = true;
                    if (gl2Var.e0) {
                        return;
                    }
                    if ((x92.j(gl2Var.K(), Boolean.TRUE) || f33.j(gl2Var)) && ((u = gl2Var.u()) == null || !u.U.e)) {
                        skVar.a(gl2Var, ha2.o);
                    } else if ((gl2Var.J() || f33.k(gl2Var)) && ((u2 = gl2Var.u()) == null || !u2.q())) {
                        skVar.a(gl2Var, ha2.q);
                    }
                    if (f33Var.b || !z3) {
                        return;
                    }
                    H(gl2Var);
                    return;
                }
                return;
            }
        }
        ((z83) f33Var.g).b(new e33(gl2Var, true, z2));
    }

    /* renamed from: getAutofill, reason: merged with bridge method [inline-methods] */
    public m5 m15getAutofill() {
        return this.W;
    }

    /* renamed from: getAutofillManager, reason: merged with bridge method [inline-methods] */
    public n5 m16getAutofillManager() {
        return this.a0;
    }

    /* renamed from: getDragAndDropManager, reason: merged with bridge method [inline-methods] */
    public c8 m17getDragAndDropManager() {
        return this.C;
    }

    public s73 getLayoutNodes() {
        return this.H;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i;
        generateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @av0
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    public static /* synthetic */ void getPlayNavigationSoundEffect$ui$annotations() {
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m12getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    @av0
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public static /* synthetic */ void getWindowInfo$annotations() {
    }

    public i44 getRootForTest() {
        return this;
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(h44 h44Var) {
    }
}
