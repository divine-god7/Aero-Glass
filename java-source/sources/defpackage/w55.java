package defpackage;

import android.os.Trace;
import android.view.View;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class w55 {
    public final /* synthetic */ byte a;

    public /* synthetic */ w55(byte b) {
        this.a = b;
    }

    public static void a(String str) {
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }

    public static final i85 d(View view) {
        view.getClass();
        while (view != null) {
            Object tag = view.getTag(2131296473);
            i85 i85Var = tag instanceof i85 ? (i85) tag : null;
            if (i85Var != null) {
                return i85Var;
            }
            Object b = ho4.b(view);
            view = b instanceof View ? (View) b : null;
        }
        return null;
    }

    public static final boolean e(p12 p12Var) {
        if (p12Var instanceof vd5) {
            return ((vd5) p12Var).g;
        }
        if (p12Var instanceof vq1) {
            return ((vq1) p12Var).d;
        }
        if (p12Var instanceof nm4) {
            return ((nm4) p12Var).d;
        }
        return false;
    }

    public static final boolean f(p12 p12Var) {
        if (p12Var instanceof w61) {
            return true;
        }
        if (!(p12Var instanceof md1)) {
            return false;
        }
        s52 s52Var = ((md1) p12Var).c;
        if (s52Var != null && s52Var.isEmpty()) {
            return false;
        }
        Iterator<E> it = s52Var.iterator();
        while (it.hasNext()) {
            if (((p12) it.next()) instanceof w61) {
                return true;
            }
        }
        return false;
    }

    public static final boolean g(p12 p12Var) {
        return (p12Var instanceof vd5) || (p12Var instanceof vq1) || (p12Var instanceof nm4);
    }

    public static final long h(String str, long j, long j2, long j3) {
        String str2;
        int i = lr4.a;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        Long s = so4.s(10, str2);
        if (s == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = s.longValue();
        if (j2 <= longValue && longValue <= j3) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + longValue + '\'').toString());
    }

    public static int i(int i, int i2, String str) {
        return (int) h(str, i, 1L, (i2 & 8) != 0 ? Integer.MAX_VALUE : 2097150);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b(byte[] r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w55.b(byte[], int, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int c(java.lang.String r26, byte[] r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w55.c(java.lang.String, byte[], int, int):int");
    }
}
