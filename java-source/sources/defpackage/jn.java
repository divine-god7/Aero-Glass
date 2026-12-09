package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jn extends b33 {
    public final /* synthetic */ byte g;

    public /* synthetic */ jn(byte b) {
        this.g = b;
    }

    @Override // defpackage.b33
    public final String D() {
        switch (this.g) {
            case u42.s /* 0 */:
                return "INSERT INTO `app_overrides` (`packageName`,`activityName`,`profileId`,`label`,`hidden`,`icon`) VALUES (?,?,?,?,?,?)";
            case 1:
                return "INSERT OR ABORT INTO `apps` (`packageName`,`activityName`,`profileId`,`label`,`state`,`loadingProgress`,`lastUpdated`,`category`,`installed`) VALUES (?,?,?,?,?,?,?,?,?)";
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return "INSERT OR ABORT INTO `profiles` (`id`,`kind`,`isAvailable`,`isEntryHidden`,`position`) VALUES (?,?,?,?,?)";
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return "INSERT OR ABORT INTO `home_pages` (`id`,`position`) VALUES (?,?)";
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return "INSERT OR ABORT INTO `home_items` (`id`,`container`,`containerId`,`position`,`type`,`packageName`,`activityName`,`profileId`,`shortcutId`,`title`,`spanColumns`,`spanRows`,`appWidgetId`,`widgetConfig`,`depth`,`cellColumn`,`cellRow`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR ABORT INTO `launches` (`id`,`key`,`time`) VALUES (nullif(?, 0),?,?)";
        }
    }

    @Override // defpackage.b33
    public final void r(i54 i54Var, Object obj) {
        switch (this.g) {
            case u42.s /* 0 */:
                ln lnVar = (ln) obj;
                i54Var.getClass();
                i54Var.o(1, lnVar.e());
                i54Var.o(2, lnVar.a());
                i54Var.c(3, lnVar.f());
                String d = lnVar.d();
                if (d == null) {
                    i54Var.a(4);
                } else {
                    i54Var.o(4, d);
                }
                i54Var.c(5, lnVar.b() ? 1L : 0L);
                String c = lnVar.c();
                if (c != null) {
                    i54Var.o(6, c);
                    break;
                } else {
                    i54Var.a(6);
                    break;
                }
            case 1:
                ak akVar = (ak) obj;
                i54Var.getClass();
                i54Var.o(1, akVar.a);
                i54Var.o(2, akVar.b);
                i54Var.c(3, akVar.c);
                i54Var.o(4, akVar.d);
                i54Var.o(5, akVar.e);
                i54Var.v(akVar.f);
                i54Var.c(7, akVar.g);
                String str = akVar.h;
                if (str == null) {
                    i54Var.a(8);
                } else {
                    i54Var.o(8, str);
                }
                i54Var.c(9, akVar.i);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                bw3 bw3Var = (bw3) obj;
                i54Var.getClass();
                i54Var.c(1, bw3Var.a);
                i54Var.o(2, bw3Var.b);
                i54Var.c(3, bw3Var.c ? 1L : 0L);
                i54Var.c(4, bw3Var.d ? 1L : 0L);
                i54Var.c(5, bw3Var.e);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                i54Var.getClass();
                i54Var.c(1, ((qz1) obj).a);
                i54Var.c(2, r13.b);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hz1 hz1Var = (hz1) obj;
                i54Var.getClass();
                i54Var.c(1, hz1Var.a);
                i54Var.o(2, hz1Var.b);
                i54Var.c(3, hz1Var.c);
                i54Var.c(4, hz1Var.d);
                i54Var.o(5, hz1Var.e);
                String str2 = hz1Var.f;
                if (str2 == null) {
                    i54Var.a(6);
                } else {
                    i54Var.o(6, str2);
                }
                String str3 = hz1Var.g;
                if (str3 == null) {
                    i54Var.a(7);
                } else {
                    i54Var.o(7, str3);
                }
                Long l = hz1Var.h;
                if (l == null) {
                    i54Var.a(8);
                } else {
                    i54Var.c(8, l.longValue());
                }
                String str4 = hz1Var.i;
                if (str4 == null) {
                    i54Var.a(9);
                } else {
                    i54Var.o(9, str4);
                }
                String str5 = hz1Var.j;
                if (str5 == null) {
                    i54Var.a(10);
                } else {
                    i54Var.o(10, str5);
                }
                i54Var.c(11, hz1Var.k);
                i54Var.c(12, hz1Var.l);
                if (hz1Var.m == null) {
                    i54Var.a(13);
                } else {
                    i54Var.c(13, r11.intValue());
                }
                String str6 = hz1Var.n;
                if (str6 == null) {
                    i54Var.a(14);
                } else {
                    i54Var.o(14, str6);
                }
                String str7 = hz1Var.o;
                if (str7 == null) {
                    i54Var.a(15);
                } else {
                    i54Var.o(15, str7);
                }
                if (hz1Var.p == null) {
                    i54Var.a(16);
                } else {
                    i54Var.c(16, r11.intValue());
                }
                if (hz1Var.q != null) {
                    i54Var.c(17, r11.intValue());
                    break;
                } else {
                    i54Var.a(17);
                    break;
                }
            default:
                ce2 ce2Var = (ce2) obj;
                i54Var.getClass();
                i54Var.c(1, ce2Var.a());
                i54Var.o(2, ce2Var.b());
                i54Var.c(3, ce2Var.c());
                break;
        }
    }
}
