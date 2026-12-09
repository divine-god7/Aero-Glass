package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j65 extends c65 {
    public final eu1 b;
    public String c;
    public boolean d;
    public final e01 e;
    public zf1 f;
    public final tm3 g;
    public jy h;
    public final tm3 i;
    public long j;
    public float k;
    public float l;
    public final i65 m;

    public j65(eu1 eu1Var) {
        this.b = eu1Var;
        eu1Var.i = new i65(this, (byte) 0);
        this.c = "";
        this.d = true;
        this.e = new e01();
        this.f = new ut2((byte) 22);
        this.g = ux5.x(null);
        this.i = ux5.x(new rh4(0L));
        this.j = 9205357640488583168L;
        this.k = 1.0f;
        this.l = 1.0f;
        this.m = new i65(this, (byte) 1);
    }

    @Override // defpackage.c65
    public final void a(h01 h01Var) {
        e(h01Var, 1.0f, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r3 != (r8 == null ? r8.a() : 0)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x010d, code lost:
    
        if (r9.d == r3) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(defpackage.h01 r39, float r40, defpackage.d80 r41) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j65.e(h01, float, d80):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.c);
        sb.append("\n\tviewportWidth: ");
        tm3 tm3Var = this.i;
        sb.append(Float.intBitsToFloat((int) (((rh4) tm3Var.getValue()).a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((rh4) tm3Var.getValue()).a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
