package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lu2 {
    public final float a;
    public final boolean b;
    public final zf1 c;
    public final bg1 d;
    public final zf1 e;
    public final bg1 f;
    public final bg1 g;
    public final bg1 h;
    public final pg1 i;

    public lu2(float f, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, bg1 bg1Var2, bg1 bg1Var3, bg1 bg1Var4, ab0 ab0Var, int i) {
        byte b = 0;
        byte b2 = 1;
        boolean z = (i & 2) == 0;
        zf1Var = (i & 4) != 0 ? new zw1((byte) 9) : zf1Var;
        bg1Var = (i & 8) != 0 ? new ku2(b) : bg1Var;
        zf1Var2 = (i & 16) != 0 ? new zw1((byte) 10) : zf1Var2;
        bg1Var2 = (i & 32) != 0 ? new ku2(b2) : bg1Var2;
        bg1Var3 = (i & 64) != 0 ? new ku2((byte) 2) : bg1Var3;
        bg1Var4 = (i & 128) != 0 ? new ku2((byte) 3) : bg1Var4;
        ab0Var = (i & 256) != 0 ? null : ab0Var;
        zf1Var.getClass();
        bg1Var.getClass();
        zf1Var2.getClass();
        bg1Var2.getClass();
        bg1Var3.getClass();
        bg1Var4.getClass();
        this.a = f;
        this.b = z;
        this.c = zf1Var;
        this.d = bg1Var;
        this.e = zf1Var2;
        this.f = bg1Var2;
        this.g = bg1Var3;
        this.h = bg1Var4;
        this.i = ab0Var;
    }
}
