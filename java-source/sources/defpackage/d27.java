package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class d27 {
    public static final int b(u03 u03Var, i4 i4Var) {
        u03 J0 = u03Var.J0();
        if (J0 == null) {
            h72.b("Child of " + u03Var + " cannot be null when calculating alignment line");
        }
        if (u03Var.R0().a().containsKey(i4Var)) {
            Integer num = (Integer) u03Var.R0().a().get(i4Var);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int l0 = J0.l0(i4Var);
            if (l0 != Integer.MIN_VALUE) {
                boolean z = u03Var.B;
                boolean z2 = u03Var.C;
                J0.B = true;
                u03Var.C = true;
                u03Var.X0();
                J0.B = z;
                u03Var.C = z2;
                return l0 + ((int) (i4Var instanceof b22 ? J0.T0() & 4294967295L : J0.T0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }
}
