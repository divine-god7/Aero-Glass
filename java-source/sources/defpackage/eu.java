package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class eu {
    public gu a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final fu a() {
        gu guVar;
        String str;
        String str2;
        if (this.e == 1 && (guVar = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new fu(guVar, str, str2, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.b == null) {
            sb.append(" parameterKey");
        }
        if (this.c == null) {
            sb.append(" parameterValue");
        }
        if ((this.e & 1) == 0) {
            sb.append(" templateVersion");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }
}
