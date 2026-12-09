package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lq implements qw3 {
    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    public lq(int i) {
        this.b = i;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return qw3.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qw3)) {
            return false;
        }
        qw3 qw3Var = (qw3) obj;
        return this.b == qw3Var.tag() && pw3.o.equals(qw3Var.intEncoding());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.b ^ 14552422) + (pw3.o.hashCode() ^ 2041407134);
    }

    @Override // defpackage.qw3
    public final pw3 intEncoding() {
        return pw3.o;
    }

    @Override // defpackage.qw3
    public final int tag() {
        return this.b;
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + ((int) this.b) + "intEncoding=" + pw3.o + ')';
    }
}
