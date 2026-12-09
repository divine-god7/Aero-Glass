package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class pt6 {
    public static final CursorAnchorInfo a(CursorAnchorInfo.Builder builder, bv4 bv4Var, kx3 kx3Var, qv4 qv4Var, Matrix matrix, vy3 vy3Var, vy3 vy3Var2, boolean z, boolean z2, boolean z3, boolean z4) {
        builder.reset();
        builder.setMatrix(matrix);
        long j = bv4Var.b;
        aw4 aw4Var = bv4Var.c;
        int f = aw4.f(j);
        builder.setSelectionRange(f, aw4.e(bv4Var.b));
        u14 u14Var = u14.p;
        if (z && f >= 0) {
            kx3Var.a(f);
            vy3 c = qv4Var.c(f);
            float x = b33.x(c.a, 0.0f, (int) (qv4Var.c >> 32));
            boolean b = b(vy3Var, x, c.b);
            boolean b2 = b(vy3Var, x, c.d);
            boolean z5 = qv4Var.a(f) == u14Var;
            int i = (b || b2) ? 1 : 0;
            if (!b || !b2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f2 = c.b;
            float f3 = c.d;
            builder.setInsertionMarkerLocation(x, f2, f3, f3, i);
        }
        if (z2) {
            int f4 = aw4Var != null ? aw4.f(aw4Var.a) : -1;
            int e = aw4Var != null ? aw4.e(aw4Var.a) : -1;
            if (f4 >= 0 && f4 < e) {
                builder.setComposingText(f4, bv4Var.a.p.subSequence(f4, e));
                kx3Var.a(f4);
                kx3Var.a(e);
                float[] fArr = new float[(e - f4) * 4];
                qv4Var.b.a(im4.a(f4, e), fArr);
                for (int i2 = f4; i2 < e; i2++) {
                    kx3Var.a(i2);
                    int i3 = (i2 - f4) * 4;
                    float f5 = fArr[i3];
                    float f6 = fArr[i3 + 1];
                    float f7 = fArr[i3 + 2];
                    float f8 = fArr[i3 + 3];
                    int i4 = (vy3Var.a < f7 ? 1 : 0) & (f5 < vy3Var.c ? 1 : 0) & (vy3Var.b < f8 ? 1 : 0) & (f6 < vy3Var.d ? 1 : 0);
                    if (!b(vy3Var, f5, f6) || !b(vy3Var, f7, f8)) {
                        i4 |= 2;
                    }
                    if (qv4Var.a(i2) == u14Var) {
                        i4 |= 4;
                    }
                    builder.addCharacterBounds(i2, f5, f6, f7, f8, i4);
                }
            }
        }
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 33 && z3) {
            h2.f(builder, vy3Var2);
        }
        if (i5 >= 34 && z4 && !vy3Var.h()) {
            r63 r63Var = qv4Var.b;
            int i6 = r63Var.f - 1;
            if (i6 < 0) {
                i6 = 0;
            }
            int y = b33.y(r63Var.e(vy3Var.b), 0, i6);
            int y2 = b33.y(r63Var.e(vy3Var.d), 0, i6);
            if (y <= y2) {
                while (true) {
                    builder.addVisibleLineBounds(qv4Var.f(y), r63Var.f(y), qv4Var.g(y), r63Var.b(y));
                    if (y == y2) {
                        break;
                    }
                    y++;
                }
            }
        }
        return builder.build();
    }

    public static final boolean b(vy3 vy3Var, float f, float f2) {
        float f3 = vy3Var.a;
        if (f > vy3Var.c || f3 > f) {
            return false;
        }
        return f2 <= vy3Var.d && vy3Var.b <= f2;
    }
}
