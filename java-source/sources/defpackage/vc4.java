package defpackage;

import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vc4 {
    public final ny4 a;
    public final b65 b;

    public vc4(ny4 ny4Var, b65 b65Var) {
        ny4Var.getClass();
        b65Var.getClass();
        this.a = ny4Var;
        this.b = b65Var;
    }

    public final pc4 a(pc4 pc4Var) {
        String str;
        this.b.getClass();
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        String uuid = randomUUID.toString();
        uuid.getClass();
        String lowerCase = so4.p(uuid, "-", "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (pc4Var == null || (str = pc4Var.b) == null) ? lowerCase : str;
        int i = pc4Var != null ? pc4Var.c + 1 : 0;
        this.a.getClass();
        return new pc4(i, ny4.a().b, lowerCase, str2);
    }
}
