package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class iz3 implements Serializable {
    public final Pattern o;

    public iz3(String str) {
        Pattern compile = Pattern.compile(str);
        compile.getClass();
        this.o = compile;
    }

    public final boolean a(CharSequence charSequence) {
        charSequence.getClass();
        return this.o.matcher(charSequence).matches();
    }

    public final String b(String str, String str2) {
        str.getClass();
        String replaceAll = this.o.matcher(str).replaceAll(str2);
        replaceAll.getClass();
        return replaceAll;
    }

    public final String toString() {
        String pattern = this.o.toString();
        pattern.getClass();
        return pattern;
    }
}
