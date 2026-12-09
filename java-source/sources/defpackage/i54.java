package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public interface i54 extends AutoCloseable {
    boolean A();

    void a(int i);

    void c(int i, long j);

    void d();

    String g(int i);

    int getColumnCount();

    String getColumnName(int i);

    double getDouble(int i);

    long getLong(int i);

    boolean isNull(int i);

    void o(int i, String str);

    default boolean p() {
        return getLong(0) != 0;
    }

    void reset();

    void v(double d);
}
