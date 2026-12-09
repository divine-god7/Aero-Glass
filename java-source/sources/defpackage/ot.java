package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ot {
    public long a;
    public String b;
    public qj0 c;
    public rj0 d;
    public sj0 e;
    public vj0 f;
    public byte g;

    public final pt a() {
        String str;
        qj0 qj0Var;
        rj0 rj0Var;
        if (this.g == 1 && (str = this.b) != null && (qj0Var = this.c) != null && (rj0Var = this.d) != null) {
            return new pt(this.a, str, qj0Var, rj0Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((1 & this.g) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }
}
