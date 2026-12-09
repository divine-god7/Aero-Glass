package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public interface q65 {
    boolean a();

    long d(lg lgVar, lg lgVar2, lg lgVar3);

    lg n(long j, lg lgVar, lg lgVar2, lg lgVar3);

    lg p(long j, lg lgVar, lg lgVar2, lg lgVar3);

    default lg q(lg lgVar, lg lgVar2, lg lgVar3) {
        return n(d(lgVar, lgVar2, lgVar3), lgVar, lgVar2, lgVar3);
    }
}
