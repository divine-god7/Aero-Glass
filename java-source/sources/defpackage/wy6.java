package defpackage;

import android.app.Application;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wy6 {
    public final ju6 a;

    public wy6(ju6 ju6Var) {
        this.a = ju6Var;
    }

    public static i b(t67 t67Var) {
        uv6 uv6Var = new uv6();
        uv6Var.s = t67Var;
        qh6 qh6Var = new qh6((Object) uv6Var, (byte) 3);
        kw0 kw0Var = kw0.o;
        t67Var.a(kw0Var, qh6Var);
        int i = k.w;
        i iVar = new i(uv6Var, ih.class, sy6.a);
        uv6Var.a(iVar, x77.a(kw0Var, iVar));
        return iVar;
    }

    public final i a(lx5 lx5Var) {
        String sb;
        ju6 ju6Var = this.a;
        String simpleName = cv6.class.getSimpleName();
        Looper looper = ju6Var.f;
        o35.u(looper, "Looper must not be null");
        w73 w73Var = new w73(looper, lx5Var, simpleName);
        String str = jz5.b;
        if (str == null) {
            str = Application.getProcessName();
            jz5.b = str;
        }
        if (str == null) {
            sb = "__PH_INTERNAL__NO_PROCESS__";
        } else {
            int length = str.length() + 1;
            int identityHashCode = System.identityHashCode(cv6.class);
            StringBuilder sb2 = new StringBuilder(length + String.valueOf(identityHashCode).length());
            sb2.append(str);
            sb2.append('|');
            sb2.append(identityHashCode);
            sb = sb2.toString();
        }
        au6 au6Var = new au6(ju6Var, sb, w73Var);
        hb6 hb6Var = hb6.s;
        jz3 jz3Var = new jz3();
        jz3Var.d = w73Var;
        jz3Var.b = au6Var;
        jz3Var.c = hb6Var;
        jz3Var.e = new j61[]{vi6.b};
        jz3Var.a = false;
        o35.m("Must set unregister function", ((hb6) jz3Var.c) != null);
        o35.m("Must set holder", ((w73) jz3Var.d) != null);
        ct2 ct2Var = (ct2) ((w73) jz3Var.d).b;
        o35.u(ct2Var, "Key must not be null");
        w73 w73Var2 = (w73) jz3Var.d;
        ij3 ij3Var = new ij3(jz3Var, w73Var2, (j61[]) jz3Var.e, jz3Var.a);
        k44 k44Var = new k44(jz3Var, ct2Var);
        o35.u((ct2) w73Var2.b, "Listener has already been released.");
        mt1 mt1Var = ju6Var.i;
        mt1Var.getClass();
        ms4 ms4Var = new ms4();
        mt1Var.e(ms4Var, 0, ju6Var);
        nm5 nm5Var = new nm5(new wm5(new om5(ij3Var, k44Var), ms4Var), mt1Var.i.get(), ju6Var);
        jn5 jn5Var = mt1Var.m;
        jn5Var.sendMessage(jn5Var.obtainMessage(8, nm5Var));
        return b(ms4Var.a);
    }
}
