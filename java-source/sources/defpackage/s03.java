package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s03 implements tu0 {
    public boolean o;
    public long p = 9223372034707292159L;
    public long q = 0;
    public final /* synthetic */ u03 r;

    public s03(u03 u03Var) {
        this.r = u03Var;
    }

    public final void a(e22 e22Var, float f) {
        u03 u03Var = this.r;
        y44 y44Var = u03Var.E;
        if (y44Var == null) {
            y44Var = new y44();
            u03Var.E = y44Var;
        }
        int x0 = aq.x0(y44Var.b, e22Var);
        if (x0 >= 0) {
            float[] fArr = y44Var.c;
            if (fArr[x0] != f) {
                fArr[x0] = f;
                y44Var.d[x0] = 1;
                return;
            } else {
                byte[] bArr = y44Var.d;
                if (bArr[x0] == 2) {
                    bArr[x0] = 0;
                    return;
                }
                return;
            }
        }
        int i = y44Var.a;
        e22[] e22VarArr = y44Var.b;
        if (i == e22VarArr.length) {
            int i2 = i * 2;
            y44Var.b = (e22[]) Arrays.copyOf(e22VarArr, i2);
            y44Var.c = Arrays.copyOf(y44Var.c, i2);
            y44Var.d = Arrays.copyOf(y44Var.d, i2);
        }
        y44Var.b[i] = e22Var;
        y44Var.d[i] = 3;
        y44Var.c[i] = f;
        y44Var.a++;
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.r.b();
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.r.n();
    }
}
