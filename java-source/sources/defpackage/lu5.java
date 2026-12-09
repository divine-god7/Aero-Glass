package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lu5 implements ec3 {
    public static final /* synthetic */ lu5 b = new lu5(0);
    public static final /* synthetic */ lu5 c = new lu5(1);
    public static final /* synthetic */ lu5 d = new lu5(2);
    public static final /* synthetic */ lu5 e = new lu5(3);
    public final /* synthetic */ byte a;

    public /* synthetic */ lu5(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case u42.s /* 0 */:
                Map.Entry entry = (Map.Entry) obj;
                fc3 fc3Var = (fc3) obj2;
                fc3Var.a(gv5.f, entry.getKey());
                fc3Var.a(gv5.g, entry.getValue());
                return;
            case 1:
                throw new c41("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Map.Entry entry2 = (Map.Entry) obj;
                fc3 fc3Var2 = (fc3) obj2;
                fc3Var2.a(z06.f, entry2.getKey());
                fc3Var2.a(z06.g, entry2.getValue());
                return;
            default:
                throw new c41("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
