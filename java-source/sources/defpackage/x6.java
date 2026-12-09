package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x6 implements ViewTranslationCallback {
    public static final x6 a = new x6();

    public final boolean onClearTranslation(View view) {
        zf1 zf1Var;
        view.getClass();
        k7 contentCaptureManager$ui = ((n6) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.s = g7.o;
        r82 c = contentCaptureManager$ui.c();
        Object[] objArr = c.c;
        long[] jArr = c.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        q83 q83Var = ((ab4) objArr[(i << 3) + i3]).a.d.o;
                        Object g = q83Var.g(db4.C);
                        if (g == null) {
                            g = null;
                        }
                        if (g != null) {
                            Object g2 = q83Var.g(sa4.n);
                            r1 r1Var = (r1) (g2 != null ? g2 : null);
                            if (r1Var != null && (zf1Var = (zf1) r1Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        bg1 bg1Var;
        view.getClass();
        k7 contentCaptureManager$ui = ((n6) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.s = g7.o;
        r82 c = contentCaptureManager$ui.c();
        Object[] objArr = c.c;
        long[] jArr = c.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        q83 q83Var = ((ab4) objArr[(i << 3) + i3]).a.d.o;
                        Object g = q83Var.g(db4.C);
                        if (g == null) {
                            g = null;
                        }
                        if (x92.j(g, Boolean.TRUE)) {
                            Object g2 = q83Var.g(sa4.m);
                            r1 r1Var = (r1) (g2 != null ? g2 : null);
                            if (r1Var != null && (bg1Var = (bg1) r1Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        bg1 bg1Var;
        view.getClass();
        k7 contentCaptureManager$ui = ((n6) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.s = g7.p;
        r82 c = contentCaptureManager$ui.c();
        Object[] objArr = c.c;
        long[] jArr = c.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        q83 q83Var = ((ab4) objArr[(i << 3) + i3]).a.d.o;
                        Object g = q83Var.g(db4.C);
                        if (g == null) {
                            g = null;
                        }
                        if (x92.j(g, Boolean.FALSE)) {
                            Object g2 = q83Var.g(sa4.m);
                            r1 r1Var = (r1) (g2 != null ? g2 : null);
                            if (r1Var != null && (bg1Var = (bg1) r1Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
