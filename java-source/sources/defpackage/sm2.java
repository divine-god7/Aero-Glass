package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sm2 {
    public final /* synthetic */ byte a;
    public final qm3 b;
    public final qm3 c;
    public boolean d;
    public Object e;
    public final un2 f;

    public sm2(int i, int i2, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new qm3(i);
                this.c = new qm3(i2);
                this.f = new un2(i, 30, 100);
                break;
            default:
                this.b = new qm3(i);
                this.c = new qm3(i2);
                this.f = new un2(i, 90, 200);
                break;
        }
    }

    public final void a(int i, int i2) {
        byte b = this.a;
        qm3 qm3Var = this.c;
        un2 un2Var = this.f;
        qm3 qm3Var2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                if (i < 0.0f) {
                    k72.a("Index should be non-negative");
                }
                qm3Var2.i(i);
                un2Var.b(i);
                qm3Var.i(i2);
                break;
            default:
                if (i < 0.0f) {
                    k72.a("Index should be non-negative (" + i + ")");
                }
                qm3Var2.i(i);
                un2Var.b(i);
                qm3Var.i(i2);
                break;
        }
    }
}
