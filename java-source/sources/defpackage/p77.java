package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class p77 {
    public static final n77 d = new n77();
    public final p77 a;
    public final gh4 b;
    public boolean c = false;

    public /* synthetic */ p77(p77 p77Var, gh4 gh4Var) {
        if (p77Var != null) {
            uy5.b(p77Var.c);
        }
        this.a = p77Var;
        this.b = gh4Var;
    }

    public final p77 a() {
        if (this.c) {
            kp.w("Already frozen");
            return null;
        }
        this.c = true;
        p77 p77Var = this.a;
        return (p77Var == null || !this.b.isEmpty()) ? this : p77Var;
    }

    public final boolean b() {
        if (this.b.containsKey(d)) {
            return true;
        }
        p77 p77Var = this.a;
        return p77Var != null && p77Var.b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (p77 p77Var = this; p77Var != null; p77Var = p77Var.a) {
            for (int i = 0; i < p77Var.b.q; i++) {
                sb.append('[');
                sb.append(this.b.h(i));
                sb.append("], ");
            }
        }
        sb.append('>');
        return sb.toString();
    }
}
