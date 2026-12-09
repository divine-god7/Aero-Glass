package defpackage;

import android.content.Context;
import android.net.Uri;
import java.time.ZonedDateTime;
import java.util.function.Consumer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ib extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib(Object obj, Object obj2, Object obj3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case 1:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 6:
                ((ib) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((ib) r((ne0) obj2, (m83) obj)).t(t45Var);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 9:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 10:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 11:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case w17.c /* 12 */:
                return ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                ((ib) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        Object obj3 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new ib((jb) this.t, (hb) obj3, (sy3) obj2, ne0Var, (byte) 0);
            case 1:
                ib ibVar = new ib((q72) obj3, (ZonedDateTime) obj2, ne0Var, (byte) 1);
                ibVar.t = obj;
                return ibVar;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new ib((u85) this.t, (w83) obj3, (w83) obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new ib((sy1) this.t, (xf2) obj3, (w83) obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new ib((jz1) this.t, (y02) obj3, (md5) obj2, ne0Var, (byte) 4);
            case 5:
                return new ib((String) this.t, (k5) obj3, (Uri) obj2, ne0Var, (byte) 5);
            case 6:
                ib ibVar2 = new ib((ku1) obj3, (gk2) obj2, ne0Var, (byte) 6);
                ibVar2.t = obj;
                return ibVar2;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ib ibVar3 = new ib((String) obj3, (String) obj2, ne0Var, (byte) 7);
                ibVar3.t = obj;
                return ibVar3;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ib ibVar4 = new ib((Context) obj3, (String) obj2, ne0Var, (byte) 8);
                ibVar4.t = obj;
                return ibVar4;
            case 9:
                ib ibVar5 = new ib((ct3) obj3, (cu4) obj2, ne0Var, (byte) 9);
                ibVar5.t = obj;
                return ibVar5;
            case 10:
                ib ibVar6 = new ib((qs1) obj3, (Consumer) obj2, ne0Var, (byte) 10);
                ibVar6.t = obj;
                return ibVar6;
            case 11:
                ib ibVar7 = new ib((Context) obj3, (z7) obj2, ne0Var, (byte) 11);
                ibVar7.t = obj;
                return ibVar7;
            case w17.c /* 12 */:
                return new ib((l14) this.t, (String) obj3, (bk) obj2, ne0Var, (byte) 12);
            default:
                return new ib((uk) this.t, (jk5) obj3, (w83) obj2, ne0Var, (byte) 13);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v11, types: [k24] */
    /* JADX WARN: Type inference failed for: r4v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r5v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ib.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
    }
}
