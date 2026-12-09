package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s90 implements ne0 {
    public static final s90 p = new s90(0);
    public static final s90 q = new s90(1);
    public final /* synthetic */ byte o;

    public /* synthetic */ s90(byte b) {
        this.o = b;
    }

    @Override // defpackage.ne0
    public final rh0 g() {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return p31.o;
        }
    }

    @Override // defpackage.ne0
    public final void h(Object obj) {
        switch (this.o) {
            case u42.s /* 0 */:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.o) {
            case u42.s /* 0 */:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
