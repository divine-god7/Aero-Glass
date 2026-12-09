package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ye extends td2 implements bg1 {
    public final /* synthetic */ byte p;
    public final /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye(Object obj, byte b) {
        super(1);
        this.p = b;
        this.q = obj;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.p;
        t45 t45Var = t45.a;
        Object obj2 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.valueOf(x92.j(obj, obj2));
            case 1:
                zq3 zq3Var = (zq3) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zq3.i(zq3Var, (ar3) arrayList.get(i), 0, 0);
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                kg kgVar = (kg) obj;
                float f = kgVar.b;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                if (f > 1.0f) {
                    f = 1.0f;
                }
                float f2 = kgVar.c;
                if (f2 < -0.5f) {
                    f2 = -0.5f;
                }
                if (f2 > 0.5f) {
                    f2 = 0.5f;
                }
                float f3 = kgVar.d;
                float f4 = f3 >= -0.5f ? f3 : -0.5f;
                float f5 = f4 <= 0.5f ? f4 : 0.5f;
                float f6 = kgVar.a;
                float f7 = f6 >= 0.0f ? f6 : 0.0f;
                return new b80(b80.a(x92.a(f, f2, f5, f7 <= 1.0f ? f7 : 1.0f, s80.x), (q80) obj2));
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return obj == ((h83) obj2) ? "(this)" : String.valueOf(obj);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return obj == ((i83) obj2) ? "(this)" : String.valueOf(obj);
            case 5:
                ((x30) obj2).h(obj);
                return t45Var;
            default:
                return obj == ((r83) obj2) ? "(this)" : String.valueOf(obj);
        }
    }
}
