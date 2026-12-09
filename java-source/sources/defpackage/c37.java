package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class c37 implements iq {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c37(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.iq
    public final bt2 apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                au6 au6Var = (au6) obj2;
                rn5 rn5Var = new rn5((Object) au6Var, obj, (byte) 4);
                u53 a = ((ow6) au6Var.p).a();
                k35 k35Var = new k35(rn5Var);
                a.execute(k35Var);
                return k35Var;
            default:
                return ny6.b((bt2) ((u57) obj2).d.get());
        }
    }
}
