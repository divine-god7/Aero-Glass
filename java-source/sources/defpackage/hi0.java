package defpackage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hi0 {
    public final LocalDate a;
    public final String b;
    public final LocalTime c;

    public hi0(LocalDate localDate, String str, LocalTime localTime) {
        str.getClass();
        this.a = localDate;
        this.b = str;
        this.c = localTime;
    }

    public final long a(LocalDate localDate) {
        return ChronoUnit.DAYS.between(localDate, this.a);
    }

    public final LocalTime b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.time.ZonedDateTime] */
    public final ZonedDateTime d(ZoneId zoneId) {
        LocalTime localTime = this.c;
        if (localTime == null) {
            localTime = LocalTime.MIDNIGHT;
        }
        ?? atZone = this.a.atTime(localTime).atZone(zoneId);
        atZone.getClass();
        return atZone;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi0)) {
            return false;
        }
        hi0 hi0Var = (hi0) obj;
        return x92.j(this.a, hi0Var.a) && x92.j(this.b, hi0Var.b) && x92.j(this.c, hi0Var.c);
    }

    public final int hashCode() {
        int a = nt4.a(this.a.hashCode() * 31, 31, this.b);
        LocalTime localTime = this.c;
        return a + (localTime == null ? 0 : localTime.hashCode());
    }

    public final String toString() {
        return "Countdown(date=" + this.a + ", title=" + this.b + ", time=" + this.c + ")";
    }
}
