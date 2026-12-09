package defpackage;

import java.util.regex.Matcher;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class n16 {
    public static final d91 a = new d91((byte) 0);

    public static final x23 a(Matcher matcher, String str) {
        if (matcher.find(0)) {
            return new x23(matcher, str);
        }
        return null;
    }

    public static final x23 b(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new x23(matcher, charSequence);
        }
        return null;
    }
}
