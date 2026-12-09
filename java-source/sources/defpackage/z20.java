package defpackage;

import java.time.Instant;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class z20 {
    public final String a;
    public final Instant b;
    public final Instant c;
    public final boolean d;
    public final Integer e;
    public final String f;

    public z20(String str, Instant instant, Instant instant2, boolean z, Integer num, String str2) {
        this.a = str;
        this.b = instant;
        this.c = instant2;
        this.d = z;
        this.e = num;
        this.f = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z20)) {
            return false;
        }
        z20 z20Var = (z20) obj;
        return this.a.equals(z20Var.a) && this.b.equals(z20Var.b) && this.c.equals(z20Var.c) && this.d == z20Var.d && x92.j(this.e, z20Var.e) && x92.j(this.f, z20Var.f);
    }

    public final int hashCode() {
        int c = yk2.c((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d);
        Integer num = this.e;
        int hashCode = (c + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "CalendarEvent(title=" + this.a + ", begins=" + this.b + ", ends=" + this.c + ", allDay=" + this.d + ", color=" + this.e + ", location=" + this.f + ")";
    }
}
