package defpackage;

import java.text.Normalizer;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rn {
    public static final iz3 b = new iz3("\\p{Mn}+");
    public static final iz3 c = new iz3("\\s+");
    public static final iz3 d = new iz3("[\\p{L}\\p{N}]+");
    public final bg1 a;

    public rn(bg1 bg1Var) {
        this.a = bg1Var;
    }

    public final String a(String str) {
        str.getClass();
        String normalize = Normalizer.normalize((String) this.a.k(str), Normalizer.Form.NFD);
        normalize.getClass();
        String b2 = b.b(normalize, "");
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = b2.toLowerCase(locale);
        lowerCase.getClass();
        return c.b(ko4.S(lowerCase).toString(), " ");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x029e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0298  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List b(java.lang.String r25, java.util.List r26, defpackage.bg1 r27, defpackage.bg1 r28) {
        /*
            Method dump skipped, instructions count: 813
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rn.b(java.lang.String, java.util.List, bg1, bg1):java.util.List");
    }
}
