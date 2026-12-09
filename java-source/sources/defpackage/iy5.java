package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iy5 implements ly5 {
    public final /* synthetic */ byte o;
    public final m40 p;
    public final String q;

    public /* synthetic */ iy5(m40 m40Var, String str, byte b) {
        this.o = b;
        this.p = m40Var;
        this.q = str;
    }

    @Override // defpackage.ly5
    public final m40 b(iw5 iw5Var) {
        byte b = this.o;
        String str = this.q;
        m40 m40Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                m40 m = m40Var.m();
                m.t(str, iw5Var);
                ((HashMap) m.r).put(str, Boolean.TRUE);
                return m;
            default:
                m40Var.t(str, iw5Var);
                return m40Var;
        }
    }
}
