package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kf5 extends jf5 {
    @Override // defpackage.jf5, defpackage.tn4
    public final boolean d() {
        int systemBarsAppearance;
        systemBarsAppearance = this.a.getSystemBarsAppearance();
        return (systemBarsAppearance & 8) != 0;
    }

    @Override // defpackage.jf5, defpackage.tn4
    public final void g(boolean z) {
        this.a.setSystemBarsAppearance(z ? 16 : 0, 16);
    }

    @Override // defpackage.jf5, defpackage.tn4
    public final void h(boolean z) {
        this.a.setSystemBarsAppearance(z ? 8 : 0, 8);
    }

    @Override // defpackage.jf5, defpackage.tn4
    public final void i() {
        this.a.setSystemBarsBehavior(2);
    }
}
