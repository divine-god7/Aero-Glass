package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vw3 implements e65 {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public c71 d;
    public final fc3 e;

    public /* synthetic */ vw3(fc3 fc3Var, byte b) {
        this.a = b;
        this.e = fc3Var;
    }

    @Override // defpackage.e65
    public final e65 b(String str) {
        byte b = this.a;
        fc3 fc3Var = this.e;
        switch (b) {
            case u42.s /* 0 */:
                if (this.b) {
                    throw new c41("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tw3) fc3Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new c41("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((gv5) fc3Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new c41("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((z06) fc3Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // defpackage.e65
    public final e65 c(boolean z) {
        byte b = this.a;
        fc3 fc3Var = this.e;
        switch (b) {
            case u42.s /* 0 */:
                if (this.b) {
                    throw new c41("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tw3) fc3Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new c41("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((gv5) fc3Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new c41("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((z06) fc3Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
