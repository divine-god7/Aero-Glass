package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rz4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;

    public /* synthetic */ rz4(Object obj, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.p = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        int i;
        int i2;
        byte b = this.o;
        boolean z = this.p;
        t45 t45Var = t45.a;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                vy4 vy4Var = (vy4) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    ez4.b(vy4Var.f, th4.c, this.p, ih1Var, 48, 0);
                    break;
                }
            case 1:
                ((Integer) obj2).getClass();
                vs6.c((tu4) obj3, z, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                rl0.k((b80) obj3, z, (ih1) obj, e44.Z(1));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zf1 zf1Var = (zf1) obj3;
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    String d = ho4.d(2131755643, ih1Var2);
                    if (z) {
                        i = 168299225;
                        i2 = 2131755694;
                    } else {
                        i = 168386056;
                        i2 = 2131755644;
                    }
                    String l = ru3.l(ih1Var2, i, i2, ih1Var2, false);
                    if (z) {
                        zf1Var = null;
                    }
                    vl1.c(d, kp0.V(d53.a, "settingsIslandAccess"), l, zf1Var, !z, null, 0L, null, null, ih1Var2, 48, 480);
                    break;
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((Integer) obj2).getClass();
                fm1.d((c43) obj3, z, (ih1) obj, e44.Z(1));
                break;
            case 5:
                y4 y4Var = (y4) obj3;
                we4 we4Var = (we4) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                we4Var.getClass();
                s13 s13Var = new s13();
                s13Var.put("action", we4Var.o);
                if (we4Var == we4.r) {
                    s13Var.put("kind", z ? "home" : "wallpaper");
                    s13Var.put("source", booleanValue ? "accessibility" : "hold");
                }
                y4Var.a(new c5("setup_ignition", s13Var.b()));
                break;
            case 6:
                ((Integer) obj2).getClass();
                m74.c((j74) obj3, z, (ih1) obj, e44.Z(1));
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                pg1 pg1Var = (pg1) obj3;
                p12 p12Var = (p12) obj;
                vy3 vy3Var = (vy3) obj2;
                p12Var.getClass();
                vy3Var.getClass();
                if (!z || (p12Var instanceof md1)) {
                    pg1Var.f(p12Var, vy3Var);
                    break;
                }
                break;
            default:
                tl3 tl3Var = (tl3) obj3;
                float floatValue = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                if (!z) {
                    floatValue = -floatValue;
                }
                tl3Var.e(floatValue);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ rz4(Object obj, boolean z, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.p = z;
    }

    public /* synthetic */ rz4(boolean z, lg1 lg1Var, byte b) {
        this.o = b;
        this.p = z;
        this.q = lg1Var;
    }
}
