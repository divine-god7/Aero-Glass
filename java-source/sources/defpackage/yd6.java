package defpackage;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yd6 extends e86 {
    public final String A;
    public int B;
    public String C;
    public String D;
    public long E;
    public String F;
    public String q;
    public String r;
    public int s;
    public String t;
    public String u;
    public long v;
    public final long w;
    public final long x;
    public List y;
    public String z;

    public yd6(ui6 ui6Var, long j, long j2, String str) {
        super(ui6Var);
        this.E = 0L;
        this.F = null;
        this.w = j;
        this.x = j2;
        this.A = str;
    }

    @Override // defpackage.e86
    public final boolean U() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0280 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010f  */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.k57 V(java.lang.String r52) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd6.V(java.lang.String):k57");
    }

    public final void W() {
        String format;
        G();
        ui6 ui6Var = (ui6) this.o;
        zg6 zg6Var = ui6Var.s;
        gf6 gf6Var = ui6Var.t;
        ui6.k(zg6Var);
        if (zg6Var.Y().i(z86.q)) {
            byte[] bArr = new byte[16];
            vy6 vy6Var = ui6Var.w;
            ui6.k(vy6Var);
            vy6Var.V0().nextBytes(bArr);
            format = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            ui6.m(gf6Var);
            gf6Var.A.a("Analytics Storage consent is not granted");
            format = null;
        }
        ui6.m(gf6Var);
        gf6Var.A.a("Resetting session stitching token to ".concat(format == null ? "null" : "not null"));
        this.D = format;
        ui6Var.y.getClass();
        this.E = System.currentTimeMillis();
    }

    public final String X() {
        S();
        o35.t(this.q);
        return this.q;
    }

    public final String Y() {
        G();
        S();
        o35.t(this.C);
        return this.C;
    }
}
