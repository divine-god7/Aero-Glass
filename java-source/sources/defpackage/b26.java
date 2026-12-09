package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class b26 {
    public static final void a(List list, si1 si1Var, g53 g53Var, ih1 ih1Var, int i) {
        ih1Var.e0(-757410634);
        int i2 = i | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.f(g53Var) ? 256 : 128);
        byte b = 0;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            ux5.a(th4.d(g53Var, 1.0f), null, d7.I(-642658676, new tt0(list, zi6.a(ih1Var), iw4.a(uo.f, 0L, 0L, qe1.u, null, 0L, null, 0L, null, 0, 16777211), v70.J0(list, new cd1((byte) 21)), d7.I(87126131, new qi1(si1Var, b), ih1Var)), ih1Var), ih1Var, 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kl((byte) 15, i, list, si1Var, g53Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(java.lang.String r16, java.util.List r17, defpackage.si1 r18, defpackage.zf1 r19, defpackage.g53 r20, java.lang.String r21, defpackage.yf r22, defpackage.ih1 r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b26.b(java.lang.String, java.util.List, si1, zf1, g53, java.lang.String, yf, ih1, int, int):void");
    }

    public static float c(float f, float f2) {
        float sin = ((float) Math.sin((f2 * 311.7f) + (f * 127.1f))) * 43758.547f;
        return sin - ((float) Math.floor(sin));
    }
}
