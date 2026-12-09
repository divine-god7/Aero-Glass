package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y64 implements dx3 {
    public final /* synthetic */ byte a;
    public final dx3 b;
    public final dx3 c;
    public final dx3 d;

    public /* synthetic */ y64(dx3 dx3Var, dx3 dx3Var2, dx3 dx3Var3, byte b) {
        this.a = b;
        this.b = dx3Var;
        this.c = dx3Var2;
        this.d = dx3Var3;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        dx3 dx3Var = this.d;
        dx3 dx3Var2 = this.c;
        dx3 dx3Var3 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new ki0((Context) dx3Var3.get(), (h54) dx3Var2.get(), (hv) ((o51) dx3Var).get(), (byte) 12);
            default:
                return new i25(new av1((byte) 26), new av6((byte) 25), (mq0) ((nq0) dx3Var3).get(), (yu) ((r55) dx3Var2).get(), (m40) ((lg5) dx3Var).get());
        }
    }
}
