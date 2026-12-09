package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m31 implements d62 {
    public final boolean o;

    public m31(boolean z) {
        this.o = z;
    }

    @Override // defpackage.d62
    public final boolean b() {
        return this.o;
    }

    @Override // defpackage.d62
    public final eb3 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.o ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
