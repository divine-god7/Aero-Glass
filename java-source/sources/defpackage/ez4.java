package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ez4 {
    static {
        x41 x41Var = os0.c0;
        ArrayList arrayList = new ArrayList(w70.s(x41Var, 10));
        i0 i0Var = new i0(x41Var);
        while (i0Var.hasNext()) {
            arrayList.add(c((os0) i0Var.next()).a);
        }
        v70.q0(v70.G0(arrayList, eu0.u));
    }

    public static final void a(fu0 fu0Var, os0 os0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(1915818953);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(fu0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.d(os0Var.ordinal()) ? 32 : 16;
        }
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            switch (os0Var.ordinal()) {
                case u42.s /* 0 */:
                    ih1Var.d0(-1438953291);
                    ns0.j(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 1:
                    ih1Var.d0(-1438951753);
                    ns0.g(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    ih1Var.d0(-1438950219);
                    ns0.h(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    ih1Var.d0(-1438948714);
                    ns0.q(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    ih1Var.d0(-1438947049);
                    ns0.p(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 5:
                    ih1Var.d0(-1438945319);
                    ns0.n(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 6:
                    ih1Var.d0(-1438943105);
                    ns0.m(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    ih1Var.d0(-1438940769);
                    ns0.o(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    ih1Var.d0(-1438939052);
                    ns0.f(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 9:
                    ih1Var.d0(-1438937840);
                    ns0.l(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 10:
                    ih1Var.d0(-1438936522);
                    ns0.e(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 11:
                    ih1Var.d0(-1438935018);
                    ns0.s(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case w17.c /* 12 */:
                    ih1Var.d0(-1438933481);
                    ns0.k(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 13:
                    ih1Var.d0(-1438931783);
                    ns0.b(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 14:
                    ih1Var.d0(-1438930154);
                    ns0.i(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case ho4.e /* 15 */:
                    ih1Var.d0(-1438928650);
                    eu0.u(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 16:
                    ih1Var.d0(-1438927113);
                    eu0.A(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 17:
                    ih1Var.d0(-1438925380);
                    eu0.y(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 18:
                    ih1Var.d0(-1438923657);
                    eu0.z(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 19:
                    ih1Var.d0(-1438922151);
                    eu0.s(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 20:
                    ih1Var.d0(-1438920356);
                    eu0.r(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 21:
                    ih1Var.d0(-1438918633);
                    eu0.q(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 22:
                    ih1Var.d0(-1438917131);
                    eu0.p(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 23:
                    ih1Var.d0(-1438915658);
                    eu0.e(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 24:
                    ih1Var.d0(-1438914347);
                    eu0.n(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 25:
                    ih1Var.d0(-1438912804);
                    eu0.c(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 26:
                    ih1Var.d0(-1438910884);
                    eu0.d(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 27:
                    ih1Var.d0(-1438909062);
                    eu0.t(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 28:
                    ih1Var.d0(-1438907627);
                    eu0.C(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 29:
                    ih1Var.d0(-1438906281);
                    eu0.b(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 30:
                    ih1Var.d0(-1438904906);
                    eu0.E(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 31:
                    ih1Var.d0(-1438903435);
                    eu0.m(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 32:
                    ih1Var.d0(-1438902024);
                    eu0.l(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 33:
                    ih1Var.d0(-1438900326);
                    eu0.D(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 34:
                    ih1Var.d0(-1438898924);
                    eu0.j(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 35:
                    ih1Var.d0(-1438897741);
                    eu0.f(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 36:
                    ih1Var.d0(-1438896462);
                    eu0.k(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 37:
                    ih1Var.d0(-1438895341);
                    eu0.g(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 38:
                    ih1Var.d0(-1438893897);
                    eu0.o(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                case 39:
                    ih1Var.d0(-1438892489);
                    eu0.v(fu0Var, ih1Var, i2 & 14);
                    ih1Var.q(false);
                    break;
                default:
                    throw ge.e(-1438952840, ih1Var, false);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new tg(fu0Var, os0Var, i, (byte) 12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(defpackage.os0 r18, defpackage.g53 r19, boolean r20, defpackage.ih1 r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ez4.b(os0, g53, boolean, ih1, int, int):void");
    }

    public static final gu0 c(os0 os0Var) {
        int ordinal = os0Var.ordinal();
        sf1 sf1Var = sf1.BOTTOM;
        sf1 sf1Var2 = sf1.CARD;
        sf1 sf1Var3 = sf1.TOP;
        switch (ordinal) {
            case u42.s /* 0 */:
                return new gu0(d20.v, sf1Var3, 3600, 1450, 112);
            case 1:
                return new gu0(d20.x, sf1Var3, 3800, 2150, 112);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new gu0(d20.y, sf1Var3, 3800, 1450, 112);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new gu0(d20.B, sf1Var3, 3400, 1150, 112);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new gu0(d20.C, sf1Var3, 3600, 1150, 112);
            case 5:
                return new gu0(d20.F, sf1Var3, 3600, 1150, 112);
            case 6:
                return new gu0(d20.y, sf1Var3, 3400, 1150, 112);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new gu0(d20.x, sf1Var3, 3400, 1150, 112);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new gu0(d20.y, sf1Var3, 3000, 600, 112);
            case 9:
                return new gu0(d20.F, sf1Var3, 3000, 950, 112);
            case 10:
                return new gu0(d20.C, sf1Var, 3200, 1500, 112);
            case 11:
                return new gu0(d20.B, sf1Var3, 3600, 850, 112);
            case w17.c /* 12 */:
                return new gu0(d20.y, sf1Var3, 3400, 820, 112);
            case 13:
                return new gu0(d20.x, sf1Var3, 3600, 1400, 112);
            case 14:
                return new gu0(d20.C, sf1Var3, 3400, 1250, 112);
            case ho4.e /* 15 */:
                return new gu0(d20.v, sf1Var, 3400, 1300, 112);
            case 16:
                return new gu0(d20.y, sf1Var3, 3800, 2700, 112);
            case 17:
                return new gu0(d20.C, sf1Var3, 3800, 2700, 112);
            case 18:
                return new gu0(d20.y, sf1Var3, 3800, 1250, 112);
            case 19:
                return new gu0(d20.x, sf1Var3, 3600, 1000, 112);
            case 20:
                return new gu0(d20.y, sf1Var3, 3800, 1950, 112);
            case 21:
                return new gu0(d20.v, sf1Var3, 3600, 1050, 112);
            case 22:
                return new gu0(d20.B, sf1Var3, 3800, 1980, 96);
            case 23:
                return new gu0(d20.G, sf1Var3, 3600, 1600, 112);
            case 24:
                return new gu0(d20.y, sf1Var3, 0, 0, 96);
            case 25:
                return new gu0(d20.y, sf1Var3, 3400, 800, 112);
            case 26:
                return new gu0(d20.C, sf1Var3, 3800, 1450, 112);
            case 27:
                return new gu0(d20.F, sf1Var3, 3800, 1350, 112);
            case 28:
                d20 d20Var = d20.B;
                dz4 dz4Var = dz4.v;
                return new gu0(d20Var, sf1Var3, 3200, 300, 48);
            case 29:
                return new gu0(d20.y, sf1Var3, 0, 0, 112);
            case 30:
                return new gu0(d20.x, sf1Var3, 3800, 1300, 112);
            case 31:
                return new gu0(d20.B, sf1Var3, 3900, 1650, 112);
            case 32:
                return new gu0(d20.y, sf1Var2, 3600, 1500, 112);
            case 33:
                return new gu0(d20.v, sf1Var3, 3800, 1050, 112);
            case 34:
                return new gu0(d20.B, sf1Var2, 0, 0, 112);
            case 35:
                return new gu0(d20.F, sf1Var, 0, 0, 112);
            case 36:
                return new gu0(d20.F, sf1Var3, 3800, 1680, 112);
            case 37:
                return new gu0(d20.x, sf1Var2, 0, 0, 112);
            case 38:
                return new gu0(d20.y, sf1Var3, 3600, 1350, 112);
            case 39:
                return new gu0(d20.x, sf1Var3, 3600, 800, 96);
            default:
                g24.c();
                return null;
        }
    }
}
