package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cw2 extends rq4 implements pg1 {
    public final /* synthetic */ float A;
    public final /* synthetic */ pm3 B;
    public final /* synthetic */ ai0 C;
    public final /* synthetic */ w83 D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ re F;
    public final /* synthetic */ re G;
    public final /* synthetic */ w83 H;
    public final /* synthetic */ w83 I;
    public final /* synthetic */ w83 J;
    public boolean s;
    public final /* synthetic */ re t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ float v;
    public final /* synthetic */ float w;
    public final /* synthetic */ lz2 x;
    public final /* synthetic */ String y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw2(re reVar, boolean z, float f, float f2, lz2 lz2Var, String str, float f3, float f4, pm3 pm3Var, ai0 ai0Var, w83 w83Var, boolean z2, re reVar2, re reVar3, w83 w83Var2, w83 w83Var3, w83 w83Var4, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = reVar;
        this.u = z;
        this.v = f;
        this.w = f2;
        this.x = lz2Var;
        this.y = str;
        this.z = f3;
        this.A = f4;
        this.B = pm3Var;
        this.C = ai0Var;
        this.D = w83Var;
        this.E = z2;
        this.F = reVar2;
        this.G = reVar3;
        this.H = w83Var2;
        this.I = w83Var3;
        this.J = w83Var4;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((cw2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new cw2(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            this.s = true;
            Object f = i47.f(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, 0.0f, this);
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
}
