package defpackage;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o9 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public Object u;
    public Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(bg1 bg1Var, kc5 kc5Var, List list, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 10;
        this.u = bg1Var;
        this.w = kc5Var;
        this.x = list;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((o9) r((ne0) obj2, (oa) obj)).t(t45Var);
                return bi0.o;
            case 1:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((o9) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((o9) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 6:
                return ((o9) r((ne0) obj2, (bg1) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((o9) r((ne0) obj2, (qg4) obj)).t(t45Var);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((o9) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 9:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 10:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 11:
                return ((o9) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case w17.c /* 12 */:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 13:
                return ((o9) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 14:
                return ((o9) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case ho4.e /* 15 */:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 16:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 17:
                return ((o9) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 18:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((o9) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        Object obj3 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                o9 o9Var = new o9((bg1) this.v, (p9) obj3, (pp2) obj2, ne0Var, (byte) 0);
                o9Var.u = obj;
                return o9Var;
            case 1:
                return new o9((o01) this.u, (i52) this.v, (qc1) obj3, (w83) obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new o9((ns3) this.u, (y4) this.v, (o50) obj3, (w83) obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                o9 o9Var2 = new o9(obj3, obj2, ne0Var, (byte) 3);
                o9Var2.u = obj;
                return o9Var2;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new o9((ob0) this.u, (ScrollCaptureSession) this.v, (Rect) obj3, (Consumer) obj2, ne0Var, (byte) 4);
            case 5:
                o9 o9Var3 = new o9(obj3, obj2, ne0Var, (byte) 5);
                o9Var3.u = obj;
                return o9Var3;
            case 6:
                o9 o9Var4 = new o9(obj3, obj2, ne0Var, (byte) 6);
                o9Var4.u = obj;
                return o9Var4;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                o9 o9Var5 = new o9((ha1) this.v, (kn4) obj3, this.x, ne0Var, (byte) 7);
                o9Var5.u = obj;
                return o9Var5;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                o9 o9Var6 = new o9(obj3, obj2, ne0Var, (byte) 8);
                o9Var6.u = obj;
                return o9Var6;
            case 9:
                return new o9((bg1) this.v, (w83) obj3, (w83) obj2, ne0Var, (byte) 9);
            case 10:
                return new o9((bg1) this.u, (kc5) obj3, (List) obj2, ne0Var);
            case 11:
                o9 o9Var7 = new o9(obj3, obj2, ne0Var, (byte) 11);
                o9Var7.u = obj;
                return o9Var7;
            case w17.c /* 12 */:
                return new o9((ef4) this.v, (if4) obj3, (w83) obj2, ne0Var, (byte) 12);
            case 13:
                o9 o9Var8 = new o9(obj3, obj2, ne0Var, (byte) 13);
                o9Var8.u = obj;
                return o9Var8;
            case 14:
                o9 o9Var9 = new o9(obj3, obj2, ne0Var, (byte) 14);
                o9Var9.u = obj;
                return o9Var9;
            case ho4.e /* 15 */:
                return new o9((dx4) this.u, (l40) this.v, (y4) obj3, (w83) obj2, ne0Var, (byte) 15);
            case 16:
                return new o9(obj3, obj2, ne0Var, (byte) 16);
            case 17:
                o9 o9Var10 = new o9(obj3, obj2, ne0Var, (byte) 17);
                o9Var10.u = obj;
                return o9Var10;
            case 18:
                return new o9((w83) this.v, (gc5) obj3, (p12) obj2, ne0Var, (byte) 18);
            default:
                return new o9((jk5) this.u, (p12) this.v, (fy4) obj3, (ld1) obj2, ne0Var, (byte) 19);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x01d1, code lost:
    
        if (r0 != null) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:248:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v4, types: [z8] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:209:0x040b -> B:193:0x040d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x0410 -> B:194:0x0413). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o9.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o9(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = obj;
        this.x = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o9(Object obj, Object obj2, Object obj3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
        this.x = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o9(Object obj, Object obj2, Object obj3, Object obj4, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.x = obj4;
    }
}
