package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l43 implements dx3 {
    public final /* synthetic */ byte a;
    public final dx3 b;
    public final dx3 c;

    public /* synthetic */ l43(dx3 dx3Var, dx3 dx3Var2, byte b) {
        this.a = b;
        this.b = dx3Var;
        this.c = dx3Var2;
    }

    @Override // defpackage.cx3
    public final Object get() {
        byte b = this.a;
        dx3 dx3Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new k43((Context) ((lk0) dx3Var).b, (ki0) ((lk0) this.c).get());
            default:
                return new h54(new av1((byte) 26), new av6((byte) 25), pu.f, (b74) dx3Var.get(), this.c);
        }
    }
}
