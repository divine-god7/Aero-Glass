package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y44 {
    public int a;
    public e22[] b = new e22[32];
    public float[] c = new float[32];
    public byte[] d = new byte[32];
    public final r83 e;
    public final r83 f;

    public y44() {
        r83 r83Var = v64.a;
        this.e = new r83();
        this.f = new r83();
    }

    public final void a(e22 e22Var) {
        int x0 = aq.x0(this.b, e22Var);
        if (x0 >= 0) {
            e22[] e22VarArr = this.b;
            int i = x0 + 1;
            aq.m0(x0, i, this.a, e22VarArr, e22VarArr);
            e22[] e22VarArr2 = this.b;
            int i2 = this.a;
            e22VarArr2[i2 - 1] = null;
            float[] fArr = this.c;
            System.arraycopy(fArr, i, fArr, x0, i2 - i);
            byte[] bArr = this.d;
            System.arraycopy(bArr, i, bArr, x0, this.a - i);
            this.a--;
        }
    }
}
