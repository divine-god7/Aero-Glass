package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qt {
    public oj0 a;
    public List b;
    public List c;
    public Boolean d;
    public pj0 e;
    public List f;
    public int g;
    public byte h;

    public final rt a() {
        oj0 oj0Var;
        if (this.h == 1 && (oj0Var = this.a) != null) {
            return new rt(oj0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }
}
