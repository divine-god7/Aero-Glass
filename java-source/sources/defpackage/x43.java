package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class x43 extends Exception {
    public final byte o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x43(String str, Exception exc) {
        super(str, exc);
        o35.r(str, "Provided message must not be empty.");
        this.o = (byte) 13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public x43(int i, String str) {
        super(str);
        o35.r(str, "Provided message must not be empty.");
        this.o = i;
    }
}
