package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yu3 extends fi3 {
    public final Object o;

    public yu3(Object obj) {
        this.o = obj;
    }

    @Override // defpackage.fi3
    public final Object a() {
        return this.o;
    }

    @Override // defpackage.fi3
    public final boolean b() {
        return true;
    }

    @Override // defpackage.fi3
    public final Object c() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yu3) {
            return this.o.equals(((yu3) obj).o);
        }
        return false;
    }

    public final int hashCode() {
        return this.o.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.o + ")";
    }
}
