package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class hb3 {
    public final z83 a = new z83(new ta3[16]);
    public final h83 b = new h83(10);

    public boolean a(m03 m03Var, ok2 ok2Var, h77 h77Var, boolean z) {
        z83 z83Var = this.a;
        Object[] objArr = z83Var.o;
        int i = z83Var.q;
        boolean z2 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z2 = ((ta3) objArr[i2]).a(m03Var, ok2Var, h77Var, z) || z2;
        }
        return z2;
    }

    public void b(h77 h77Var) {
        z83 z83Var = this.a;
        int i = z83Var.q;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (((ta3) z83Var.o[i]).d.i()) {
                z83Var.k(i);
            }
        }
    }
}
