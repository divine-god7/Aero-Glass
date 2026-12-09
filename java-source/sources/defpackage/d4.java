package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d4 {
    public final /* synthetic */ byte a;
    public final boolean b;
    public final String c;

    public d4(boolean z, String str) {
        this.a = (byte) 1;
        this.b = z;
        this.c = str;
    }

    public String toString() {
        switch (this.a) {
            case u42.s /* 0 */:
                String str = this.c;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 7);
                sb.append("{");
                sb.append(str);
                sb.append("}");
                sb.append(this.b);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d4(byte b, String str, boolean z) {
        this.a = b;
        this.c = str;
        this.b = z;
    }
}
