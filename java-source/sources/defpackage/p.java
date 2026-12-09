package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class p extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public Object u;
    public Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(sg3 sg3Var, pb5 pb5Var, boolean z, ve1 ve1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 23;
        this.u = sg3Var;
        this.v = pb5Var;
        this.t = z;
        this.w = ve1Var;
    }

    private final Object v(Object obj) {
        ez3 ez3Var;
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            ez3 ez3Var2 = (ez3) this.v;
            kt3 kt3Var = (kt3) this.w;
            this.u = ez3Var2;
            this.t = true;
            Object a = kt3Var.a(this);
            bi0 bi0Var = bi0.o;
            if (a == bi0Var) {
                return bi0Var;
            }
            obj = a;
            ez3Var = ez3Var2;
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ez3Var = (ez3) this.u;
            u42.R(obj);
        }
        ez3Var.o = obj;
        return t45.a;
    }

    private final Object w(Object obj) {
        yv3 yv3Var = (yv3) this.v;
        boolean z = this.t;
        ne0 ne0Var = null;
        if (!z) {
            u42.R(obj);
            lq0 lq0Var = vw0.a;
            bq0 bq0Var = bq0.q;
            j8 j8Var = new j8((q72) this.w, ne0Var, (byte) 14);
            this.v = null;
            this.u = yv3Var;
            this.t = true;
            obj = kp0.Z(bq0Var, j8Var, this);
            bi0 bi0Var = bi0.o;
            if (obj == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yv3Var = (yv3) this.u;
            u42.R(obj);
        }
        yv3Var.setValue(obj);
        return t45.a;
    }

    private final Object x(Object obj) {
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            v84 v84Var = (v84) this.u;
            o9 o9Var = (o9) this.v;
            ow1 ow1Var = new ow1(v84Var, (x84) this.w, (byte) 29);
            this.t = true;
            Object f = o9Var.f(ow1Var, this);
            bi0 bi0Var = bi0.o;
            if (f == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }

    private final Object y(Object obj) {
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            a84 a84Var = (a84) this.u;
            x84 x84Var = (x84) this.v;
            x84Var.k = a84Var;
            pg1 pg1Var = (pg1) this.w;
            v84 v84Var = x84Var.l;
            this.t = true;
            Object f = pg1Var.f(v84Var, this);
            bi0 bi0Var = bi0.o;
            if (f == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }

    private final Object z(Object obj) {
        boolean z = this.t;
        if (!z) {
            u42.R(obj);
            ai0 ai0Var = (ai0) this.u;
            po0 W = o35.W(new pa4((hn4) this.v, (byte) 1));
            m10 m10Var = new m10((re) this.w, ai0Var, (byte) 9);
            this.t = true;
            Object b = W.b(m10Var, this);
            bi0 bi0Var = bi0.o;
            if (b == bi0Var) {
                return bi0Var;
            }
        } else {
            if (!z) {
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u42.R(obj);
        }
        return t45.a;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                return ((p) r((ne0) obj2, (zv3) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((p) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((p) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 5:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 6:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 9:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 10:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 11:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case w17.c /* 12 */:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 13:
                return ((p) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 14:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case ho4.e /* 15 */:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 16:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 17:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 18:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 19:
                ((p) r((ne0) obj2, (w83) obj)).t(t45Var);
                return bi0.o;
            case 20:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 21:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 22:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 23:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 24:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 25:
                return ((p) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 26:
                return ((p) r((ne0) obj2, (v84) obj)).t(t45Var);
            case 27:
                return ((p) r((ne0) obj2, (a84) obj)).t(t45Var);
            case 28:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((p) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 0);
            case 1:
                p pVar = new p((c23) this.v, (BluetoothAdapter) obj2, ne0Var, (byte) 1);
                pVar.u = obj;
                return pVar;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                p pVar2 = new p((a25) this.v, (w83) obj2, ne0Var, (byte) 2);
                pVar2.u = obj;
                return pVar2;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                p pVar3 = new p(obj2, ne0Var, (byte) 4);
                pVar3.v = obj;
                return pVar3;
            case 5:
                return new p(obj2, ne0Var, (byte) 5);
            case 6:
                p pVar4 = new p((ep0) this.v, (pg1) obj2, ne0Var, (byte) 6);
                pVar4.u = obj;
                return pVar4;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 8);
            case 9:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 9);
            case 10:
                p pVar5 = new p((ct3) this.v, (dn1) obj2, ne0Var, (byte) 10);
                pVar5.u = obj;
                return pVar5;
            case 11:
                p pVar6 = new p((u73) this.v, (dn1) obj2, ne0Var, (byte) 11);
                pVar6.u = obj;
                return pVar6;
            case w17.c /* 12 */:
                return new p((u73) this.u, (w83) obj2, ne0Var);
            case 13:
                p pVar7 = new p(obj2, ne0Var, (byte) 13);
                pVar7.v = obj;
                return pVar7;
            case 14:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 14);
            case ho4.e /* 15 */:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 15);
            case 16:
                return new p(obj2, ne0Var, (byte) 16);
            case 17:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 17);
            case 18:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 18);
            case 19:
                p pVar8 = new p((Context) this.v, (Boolean) obj2, ne0Var, (byte) 19);
                pVar8.u = obj;
                return pVar8;
            case 20:
                return new p((u7) this.v, (Bitmap) obj2, ne0Var, (byte) 20);
            case 21:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 21);
            case 22:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 22);
            case 23:
                return new p((sg3) this.u, (pb5) this.v, this.t, (ve1) obj2, ne0Var);
            case 24:
                return new p((ez3) this.v, (kt3) obj2, ne0Var, (byte) 24);
            case 25:
                p pVar9 = new p(obj2, ne0Var, (byte) 25);
                pVar9.v = obj;
                return pVar9;
            case 26:
                p pVar10 = new p((o9) this.v, (x84) obj2, ne0Var, (byte) 26);
                pVar10.u = obj;
                return pVar10;
            case 27:
                p pVar11 = new p((x84) this.v, (pg1) obj2, ne0Var, (byte) 27);
                pVar11.u = obj;
                return pVar11;
            case 28:
                p pVar12 = new p((hn4) this.v, (re) obj2, ne0Var, (byte) 28);
                pVar12.u = obj;
                return pVar12;
            default:
                return new p(this.u, this.v, obj2, ne0Var, (byte) 29);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:478:0x099e, code lost:
    
        if (r1 == r4) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003d, code lost:
    
        if (((java.lang.Boolean) r1).booleanValue() == true) goto L18;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0566  */
    /* JADX WARN: Type inference failed for: r0v61, types: [bg1] */
    /* JADX WARN: Type inference failed for: r1v37, types: [java.lang.Boolean, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v65, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v73, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v97 */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r20v8, types: [java.lang.Throwable, ne0] */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v122 */
    /* JADX WARN: Type inference failed for: r2v41, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v42, types: [az3] */
    /* JADX WARN: Type inference failed for: r2v47 */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 2830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(u73 u73Var, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 12;
        this.u = u73Var;
        this.w = w83Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(Object obj, Object obj2, Object obj3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }
}
