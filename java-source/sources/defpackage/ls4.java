package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ls4 {
    public j61[] a;
    public boolean b;
    public short c;
    public Object d;

    public static ls4 b() {
        ls4 ls4Var = new ls4();
        ls4Var.b = true;
        ls4Var.c = (short) 0;
        return ls4Var;
    }

    public ls4 a() {
        o35.m("execute parameter required", ((k04) this.d) != null);
        j61[] j61VarArr = this.a;
        boolean z = this.b;
        short s = this.c;
        ls4 ls4Var = new ls4();
        ls4Var.d = this;
        ls4Var.a = j61VarArr;
        boolean z2 = false;
        if (j61VarArr != null && z) {
            z2 = true;
        }
        ls4Var.b = z2;
        ls4Var.c = s;
        return ls4Var;
    }
}
