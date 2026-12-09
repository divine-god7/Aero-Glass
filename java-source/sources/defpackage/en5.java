package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class en5 extends ht1 {
    public static final q72 j = new q72("ClientTelemetry.API", new zl5((byte) 2), new av1(14));
    public static final q72 k = new q72("ModuleInstall.API", new zl5((byte) 3), new av1(14));

    public t67 c(gi3... gi3VarArr) {
        byte b = 0;
        o35.m("Please provide at least one OptionalModuleApi.", gi3VarArr.length > 0);
        for (gi3 gi3Var : gi3VarArr) {
            o35.u(gi3Var, "Requested API must not be null.");
        }
        jh b2 = jh.b(Arrays.asList(gi3VarArr), false);
        if (b2.o.isEmpty()) {
            return dh6.h(new n53(0, true));
        }
        ls4 b3 = ls4.b();
        b3.a = new j61[]{xh6.a};
        b3.c = (short) 27301;
        b3.b = false;
        b3.d = new cn5(this, b2, b);
        return b(0, b3.a());
    }

    public t67 d(qs4 qs4Var) {
        ls4 b = ls4.b();
        b.a = new j61[]{rh6.a};
        b.b = false;
        b.d = new tz5(qs4Var, (byte) 19);
        return b(2, b.a());
    }
}
