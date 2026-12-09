package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ci6 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public ci6(ul6 ul6Var, ey5 ey5Var, String str) {
        this.a = (byte) 1;
        this.b = ul6Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new rn6(((ki6) obj).z);
            case 1:
                xx6 xx6Var = ((ul6) obj).d;
                xx6Var.W();
                zf6 zf6Var = xx6Var.v;
                xx6.V(zf6Var);
                zf6Var.G();
                throw new IllegalStateException("Unexpected call on client side");
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return nq2.c.a(((bu6) obj).g);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return nq2.c.a(((y47) obj).a);
            default:
                return nq2.c.a(((w57) obj).g);
        }
    }

    public /* synthetic */ ci6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
