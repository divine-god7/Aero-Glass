package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pt extends wj0 {
    public final long a;
    public final String b;
    public final qj0 c;
    public final rj0 d;
    public final sj0 e;
    public final vj0 f;

    public pt(long j, String str, qj0 qj0Var, rj0 rj0Var, sj0 sj0Var, vj0 vj0Var) {
        this.a = j;
        this.b = str;
        this.c = qj0Var;
        this.d = rj0Var;
        this.e = sj0Var;
        this.f = vj0Var;
    }

    public final ot a() {
        ot otVar = new ot();
        otVar.a = this.a;
        otVar.b = this.b;
        otVar.c = this.c;
        otVar.d = this.d;
        otVar.e = this.e;
        otVar.f = this.f;
        otVar.g = (byte) 1;
        return otVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wj0) {
            pt ptVar = (pt) ((wj0) obj);
            if (this.a == ptVar.a && this.b.equals(ptVar.b) && this.c.equals(ptVar.c) && this.d.equals(ptVar.d)) {
                sj0 sj0Var = ptVar.e;
                sj0 sj0Var2 = this.e;
                if (sj0Var2 != null ? sj0Var2.equals(sj0Var) : sj0Var == null) {
                    vj0 vj0Var = ptVar.f;
                    vj0 vj0Var2 = this.f;
                    if (vj0Var2 != null ? vj0Var2.equals(vj0Var) : vj0Var == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        sj0 sj0Var = this.e;
        int hashCode2 = (hashCode ^ (sj0Var == null ? 0 : sj0Var.hashCode())) * 1000003;
        vj0 vj0Var = this.f;
        return hashCode2 ^ (vj0Var != null ? vj0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
