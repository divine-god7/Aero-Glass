package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class v07 {
    public static final boolean a(p62 p62Var) {
        return !p62Var.h && p62Var.d;
    }

    public static final boolean b(p62 p62Var) {
        return p62Var.h && !p62Var.d;
    }

    public static final long c(p62 p62Var, li3 li3Var, o62 o62Var, boolean z) {
        float intBitsToFloat;
        long floatToRawIntBits;
        long j;
        long j2 = p62Var.g;
        if (li3Var != null) {
            int i = o62Var.a;
            if (i == 1) {
                intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            } else if (i == 2) {
                intBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L));
            }
            if (li3Var == li3.p) {
                long floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat);
                floatToRawIntBits = Float.floatToRawIntBits(0.0f);
                j = floatToRawIntBits2 << 32;
            } else {
                long floatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
                floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat);
                j = floatToRawIntBits3 << 32;
            }
            j2 = j | (floatToRawIntBits & 4294967295L);
        }
        long e = qc3.e(d(p62Var, li3Var, o62Var), j2);
        if (z || !p62Var.i) {
            return e;
        }
        return 0L;
    }

    public static final long d(p62 p62Var, li3 li3Var, o62 o62Var) {
        float intBitsToFloat;
        long floatToRawIntBits;
        long j;
        if (li3Var == null) {
            return p62Var.c;
        }
        int i = o62Var.a;
        if (i == 1) {
            intBitsToFloat = Float.intBitsToFloat((int) (p62Var.c >> 32));
        } else {
            if (i != 2) {
                return p62Var.c;
            }
            intBitsToFloat = Float.intBitsToFloat((int) (p62Var.c & 4294967295L));
        }
        if (li3Var == li3.p) {
            long floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat);
            floatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j = floatToRawIntBits2 << 32;
        } else {
            long floatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat);
            j = floatToRawIntBits3 << 32;
        }
        return j | (4294967295L & floatToRawIntBits);
    }
}
