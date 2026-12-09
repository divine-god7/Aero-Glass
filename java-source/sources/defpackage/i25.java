package defpackage;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i25 {
    public static volatile rn0 e;
    public final d70 a;
    public final d70 b;
    public final mq0 c;
    public final yu d;

    public i25(d70 d70Var, d70 d70Var2, mq0 mq0Var, yu yuVar, m40 m40Var) {
        this.a = d70Var;
        this.b = d70Var2;
        this.c = mq0Var;
        this.d = yuVar;
        ((Executor) m40Var.p).execute(new pc(m40Var, (byte) 10));
    }

    public static i25 a() {
        rn0 rn0Var = e;
        if (rn0Var != null) {
            return (i25) rn0Var.t.get();
        }
        kp.w("Not initialized!");
        return null;
    }

    public static void b(Context context) {
        if (e == null) {
            synchronized (i25.class) {
                try {
                    if (e == null) {
                        qn0 qn0Var = new qn0();
                        context.getClass();
                        qn0Var.o = context;
                        e = qn0Var.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final g25 c(j20 j20Var) {
        byte[] bytes;
        Set unmodifiableSet = j20Var instanceof j20 ? Collections.unmodifiableSet(j20.d) : Collections.singleton(new b41("proto"));
        ki0 a = pv.a();
        j20Var.getClass();
        a.q = "cct";
        String str = j20Var.a;
        String str2 = j20Var.b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = ("1$" + str + "\\" + str2).getBytes(Charset.forName("UTF-8"));
        }
        a.p = bytes;
        return new g25(unmodifiableSet, a.a(), this);
    }
}
