package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ht {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public hj0 g;
    public yj0 h;
    public xj0 i;
    public ij0 j;
    public List k;
    public int l;
    public byte m;

    public final jt a() {
        String str;
        String str2;
        hj0 hj0Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (hj0Var = this.g) != null) {
            return new jt(str, str2, this.c, this.d, this.e, this.f, hj0Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }
}
