package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bw2 extends rq4 implements pg1 {
    public final /* synthetic */ float A;
    public final /* synthetic */ float B;
    public final /* synthetic */ pm3 C;
    public final /* synthetic */ ai0 D;
    public final /* synthetic */ w83 E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ re G;
    public final /* synthetic */ re H;
    public final /* synthetic */ w83 I;
    public final /* synthetic */ w83 J;
    public final /* synthetic */ w83 K;
    public boolean s;
    public final /* synthetic */ float t;
    public final /* synthetic */ re u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ float w;
    public final /* synthetic */ float x;
    public final /* synthetic */ lz2 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bw2(float f, re reVar, boolean z, float f2, float f3, lz2 lz2Var, String str, float f4, float f5, pm3 pm3Var, ai0 ai0Var, w83 w83Var, boolean z2, re reVar2, re reVar3, w83 w83Var2, w83 w83Var3, w83 w83Var4, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = f;
        this.u = reVar;
        this.v = z;
        this.w = f2;
        this.x = f3;
        this.y = lz2Var;
        this.z = str;
        this.A = f4;
        this.B = f5;
        this.C = pm3Var;
        this.D = ai0Var;
        this.E = w83Var;
        this.F = z2;
        this.G = reVar2;
        this.H = reVar3;
        this.I = w83Var2;
        this.J = w83Var3;
        this.K = w83Var4;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((bw2) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new bw2(this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        if (!z) {
            u42.R(obj);
            this.s = true;
            Object f = i47.f(this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.t, this);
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
