package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yz4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ a05 p;

    public /* synthetic */ yz4(a05 a05Var, byte b) {
        this.o = b;
        this.p = a05Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        a05 a05Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float floatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                a05Var.o.i(floatValue);
                break;
            default:
                float floatValue2 = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                a05Var.a(floatValue2);
                break;
        }
        return t45Var;
    }
}
