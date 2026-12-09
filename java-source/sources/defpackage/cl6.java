package defpackage;

import java.text.BreakIterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class cl6 {
    public static final float a(long j) {
        if (Float.intBitsToFloat((int) (j >> 32)) == 0.0f && Float.intBitsToFloat((int) (j & 4294967295L)) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(Float.intBitsToFloat(r0), Float.intBitsToFloat((int) (j & 4294967295L))))) * 180.0f) / 3.1415927f;
    }

    public static final long b(qs3 qs3Var, boolean z) {
        List list = qs3Var.a;
        int size = list.size();
        long j = 0;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            xs3 xs3Var = (xs3) list.get(i2);
            if (xs3Var.d && xs3Var.h) {
                j = qc3.f(j, z ? xs3Var.c : xs3Var.g);
                i++;
            }
        }
        if (i == 0) {
            return 9205357640488583168L;
        }
        return qc3.b(i, j);
    }

    public static final float c(qs3 qs3Var, boolean z) {
        long b = b(qs3Var, z);
        float f = 0.0f;
        if (qc3.c(b, 9205357640488583168L)) {
            return 0.0f;
        }
        List list = qs3Var.a;
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            xs3 xs3Var = (xs3) list.get(i2);
            if (xs3Var.d && xs3Var.h) {
                i++;
                f = qc3.d(qc3.e(z ? xs3Var.c : xs3Var.g, b)) + f;
            }
        }
        return f / i;
    }

    public static x1 d(Locale locale) {
        x1 x1Var = x1.f;
        if (x1Var != null) {
            return x1Var;
        }
        x1 x1Var2 = new x1((byte) 1);
        x1Var2.d = BreakIterator.getWordInstance(locale);
        x1.f = x1Var2;
        return x1Var2;
    }
}
