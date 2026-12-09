package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lj6 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ ul6 e;

    public /* synthetic */ lj6(ul6 ul6Var, String str, String str2, String str3, byte b) {
        this.a = b;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = ul6Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        String str = this.d;
        String str2 = this.c;
        String str3 = this.b;
        ul6 ul6Var = this.e;
        switch (b) {
            case u42.s /* 0 */:
                xx6 xx6Var = ul6Var.d;
                xx6Var.W();
                da6 da6Var = xx6Var.q;
                xx6.V(da6Var);
                return da6Var.S0(str3, str2, str);
            case 1:
                xx6 xx6Var2 = ul6Var.d;
                xx6Var2.W();
                da6 da6Var2 = xx6Var2.q;
                xx6.V(da6Var2);
                return da6Var2.S0(str3, str2, str);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                xx6 xx6Var3 = ul6Var.d;
                xx6Var3.W();
                da6 da6Var3 = xx6Var3.q;
                xx6.V(da6Var3);
                return da6Var3.W0(str3, str2, str);
            default:
                xx6 xx6Var4 = ul6Var.d;
                xx6Var4.W();
                da6 da6Var4 = xx6Var4.q;
                xx6.V(da6Var4);
                return da6Var4.W0(str3, str2, str);
        }
    }
}
