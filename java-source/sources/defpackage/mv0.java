package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class mv0 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ mv0(ov0 ov0Var, y82 y82Var, d83 d83Var, int i) {
        this.q = ov0Var;
        this.r = y82Var;
        this.s = d83Var;
        this.p = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj2 = this.s;
        int i = this.p;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                y82 y82Var = (y82) obj3;
                d83 d83Var = (d83) obj2;
                if (obj == ((ov0) obj4)) {
                    kp.w("A derived state calculation cannot read itself");
                    return null;
                }
                if (!(obj instanceof qn4)) {
                    return t45Var;
                }
                int i2 = y82Var.a - i;
                int d = d83Var.d(obj);
                d83Var.h(Math.min(i2, d >= 0 ? d83Var.c[d] : Integer.MAX_VALUE), obj);
                return t45Var;
            default:
                ar3[] ar3VarArr = (ar3[]) obj4;
                u44 u44Var = (u44) obj3;
                int[] iArr = (int[]) obj2;
                zq3 zq3Var = (zq3) obj;
                int length = ar3VarArr.length;
                int i3 = 0;
                int i4 = 0;
                while (i3 < length) {
                    ar3 ar3Var = ar3VarArr[i3];
                    ar3Var.getClass();
                    ar3Var.k();
                    zq3.i(zq3Var, ar3Var, iArr[i4], u44Var.b.a(ar3Var.p, i));
                    i3++;
                    i4++;
                }
                return t45Var;
        }
    }

    public /* synthetic */ mv0(ar3[] ar3VarArr, u44 u44Var, int i, int[] iArr) {
        this.q = ar3VarArr;
        this.r = u44Var;
        this.p = i;
        this.s = iArr;
    }
}
