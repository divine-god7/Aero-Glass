package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qp2 {
    public final n9 a;
    public final q72 b;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public bv4 j;
    public qv4 k;
    public kx3 l;
    public vy3 m;
    public vy3 n;
    public final Object c = new Object();
    public final CursorAnchorInfo.Builder o = new CursorAnchorInfo.Builder();
    public final float[] p = c33.a();
    public final Matrix q = new Matrix();

    public qp2(n9 n9Var, q72 q72Var) {
        this.a = n9Var;
        this.b = q72Var;
    }

    public final void a() {
        float f;
        float f2;
        q72 q72Var = this.b;
        InputMethodManager i = q72Var.i();
        View view = (View) q72Var.p;
        if (!i.isActive(view) || this.j == null || this.l == null || this.k == null || this.m == null || this.n == null) {
            return;
        }
        float[] fArr = this.p;
        c33.d(fArr);
        ok2 ok2Var = (ok2) this.a.v.F.getValue();
        if (ok2Var != null) {
            if (!ok2Var.e0()) {
                ok2Var = null;
            }
            if (ok2Var != null) {
                ok2Var.I(fArr);
            }
        }
        vy3 vy3Var = this.n;
        vy3Var.getClass();
        float f3 = -vy3Var.a;
        vy3 vy3Var2 = this.n;
        vy3Var2.getClass();
        c33.f(fArr, f3, -vy3Var2.b);
        Matrix matrix = this.q;
        w70.d0(matrix, fArr);
        bv4 bv4Var = this.j;
        bv4Var.getClass();
        long j = bv4Var.b;
        kx3 kx3Var = this.l;
        kx3Var.getClass();
        qv4 qv4Var = this.k;
        qv4Var.getClass();
        r63 r63Var = qv4Var.b;
        vy3 vy3Var3 = this.m;
        vy3Var3.getClass();
        float f4 = vy3Var3.d;
        float f5 = vy3Var3.b;
        vy3 vy3Var4 = this.n;
        vy3Var4.getClass();
        boolean z = this.f;
        boolean z2 = this.g;
        boolean z3 = this.h;
        boolean z4 = this.i;
        CursorAnchorInfo.Builder builder = this.o;
        builder.reset();
        builder.setMatrix(matrix);
        aw4 aw4Var = bv4Var.c;
        int f6 = aw4.f(j);
        builder.setSelectionRange(f6, aw4.e(j));
        u14 u14Var = u14.p;
        if (!z || f6 < 0) {
            f = f4;
            f2 = f5;
        } else {
            kx3Var.a(f6);
            vy3 c = qv4Var.c(f6);
            f = f4;
            f2 = f5;
            float x = b33.x(c.a, 0.0f, (int) (qv4Var.c >> 32));
            boolean a = i37.a(vy3Var3, x, c.b);
            boolean a2 = i37.a(vy3Var3, x, c.d);
            boolean z5 = qv4Var.a(f6) == u14Var;
            int i2 = (a || a2) ? 1 : 0;
            if (!a || !a2) {
                i2 |= 2;
            }
            if (z5) {
                i2 |= 4;
            }
            float f7 = c.b;
            float f8 = c.d;
            builder.setInsertionMarkerLocation(x, f7, f8, f8, i2);
        }
        CursorAnchorInfo.Builder builder2 = builder;
        if (z2) {
            int f9 = aw4Var != null ? aw4.f(aw4Var.a) : -1;
            int e = aw4Var != null ? aw4.e(aw4Var.a) : -1;
            if (f9 >= 0 && f9 < e) {
                builder2.setComposingText(f9, bv4Var.a.p.subSequence(f9, e));
                kx3Var.a(f9);
                kx3Var.a(e);
                float[] fArr2 = new float[(e - f9) * 4];
                r63Var.a(im4.a(f9, e), fArr2);
                int i3 = f9;
                while (i3 < e) {
                    kx3Var.a(i3);
                    int i4 = (i3 - f9) * 4;
                    float f10 = fArr2[i4];
                    float f11 = fArr2[i4 + 1];
                    CursorAnchorInfo.Builder builder3 = builder2;
                    float f12 = fArr2[i4 + 2];
                    float f13 = fArr2[i4 + 3];
                    float[] fArr3 = fArr2;
                    int i5 = (vy3Var3.a < f12 ? 1 : 0) & (f10 < vy3Var3.c ? 1 : 0) & (f2 < f13 ? 1 : 0) & (f11 < f ? 1 : 0);
                    if (!i37.a(vy3Var3, f10, f11) || !i37.a(vy3Var3, f12, f13)) {
                        i5 |= 2;
                    }
                    if (qv4Var.a(i3) == u14Var) {
                        i5 |= 4;
                    }
                    int i6 = i3;
                    builder3.addCharacterBounds(i6, f10, f11, f12, f13, i5);
                    builder2 = builder3;
                    i3 = i6 + 1;
                    fArr2 = fArr3;
                }
            }
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33 && z3) {
            h2.g(builder2, vy3Var4);
        }
        if (i7 >= 34 && z4 && !vy3Var3.h()) {
            int i8 = r63Var.f - 1;
            if (i8 < 0) {
                i8 = 0;
            }
            int y = b33.y(r63Var.e(f2), 0, i8);
            int y2 = b33.y(r63Var.e(f), 0, i8);
            if (y <= y2) {
                while (true) {
                    builder2.addVisibleLineBounds(qv4Var.f(y), r63Var.f(y), qv4Var.g(y), r63Var.b(y));
                    if (y == y2) {
                        break;
                    } else {
                        y++;
                    }
                }
            }
        }
        q72Var.i().updateCursorAnchorInfo(view, builder2.build());
        this.e = false;
    }
}
