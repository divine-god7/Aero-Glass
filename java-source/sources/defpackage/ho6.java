package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ho6 {
    public static final boolean a(gz1 gz1Var) {
        gz1Var.getClass();
        boolean z = gz1Var instanceof tq1;
        dc5 dc5Var = dc5.o;
        if (!z) {
            return gz1Var instanceof jc5 ? ((jc5) gz1Var).e == dc5Var : (gz1Var instanceof pd5) && ((pd5) gz1Var).e == dc5Var;
        }
        tq1 tq1Var = (tq1) gz1Var;
        dc5 dc5Var2 = tq1Var.e;
        return dc5Var2 != null ? dc5Var2 == dc5Var : tq1Var.b == uq1.s;
    }

    public static final CharSequence b(CharSequence charSequence) {
        return charSequence.length() <= 5000 ? charSequence : (Character.isHighSurrogate(charSequence.charAt(4999)) && Character.isLowSurrogate(charSequence.charAt(5000))) ? ko4.P(charSequence, 4999) : ko4.P(charSequence, 5000);
    }
}
