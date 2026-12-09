package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dw2 implements PointerInputEventHandler {
    public final /* synthetic */ re a;
    public final /* synthetic */ lz2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ w83 d;
    public final /* synthetic */ ai0 e;
    public final /* synthetic */ w83 f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ float h;
    public final /* synthetic */ float i;
    public final /* synthetic */ float j;
    public final /* synthetic */ float k;
    public final /* synthetic */ pm3 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ re n;
    public final /* synthetic */ re o;
    public final /* synthetic */ w83 p;
    public final /* synthetic */ w83 q;
    public final /* synthetic */ w83 r;
    public final /* synthetic */ vu1 s;

    public dw2(re reVar, lz2 lz2Var, String str, w83 w83Var, ai0 ai0Var, w83 w83Var2, boolean z, float f, float f2, float f3, float f4, pm3 pm3Var, boolean z2, re reVar2, re reVar3, w83 w83Var3, w83 w83Var4, w83 w83Var5, vu1 vu1Var) {
        this.a = reVar;
        this.b = lz2Var;
        this.c = str;
        this.d = w83Var;
        this.e = ai0Var;
        this.f = w83Var2;
        this.g = z;
        this.h = f;
        this.i = f2;
        this.j = f3;
        this.k = f4;
        this.l = pm3Var;
        this.m = z2;
        this.n = reVar2;
        this.o = reVar3;
        this.p = w83Var3;
        this.q = w83Var4;
        this.r = w83Var5;
        this.s = vu1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(ct3 ct3Var, ne0 ne0Var) {
        bz3 bz3Var = new bz3();
        az3 az3Var = new az3();
        final re reVar = this.a;
        final lz2 lz2Var = this.b;
        final String str = this.c;
        final w83 w83Var = this.d;
        li1 li1Var = new li1(bz3Var, reVar, az3Var, ct3Var, lz2Var, str, w83Var, (byte) 1);
        final ai0 ai0Var = this.e;
        final w83 w83Var2 = this.f;
        final boolean z = this.g;
        final float f = this.h;
        final float f2 = this.i;
        final float f3 = this.j;
        final float f4 = this.k;
        final pm3 pm3Var = this.l;
        final boolean z2 = this.m;
        final re reVar2 = this.n;
        final re reVar3 = this.o;
        final w83 w83Var3 = this.p;
        final w83 w83Var4 = this.q;
        final w83 w83Var5 = this.r;
        Object b = r47.b(ct3Var, li3.p, li1Var, new bg1() { // from class: zv2
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                float floatValue = ((Float) obj).floatValue();
                w83Var.setValue(Boolean.FALSE);
                w83 w83Var6 = w83Var2;
                if (!i47.d(w83Var6)) {
                    re reVar4 = reVar;
                    boolean z3 = z;
                    float f5 = f;
                    float f6 = f2;
                    lz2 lz2Var2 = lz2Var;
                    String str2 = str;
                    float f7 = f3;
                    float f8 = f4;
                    pm3 pm3Var2 = pm3Var;
                    ai0 ai0Var2 = ai0.this;
                    kp0.M(ai0Var2, null, new bw2(floatValue, reVar4, z3, f5, f6, lz2Var2, str2, f7, f8, pm3Var2, ai0Var2, w83Var6, z2, reVar2, reVar3, w83Var3, w83Var4, w83Var5, null), 3);
                }
                return t45.a;
            }
        }, new zf1() { // from class: aw2
            @Override // defpackage.zf1
            public final Object a() {
                w83Var.setValue(Boolean.FALSE);
                w83 w83Var6 = w83Var2;
                if (!i47.d(w83Var6)) {
                    re reVar4 = reVar;
                    boolean z3 = z;
                    float f5 = f;
                    float f6 = f2;
                    lz2 lz2Var2 = lz2Var;
                    String str2 = str;
                    float f7 = f3;
                    float f8 = f4;
                    pm3 pm3Var2 = pm3Var;
                    ai0 ai0Var2 = ai0.this;
                    kp0.M(ai0Var2, null, new cw2(reVar4, z3, f5, f6, lz2Var2, str2, f7, f8, pm3Var2, ai0Var2, w83Var6, z2, reVar2, reVar3, w83Var3, w83Var4, w83Var5, null), 3);
                }
                return t45.a;
            }
        }, new gk1(ct3Var, bz3Var, z, reVar, az3Var, this.s, ai0Var, w83Var2), ne0Var);
        return b == bi0.o ? b : t45.a;
    }
}
