package defpackage;

import java.util.List;
import java.util.regex.Matcher;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x23 {
    public final Matcher a;
    public final CharSequence b;
    public w23 c;

    public x23(Matcher matcher, CharSequence charSequence) {
        this.a = matcher;
        this.b = charSequence;
    }

    public final List a() {
        w23 w23Var = this.c;
        if (w23Var != null) {
            return w23Var;
        }
        w23 w23Var2 = new w23(this);
        this.c = w23Var2;
        return w23Var2;
    }

    public final w82 b() {
        Matcher matcher = this.a;
        return b33.g0(matcher.start(), matcher.end());
    }

    public final x23 c() {
        Matcher matcher = this.a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.b;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        matcher2.getClass();
        if (matcher2.find(end)) {
            return new x23(matcher2, charSequence);
        }
        return null;
    }
}
