package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y72 extends q70 implements Runnable, yc3, View.OnAttachStateChangeListener {
    public boolean q;
    public int r;
    public ff5 s;
    public final q83 t;
    public final qm3 u;
    public final h83 v;
    public final sj4 w;

    public y72() {
        super(1);
        q83 q83Var = new q83(9);
        nf5.a.getClass();
        q83Var.m(mf5.b, new eg5("caption bar"));
        q83Var.m(mf5.c, new eg5("display cutout"));
        q83Var.m(mf5.d, new eg5("ime"));
        q83Var.m(mf5.e, new eg5("mandatory system gestures"));
        q83Var.m(mf5.f, new eg5("navigation bars"));
        q83Var.m(mf5.g, new eg5("status bars"));
        q83Var.m(mf5.h, new eg5("system gestures"));
        q83Var.m(mf5.i, new eg5("tappable element"));
        q83Var.m(mf5.j, new eg5("waterfall"));
        this.t = q83Var;
        this.u = new qm3(0);
        this.v = new h83(4);
        this.w = new sj4();
    }

    public final void E(ff5 ff5Var) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        long[] jArr2;
        int[] iArr2;
        Object[] objArr2;
        long j2;
        int i;
        s73 s73Var = pf5.a;
        int[] iArr3 = s73Var.b;
        Object[] objArr3 = s73Var.c;
        long[] jArr3 = s73Var.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j3 = jArr3[i2];
                z = true;
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j3 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr3[i6];
                            nf5 nf5Var = (nf5) objArr3[i6];
                            v72 i8 = ff5Var.a.i(i7);
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            long j4 = (i8.a << 48) | (i8.b << 32) | (i8.c << 16) | i8.d;
                            Object g = this.t.g(nf5Var);
                            g.getClass();
                            eg5 eg5Var = (eg5) g;
                            j2 = j3;
                            if (!pk4.d(j4, eg5Var.h)) {
                                eg5Var.h = j4;
                                z2 = true;
                                if (!pk4.d(j4, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                v72 j5 = ff5Var.a.j(i7);
                                objArr2 = objArr3;
                                long j6 = (j5.b << 32) | (j5.a << 48) | (j5.c << 16) | j5.d;
                                if (!pk4.d(eg5Var.i, j6)) {
                                    eg5Var.i = j6;
                                    z2 = true;
                                    if (!pk4.d(j6, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            eg5Var.a.setValue(Boolean.valueOf(ff5Var.a.u(i7)));
                            i = 8;
                        } else {
                            jArr2 = jArr3;
                            iArr2 = iArr3;
                            objArr2 = objArr3;
                            j2 = j3;
                            i = i3;
                        }
                        j3 = j2 >> i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr3 = jArr2;
                        iArr3 = iArr2;
                    }
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr3;
                    iArr = iArr3;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr3 = jArr;
                iArr3 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        xw0 h = ff5Var.a.h();
        if (h == null) {
            j = 0;
        } else {
            v72 a = h.a();
            j = (a.a << c3) | (a.b << c2) | (a.c << c) | a.d;
        }
        q83 q83Var = this.t;
        nf5.a.getClass();
        Object g2 = q83Var.g(mf5.j);
        g2.getClass();
        eg5 eg5Var2 = (eg5) g2;
        eg5Var2.a.setValue(Boolean.valueOf(!pk4.d(j, 0L)));
        if (!pk4.d(eg5Var2.h, j)) {
            eg5Var2.h = j;
            eg5Var2.i = j;
            z2 = z;
            if (!pk4.d(j, 0L)) {
                z3 = z2;
            }
        }
        if (h == null) {
            h83 h83Var = this.v;
            if (h83Var.b > 0) {
                h83Var.d();
                this.w.clear();
                z2 = z;
            }
        } else {
            List a2 = eu6.a(h.a);
            int size = a2.size();
            h83 h83Var2 = this.v;
            if (size < h83Var2.b) {
                h83Var2.m(a2.size(), this.v.b);
                this.w.f(a2.size(), this.w.size());
                z2 = z;
            } else {
                int size2 = a2.size() - this.v.b;
                int i9 = 0;
                while (i9 < size2) {
                    h83 h83Var3 = this.v;
                    h83Var3.a(ux5.x(a2.get(h83Var3.b)));
                    this.w.add(new o72(ru3.j(this.v.b, "display cutout rect ")));
                    i9++;
                    z2 = z;
                }
            }
            List list = a2;
            int size3 = list.size();
            for (int i10 = 0; i10 < size3; i10++) {
                Rect rect = (Rect) a2.get(i10);
                w83 w83Var = (w83) this.v.g(i10);
                if (!x92.j(w83Var.getValue(), rect)) {
                    w83Var.setValue(rect);
                    z2 = z;
                }
            }
            if (!list.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.u.h() != 0) && z2) {
            qm3 qm3Var = this.u;
            qm3Var.i(qm3Var.h() + 1);
            synchronized (ej4.c) {
                r83 r83Var = ej4.j.h;
                if (r83Var != null) {
                    boolean z5 = z;
                    z4 = r83Var.h() == z5 ? z5 : false;
                }
            }
            if (z4) {
                ej4.c();
            }
        }
    }

    @Override // defpackage.yc3
    public final ff5 b(View view, ff5 ff5Var) {
        if (this.q) {
            this.s = ff5Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return ff5Var;
            }
        } else if (this.r == 0) {
            E(ff5Var);
        }
        return ff5Var;
    }

    @Override // defpackage.q70
    public final void e(me5 me5Var) {
        boolean z = false;
        this.q = false;
        int d = me5Var.a.d();
        this.r &= ~d;
        this.s = null;
        nf5 nf5Var = (nf5) pf5.a.b(d);
        if (nf5Var != null) {
            Object g = this.t.g(nf5Var);
            g.getClass();
            eg5 eg5Var = (eg5) g;
            eg5Var.c.i(0.0f);
            eg5Var.e.i(1.0f);
            eg5Var.d.i(0L);
            eg5Var.c.i(0.0f);
            eg5Var.b.setValue(Boolean.FALSE);
            eg5Var.j = -1L;
            eg5Var.k = -1L;
            qm3 qm3Var = this.u;
            qm3Var.i(qm3Var.h() + 1);
            synchronized (ej4.c) {
                r83 r83Var = ej4.j.h;
                if (r83Var != null) {
                    if (r83Var.h()) {
                        z = true;
                    }
                }
            }
            if (z) {
                ej4.c();
            }
        }
    }

    @Override // defpackage.q70
    public final void f() {
        this.q = true;
    }

    @Override // defpackage.q70
    public final ff5 g(ff5 ff5Var, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            me5 me5Var = (me5) list.get(i);
            nf5 nf5Var = (nf5) pf5.a.b(me5Var.a.d());
            if (nf5Var != null) {
                Object g = this.t.g(nf5Var);
                g.getClass();
                eg5 eg5Var = (eg5) g;
                if (((Boolean) eg5Var.b.getValue()).booleanValue()) {
                    le5 le5Var = me5Var.a;
                    eg5Var.c.i(le5Var.c());
                    eg5Var.e.i(le5Var.a());
                    eg5Var.d.i(le5Var.b());
                }
            }
        }
        E(ff5Var);
        return ff5Var;
    }

    @Override // defpackage.q70
    public final q72 h(me5 me5Var, q72 q72Var) {
        ff5 ff5Var = this.s;
        boolean z = false;
        this.q = false;
        this.s = null;
        if (me5Var.a.b() > 0 && ff5Var != null) {
            int d = me5Var.a.d();
            this.r |= d;
            nf5 nf5Var = (nf5) pf5.a.b(d);
            if (nf5Var != null) {
                Object g = this.t.g(nf5Var);
                g.getClass();
                eg5 eg5Var = (eg5) g;
                v72 i = ff5Var.a.i(d);
                long j = (i.a << 48) | (i.b << 32) | (i.c << 16) | i.d;
                long j2 = eg5Var.h;
                if (!pk4.d(j, j2)) {
                    eg5Var.j = j2;
                    eg5Var.k = j;
                    eg5Var.b.setValue(Boolean.TRUE);
                    le5 le5Var = me5Var.a;
                    eg5Var.c.i(le5Var.c());
                    eg5Var.e.i(le5Var.a());
                    eg5Var.d.i(le5Var.b());
                    qm3 qm3Var = this.u;
                    qm3Var.i(qm3Var.h() + 1);
                    synchronized (ej4.c) {
                        r83 r83Var = ej4.j.h;
                        if (r83Var != null) {
                            if (r83Var.h()) {
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        ej4.c();
                        return q72Var;
                    }
                }
            }
        }
        return q72Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        int i = v75.a;
        q75.b(view, this);
        me5.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        int i = v75.a;
        q75.b(view, null);
        me5.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.q) {
            this.r = 0;
            this.q = false;
            ff5 ff5Var = this.s;
            if (ff5Var != null) {
                E(ff5Var);
                this.s = null;
            }
        }
    }
}
