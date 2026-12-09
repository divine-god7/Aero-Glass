package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class dp extends rq4 implements qg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dp(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.s;
        t45 t45Var = t45.a;
        byte b2 = 3;
        switch (b) {
            case u42.s /* 0 */:
                dp dpVar = new dp(b2, (ne0) obj3, (byte) 0);
                dpVar.t = (nh) obj;
                dpVar.u = (Map) obj2;
                return dpVar.t(t45Var);
            case 1:
                dp dpVar2 = new dp(b2, (ne0) obj3, (byte) 1);
                dpVar2.t = (List) obj;
                dpVar2.u = (List) obj2;
                return dpVar2.t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                dp dpVar3 = new dp(b2, (ne0) obj3, (byte) 2);
                dpVar3.t = (jg4) obj;
                dpVar3.u = (m83) obj2;
                return dpVar3.t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                dp dpVar4 = new dp(b2, (ne0) obj3, b2);
                dpVar4.t = (vj5) obj;
                dpVar4.u = (ug3) obj2;
                return dpVar4.t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                dp dpVar5 = new dp(b2, (ne0) obj3, (byte) 4);
                dpVar5.t = (jz1) obj;
                dpVar5.u = (Set) obj2;
                return dpVar5.t(t45Var);
            default:
                dp dpVar6 = new dp(b2, (ne0) obj3, (byte) 5);
                dpVar6.t = (j12) obj;
                dpVar6.u = (Map) obj2;
                return dpVar6.t(t45Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x027b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024b A[SYNTHETIC] */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dp.t(java.lang.Object):java.lang.Object");
    }
}
