package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class fa2 extends IOException {
    public boolean o;

    public static fa2 a() {
        return new fa2("Protocol message had invalid UTF-8.");
    }

    public static ea2 b() {
        return new ea2("Protocol message tag had invalid wire type.");
    }

    public static fa2 c() {
        return new fa2("CodedInputStream encountered a malformed varint.");
    }

    public static fa2 d() {
        return new fa2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static fa2 e() {
        return new fa2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
