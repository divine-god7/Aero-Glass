package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class te0 {
    public final bg1 a;
    public final bg1 b;
    public final bg1 c;
    public final bg1 d;
    public final zf1 e;
    public final zf1 f;
    public final zf1 g;
    public final zf1 h;
    public final zf1 i;
    public final zf1 j;
    public final bg1 k;
    public final pg1 l;

    public /* synthetic */ te0(zf1 zf1Var, pg1 pg1Var, int i) {
        this(new mn((byte) 16), new mn((byte) 18), new mn((byte) 19), new mn((byte) 20), new f5((byte) 13), new f5((byte) 14), new f5((byte) 15), (i & 128) != 0 ? new f5((byte) 16) : zf1Var, new f5((byte) 11), new f5((byte) 12), new mn((byte) 17), (i & 2048) != 0 ? new se0((byte) 0) : pg1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof te0)) {
            return false;
        }
        te0 te0Var = (te0) obj;
        return x92.j(this.a, te0Var.a) && x92.j(this.b, te0Var.b) && x92.j(this.c, te0Var.c) && x92.j(this.d, te0Var.d) && x92.j(this.e, te0Var.e) && x92.j(this.f, te0Var.f) && x92.j(this.g, te0Var.g) && x92.j(this.h, te0Var.h) && x92.j(this.i, te0Var.i) && x92.j(this.j, te0Var.j) && x92.j(this.k, te0Var.k) && x92.j(this.l, te0Var.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ControlCenterActions(onControl=" + this.a + ", onControlSettings=" + this.b + ", onBrightness=" + this.c + ", onVolume=" + this.d + ", onPlayPause=" + this.e + ", onNext=" + this.f + ", onPrevious=" + this.g + ", onClose=" + this.h + ", onEdit=" + this.i + ", onPower=" + this.j + ", onPage=" + this.k + ", onHide=" + this.l + ")";
    }

    public te0(bg1 bg1Var, bg1 bg1Var2, bg1 bg1Var3, bg1 bg1Var4, zf1 zf1Var, zf1 zf1Var2, zf1 zf1Var3, zf1 zf1Var4, zf1 zf1Var5, zf1 zf1Var6, bg1 bg1Var5, pg1 pg1Var) {
        bg1Var.getClass();
        bg1Var2.getClass();
        bg1Var3.getClass();
        bg1Var4.getClass();
        zf1Var.getClass();
        zf1Var2.getClass();
        zf1Var3.getClass();
        zf1Var4.getClass();
        zf1Var5.getClass();
        zf1Var6.getClass();
        bg1Var5.getClass();
        pg1Var.getClass();
        this.a = bg1Var;
        this.b = bg1Var2;
        this.c = bg1Var3;
        this.d = bg1Var4;
        this.e = zf1Var;
        this.f = zf1Var2;
        this.g = zf1Var3;
        this.h = zf1Var4;
        this.i = zf1Var5;
        this.j = zf1Var6;
        this.k = bg1Var5;
        this.l = pg1Var;
    }
}
