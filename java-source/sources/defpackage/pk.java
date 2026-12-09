package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pk extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public yv3 t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ int w;
    public final /* synthetic */ s32 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pk(int i, s32 s32Var, String str, Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = i;
        this.x = s32Var;
        this.y = str;
        this.z = obj;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        yv3 yv3Var = (yv3) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((pk) r(ne0Var, yv3Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.z;
        switch (b) {
            case u42.s /* 0 */:
                pk pkVar = new pk(this.w, this.x, this.y, (String) obj2, ne0Var, (byte) 0);
                pkVar.v = obj;
                return pkVar;
            default:
                pk pkVar2 = new pk(this.w, this.x, this.y, (bk) obj2, ne0Var, (byte) 1);
                pkVar2.v = obj;
                return pkVar2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.z;
        String str = this.y;
        s32 s32Var = this.x;
        int i = this.w;
        bi0 bi0Var = bi0.o;
        z8 z8Var = null;
        switch (b) {
            case u42.s /* 0 */:
                yv3 yv3Var = (yv3) this.v;
                boolean z = this.u;
                if (!z) {
                    u42.R(obj);
                    if (i > 0) {
                        this.v = null;
                        this.t = yv3Var;
                        this.u = true;
                        obj = s32Var.g(str, (String) obj2, i, this);
                        if (obj == bi0Var) {
                            break;
                        }
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    yv3Var = this.t;
                    u42.R(obj);
                }
                yv3Var.setValue(obj);
                break;
            default:
                yv3 yv3Var2 = (yv3) this.v;
                boolean z2 = this.u;
                if (!z2) {
                    u42.R(obj);
                    if (i > 0) {
                        this.v = null;
                        this.t = yv3Var2;
                        this.u = true;
                        obj = s32Var.c(str, (bk) obj2, i, this);
                        if (obj == bi0Var) {
                            break;
                        }
                    }
                    yv3Var2.setValue(z8Var);
                    break;
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    yv3Var2 = this.t;
                    u42.R(obj);
                }
                z8Var = (z8) obj;
                yv3Var2.setValue(z8Var);
        }
        return t45Var;
    }
}
