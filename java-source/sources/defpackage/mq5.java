package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mq5 {
    public final int a;
    public final vo5 b;

    public mq5(vo5 vo5Var, int i) {
        if (vo5Var == null) {
            kp.q("format options cannot be null");
            throw null;
        }
        if (i < 0) {
            kp.q(ge.h(i, "invalid index: ", new StringBuilder(String.valueOf(i).length() + 15)));
            throw null;
        }
        this.a = i;
        this.b = vo5Var;
    }

    public void a(qo5 qo5Var, Object obj) {
        qo5Var.c(Integer.valueOf(obj.hashCode()), uo5.HEX, this.b);
    }
}
