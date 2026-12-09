package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pa4 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ hn4 p;

    public /* synthetic */ pa4(hn4 hn4Var, byte b) {
        this.o = b;
        this.p = hn4Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        hn4 hn4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                qc3 qc3Var = (qc3) hn4Var.getValue();
                long j = qc3Var.a;
                break;
            case 1:
                ig igVar = qa4.a;
                qc3 qc3Var2 = (qc3) hn4Var.getValue();
                long j2 = qc3Var2.a;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                break;
            default:
                og3 og3Var = (og3) hn4Var.getValue();
                if (og3Var != null) {
                    break;
                }
                break;
        }
        return Float.valueOf(((Number) hn4Var.getValue()).floatValue());
    }
}
