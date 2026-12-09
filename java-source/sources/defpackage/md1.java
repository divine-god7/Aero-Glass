package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class md1 implements p12 {
    public final long a;
    public final String b;
    public final s52 c;
    public final boolean d;

    public md1(long j, String str, s52 s52Var, boolean z) {
        str.getClass();
        s52Var.getClass();
        this.a = j;
        this.b = str;
        this.c = s52Var;
        this.d = z;
    }

    @Override // defpackage.p12
    public final String a() {
        return this.b;
    }

    @Override // defpackage.p12
    public final int b() {
        Iterator<E> it = this.c.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((p12) it.next()).b();
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md1)) {
            return false;
        }
        md1 md1Var = (md1) obj;
        return this.a == md1Var.a && x92.j(this.b, md1Var.b) && x92.j(this.c, md1Var.c) && this.d == md1Var.d;
    }

    @Override // defpackage.p12
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + nt4.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "FolderTile(id=" + this.a + ", label=" + this.b + ", items=" + this.c + ", large=" + this.d + ")";
    }
}
