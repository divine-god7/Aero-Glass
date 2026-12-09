package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l41 extends td2 implements zf1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l41(Object obj, byte b) {
        super(0);
        this.p = b;
        this.q = obj;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.p;
        boolean z = false;
        Object obj = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return (dg4) obj;
            case 1:
                dg4 dg4Var = (dg4) obj;
                tm3 tm3Var = dg4Var.b;
                Boolean bool = Boolean.FALSE;
                tm3Var.setValue(bool);
                dg4Var.g(false);
                fi fiVar = dg4Var.c;
                ((tm3) fiVar.b).setValue(bool);
                ((tm3) fiVar.d).setValue(bool);
                ((tm3) fiVar.f).setValue(bool);
                ((tm3) fiVar.a).setValue(bool);
                dg4Var.e = b80.k;
                dg4Var.f = 1.0f;
                dg4Var.g = 1.0f;
                b75 b75Var = dg4Var.j;
                if (b75Var != null) {
                    do0[] do0VarArr = b75Var.d;
                    aq.s0(0, do0VarArr.length, null, do0VarArr);
                    b75Var.e = 0;
                }
                dg4Var.h = o15.b;
                dg4Var.i = 0L;
                return t45.a;
            default:
                a25 a25Var = (a25) obj;
                Object c = a25Var.c();
                d41 d41Var = d41.q;
                if (c == d41Var && a25Var.d.getValue() == d41Var) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}
