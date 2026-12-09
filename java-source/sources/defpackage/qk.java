package defpackage;

import android.graphics.Bitmap;
import com.siddastic.launcher.pin.PinWidgetActivity;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qk extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public Object t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ int w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(int i, tl3 tl3Var, a05 a05Var, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 3;
        this.w = i;
        this.t = tl3Var;
        this.x = a05Var;
        this.y = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((qk) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case 1:
                return ((qk) r((ne0) obj2, (yv3) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((qk) r((ne0) obj2, (yv3) obj)).t(t45Var);
            default:
                return ((qk) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.y;
        Object obj3 = this.x;
        switch (b) {
            case u42.s /* 0 */:
                qk qkVar = new qk(this.w, (s32) obj3, (xg4) obj2, ne0Var);
                qkVar.v = obj;
                return qkVar;
            case 1:
                qk qkVar2 = new qk(obj3, obj2, this.w, ne0Var, (byte) 1);
                qkVar2.v = obj;
                return qkVar2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                qk qkVar3 = new qk(obj3, obj2, this.w, ne0Var, (byte) 2);
                qkVar3.v = obj;
                return qkVar3;
            default:
                qk qkVar4 = new qk(this.w, (tl3) this.t, (a05) obj3, (w83) obj2, ne0Var);
                qkVar4.v = obj;
                return qkVar4;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object l;
        Object Z;
        bk bkVar;
        Object obj2;
        Object obj3;
        Object f;
        byte b = this.s;
        int i = this.w;
        t45 t45Var = t45.a;
        Object obj4 = this.y;
        Object obj5 = this.x;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                yv3 yv3Var = (yv3) this.v;
                boolean z = this.u;
                if (!z) {
                    u42.R(obj);
                    if (i <= 0) {
                        return t45Var;
                    }
                    this.v = null;
                    this.t = yv3Var;
                    this.u = true;
                    l = ((s32) obj5).l((xg4) obj4, i, this);
                    if (l == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yv3Var = (yv3) this.t;
                    u42.R(obj);
                    l = obj;
                }
                yv3Var.setValue(l);
                return t45Var;
            case 1:
                yv3 yv3Var2 = (yv3) this.v;
                boolean z2 = this.u;
                if (!z2) {
                    u42.R(obj);
                    yd5 yd5Var = ((PinWidgetActivity) obj5).P;
                    if (yd5Var == null) {
                        x92.g0("gallery");
                        throw null;
                    }
                    fd5 fd5Var = ((ic5) obj4).a;
                    this.v = null;
                    this.t = yv3Var2;
                    this.u = true;
                    th0 th0Var = yd5Var.c;
                    int i2 = this.w;
                    Z = kp0.Z(th0Var, new wd5(yd5Var, fd5Var, i2, i2, null), this);
                    if (Z == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yv3Var2 = (yv3) this.t;
                    u42.R(obj);
                    Z = obj;
                }
                Bitmap bitmap = (Bitmap) Z;
                yv3Var2.setValue(bitmap != null ? new z8(bitmap) : null);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                yv3 yv3Var3 = (yv3) this.v;
                boolean z3 = this.u;
                if (!z3) {
                    u42.R(obj);
                    kd5 kd5Var = (kd5) obj5;
                    if (kd5Var != null) {
                        tg4 tg4Var = (tg4) ((vg4) obj4);
                        this.v = null;
                        this.t = yv3Var3;
                        this.u = true;
                        jk5 jk5Var = kd5Var.a;
                        tg4Var.getClass();
                        nh nhVar = (nh) jk5Var.q.o.getValue();
                        if (nhVar != null) {
                            Iterator it = nhVar.b.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    obj3 = it.next();
                                    if (x92.j(((bk) obj3).a, new uk(tg4Var.c, tg4Var.a, tg4Var.b))) {
                                    }
                                } else {
                                    obj3 = null;
                                }
                            }
                            bkVar = (bk) obj3;
                        } else {
                            bkVar = null;
                        }
                        if (bkVar != null) {
                            obj2 = jk5Var.e.m(bkVar, i, this);
                            if (obj2 != bi0Var) {
                                obj2 = (z8) obj2;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 == bi0Var) {
                            return bi0Var;
                        }
                    }
                    yv3Var3.setValue(r9);
                    return t45Var;
                }
                if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yv3Var3 = (yv3) this.t;
                u42.R(obj);
                obj2 = obj;
                r9 = (z8) obj2;
                yv3Var3.setValue(r9);
                return t45Var;
            default:
                ai0 ai0Var = (ai0) this.v;
                boolean z4 = this.u;
                if (z4) {
                    if (z4) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                if (i <= 0) {
                    return t45Var;
                }
                kp0.M(ai0Var, null, new bi5((a05) obj5, null, (byte) 0), 3);
                tl3 tl3Var = (tl3) this.t;
                lm4 lm4Var = li5.a;
                int intValue = ((Number) ((w83) obj4).getValue()).intValue();
                this.v = null;
                this.u = true;
                f = tl3Var.f(intValue, or4.c0(0.0f, 0.0f, null, 7), this);
                return f == bi0Var ? bi0Var : t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk(int i, s32 s32Var, xg4 xg4Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.w = i;
        this.x = s32Var;
        this.y = xg4Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qk(Object obj, Object obj2, int i, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.x = obj;
        this.y = obj2;
        this.w = i;
    }
}
