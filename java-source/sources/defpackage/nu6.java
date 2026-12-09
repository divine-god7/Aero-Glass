package defpackage;

import android.content.Context;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nu6 implements qt6 {
    public final zl2 a;
    public final lt6 b;

    public nu6(Context context, lt6 lt6Var) {
        this.b = lt6Var;
        j20 j20Var = j20.e;
        i25.b(context);
        g25 c = i25.a().c(j20Var);
        if (j20.d.contains(new b41("json"))) {
            new zl2(new gu6(c, (byte) 0));
        }
        this.a = new zl2(new gu6(c, (byte) 1));
    }

    @Override // defpackage.qt6
    public final void a(lx5 lx5Var) {
        gv5 gv5Var;
        ec3 ec3Var;
        h25 h25Var = (h25) this.a.get();
        av6 av6Var = av6.D;
        ki0 ki0Var = (ki0) lx5Var.p;
        ((jq6) lx5Var.q).h = false;
        jq6 jq6Var = (jq6) lx5Var.q;
        jq6Var.f = Boolean.FALSE;
        ki0Var.p = new pq6(jq6Var);
        try {
            av6.s();
            ik6 ik6Var = new ik6(ki0Var);
            uw3 uw3Var = new uw3();
            av6Var.g(uw3Var);
            HashMap hashMap = new HashMap(uw3Var.o);
            HashMap hashMap2 = new HashMap(uw3Var.p);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gv5Var = new gv5(byteArrayOutputStream, hashMap, hashMap2);
                ec3Var = (ec3) hashMap.get(ik6.class);
            } catch (IOException unused) {
            }
            if (ec3Var == null) {
                throw new c41("No encoder for ".concat(String.valueOf(ik6.class)));
            }
            ec3Var.a(ik6Var, gv5Var);
            h25Var.a(new mu(byteArrayOutputStream.toByteArray(), jv3.p), new g24((byte) 12));
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
