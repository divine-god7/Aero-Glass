package defpackage;

import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zp5 extends ur5 {
    public static final Set t;
    public static final bp5 u;
    public static final xp5 v;
    public final String p;
    public final Level q;
    public final Set r;
    public final bp5 s;

    static {
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(d87.a, oo5.a, po5.a)));
        t = unmodifiableSet;
        bp5 bp5Var = new bp5(ai6.b(unmodifiableSet));
        u = bp5Var;
        v = new xp5(Level.ALL, unmodifiableSet, bp5Var);
    }

    public /* synthetic */ zp5(String str, Level level, Set set, bp5 bp5Var) {
        super(str);
        this.p = ip6.b(str);
        this.q = level;
        this.r = set;
        this.s = bp5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0483  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void S(defpackage.a87 r30, java.lang.String r31, java.util.logging.Level r32, java.util.Set r33, defpackage.bp5 r34) {
        /*
            Method dump skipped, instructions count: 1175
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zp5.S(a87, java.lang.String, java.util.logging.Level, java.util.Set, bp5):void");
    }

    @Override // defpackage.ur5
    public final boolean r(Level level) {
        int c = ip6.c(level);
        return Log.isLoggable(this.p, c) || Log.isLoggable("all", c);
    }

    @Override // defpackage.ur5
    public final void u(a87 a87Var) {
        S(a87Var, this.p, this.q, this.r, this.s);
    }
}
