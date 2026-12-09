package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ec1 extends f53 implements pc1, ViewTreeObserver.OnGlobalFocusChangeListener {
    public ViewTreeObserver C;
    public final dc1 D;
    public final dc1 E;

    /* JADX WARN: Type inference failed for: r0v0, types: [dc1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [dc1] */
    public ec1() {
        final byte b = 0;
        this.D = new bg1(this) { // from class: dc1
            public final /* synthetic */ ec1 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                byte b2 = b;
                t45 t45Var = t45.a;
                ec1 ec1Var = this.p;
                u30 u30Var = (u30) obj;
                switch (b2) {
                    case u42.s /* 0 */:
                        View a = cx6.a(ec1Var);
                        if (!a.isFocused() && !a.hasFocus()) {
                            kc1 focusOwner = ((n6) x92.Y(ec1Var)).getFocusOwner();
                            View U = b33.U(ec1Var);
                            Integer c = hc1.c(u30Var.a);
                            int[] iArr = new int[2];
                            U.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            a.getLocationOnScreen(iArr2);
                            zc1 b3 = dy6.b(((mc1) focusOwner).c);
                            Rect rect = null;
                            vy3 c2 = b3 != null ? dy6.c(b3) : null;
                            if (c2 != null) {
                                int i = (int) c2.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) c2.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) c2.c) + i2) - i3, (((int) c2.d) + i5) - i6);
                            }
                            if (!hc1.b(a, c, rect)) {
                                u30Var.b = true;
                                break;
                            }
                        }
                        break;
                    default:
                        cx6.a(ec1Var);
                        break;
                }
                return t45Var;
            }
        };
        final byte b2 = 1;
        this.E = new bg1(this) { // from class: dc1
            public final /* synthetic */ ec1 p;

            {
                this.p = this;
            }

            @Override // defpackage.bg1
            public final Object k(Object obj) {
                byte b22 = b2;
                t45 t45Var = t45.a;
                ec1 ec1Var = this.p;
                u30 u30Var = (u30) obj;
                switch (b22) {
                    case u42.s /* 0 */:
                        View a = cx6.a(ec1Var);
                        if (!a.isFocused() && !a.hasFocus()) {
                            kc1 focusOwner = ((n6) x92.Y(ec1Var)).getFocusOwner();
                            View U = b33.U(ec1Var);
                            Integer c = hc1.c(u30Var.a);
                            int[] iArr = new int[2];
                            U.getLocationOnScreen(iArr);
                            int[] iArr2 = new int[2];
                            a.getLocationOnScreen(iArr2);
                            zc1 b3 = dy6.b(((mc1) focusOwner).c);
                            Rect rect = null;
                            vy3 c2 = b3 != null ? dy6.c(b3) : null;
                            if (c2 != null) {
                                int i = (int) c2.a;
                                int i2 = iArr[0];
                                int i3 = iArr2[0];
                                int i4 = (int) c2.b;
                                int i5 = iArr[1];
                                int i6 = iArr2[1];
                                rect = new Rect((i + i2) - i3, (i4 + i5) - i6, (((int) c2.c) + i2) - i3, (((int) c2.d) + i5) - i6);
                            }
                            if (!hc1.b(a, c, rect)) {
                                u30Var.b = true;
                                break;
                            }
                        }
                        break;
                    default:
                        cx6.a(ec1Var);
                        break;
                }
                return t45Var;
            }
        };
    }

    @Override // defpackage.f53
    public final void W0() {
        ViewTreeObserver viewTreeObserver = b33.U(this).getViewTreeObserver();
        this.C = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // defpackage.f53
    public final void X0() {
        ViewTreeObserver viewTreeObserver = this.C;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.C = null;
        b33.U(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
    }

    public final zc1 e1() {
        boolean z;
        if (!this.o.B) {
            h72.b("visitLocalDescendants called on an unattached node");
        }
        f53 f53Var = this.o;
        if ((f53Var.r & 1024) != 0) {
            boolean z2 = false;
            for (f53 f53Var2 = f53Var.t; f53Var2 != null; f53Var2 = f53Var2.t) {
                if ((f53Var2.q & 1024) != 0) {
                    f53 f53Var3 = f53Var2;
                    z83 z83Var = null;
                    while (f53Var3 != null) {
                        if (f53Var3 instanceof zc1) {
                            zc1 zc1Var = (zc1) f53Var3;
                            if (z2) {
                                return zc1Var;
                            }
                            z = false;
                            z2 = true;
                        } else {
                            z = true;
                        }
                        if (z && (f53Var3.q & 1024) != 0 && (f53Var3 instanceof gr0)) {
                            int i = 0;
                            for (f53 f53Var4 = ((gr0) f53Var3).D; f53Var4 != null; f53Var4 = f53Var4.t) {
                                if ((f53Var4.q & 1024) != 0) {
                                    i++;
                                    if (i == 1) {
                                        f53Var3 = f53Var4;
                                    } else {
                                        if (z83Var == null) {
                                            z83Var = new z83(new f53[16]);
                                        }
                                        if (f53Var3 != null) {
                                            z83Var.b(f53Var3);
                                            f53Var3 = null;
                                        }
                                        z83Var.b(f53Var4);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        f53Var3 = x92.O(z83Var);
                    }
                }
            }
        }
        kp.w("Could not find focus target of embedded view wrapper");
        return null;
    }

    @Override // defpackage.pc1
    public final void g0(nc1 nc1Var) {
        nc1Var.c(false);
        nc1Var.a(this.D);
        nc1Var.e(this.E);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z;
        boolean z2;
        if (x92.X(this).B == null) {
            return;
        }
        View a = cx6.a(this);
        kc1 focusOwner = ((n6) x92.Y(this)).getFocusOwner();
        wj3 Y = x92.Y(this);
        if (view != null && !view.equals(Y)) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                if (parent == a.getParent()) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (view2 != null && !view2.equals(Y)) {
            for (ViewParent parent2 = view2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                if (parent2 == a.getParent()) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (z && z2) {
            return;
        }
        if (!z2) {
            if (z && e1().j1().a()) {
                ((mc1) focusOwner).b(8, false, false);
                return;
            }
            return;
        }
        zc1 e1 = e1();
        int ordinal = e1.j1().ordinal();
        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
            return;
        }
        if (ordinal == 3) {
            by6.d(e1);
        } else {
            kp.r();
        }
    }
}
