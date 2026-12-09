package defpackage;

import java.time.Instant;
import java.time.ZoneId;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ra5 {
    public static final za6 o;
    public static final ra5 p;
    public static final ra5 q;
    public static final ra5 r;
    public static final ra5 s;
    public static final ra5 t;
    public static final /* synthetic */ ra5[] u;

    static {
        ra5 ra5Var = new ra5("OFF", 0);
        p = ra5Var;
        ra5 ra5Var2 = new ra5("TIME_OF_DAY", 1);
        q = ra5Var2;
        ra5 ra5Var3 = new ra5("HOURLY", 2);
        r = ra5Var3;
        ra5 ra5Var4 = new ra5("DAILY", 3);
        s = ra5Var4;
        ra5 ra5Var5 = new ra5("ON_UNLOCK", 4);
        t = ra5Var5;
        u = new ra5[]{ra5Var, ra5Var2, ra5Var3, ra5Var4, ra5Var5};
        o = new za6((byte) 23);
    }

    public static ra5 valueOf(String str) {
        return (ra5) Enum.valueOf(ra5.class, str);
    }

    public static ra5[] values() {
        return (ra5[]) u.clone();
    }

    public final d20 a(d20 d20Var, long j, long j2, ZoneId zoneId, boolean z) {
        zoneId.getClass();
        int ordinal = ordinal();
        if (ordinal != 0) {
            za6 za6Var = o;
            if (ordinal == 1) {
                int hour = Instant.ofEpochMilli(j2).atZone(zoneId).getHour();
                za6Var.getClass();
                d20 d20Var2 = (5 > hour || hour >= 9) ? (9 > hour || hour >= 16) ? (16 > hour || hour >= 19) ? (19 > hour || hour >= 22) ? d20.D : d20.C : d20.z : d20.F : d20.B;
                if (d20Var2 != d20Var) {
                    return d20Var2;
                }
            } else if (ordinal == 2) {
                za6Var.getClass();
                d20 c = za6.c(d20Var);
                if (j2 - j >= 3600000 || j2 < j) {
                    return c;
                }
            } else if (ordinal == 3) {
                za6Var.getClass();
                d20 c2 = za6.c(d20Var);
                if (!x92.j(Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate(), Instant.ofEpochMilli(j).atZone(zoneId).toLocalDate())) {
                    return c2;
                }
            } else {
                if (ordinal != 4) {
                    kp.r();
                    return null;
                }
                za6Var.getClass();
                d20 c3 = za6.c(d20Var);
                if (z) {
                    return c3;
                }
            }
        }
        return null;
    }
}
