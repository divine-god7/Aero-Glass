package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ft {
    public int a;
    public boolean b;
    public boolean c;
    public byte d;

    public final gt a() {
        if (this.d == 7) {
            return new gt(this.a, this.b, this.c);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.d & 1) == 0) {
            sb.append(" trigger");
        }
        if ((this.d & 2) == 0) {
            sb.append(" isHeapDumpCollectionEnabled");
        }
        if ((this.d & 4) == 0) {
            sb.append(" wasHeapDumpGenerated");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }
}
