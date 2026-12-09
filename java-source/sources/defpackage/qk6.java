package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qk6 implements rr5 {
    public final rr5 o;

    public /* synthetic */ qk6(o8 o8Var) {
        m04 m04Var = new m04(o8Var, (byte) 26);
        this.o = fq5.a(new qk6(fq5.a(new sk(fq5.a(new f44(m04Var, fq5.a(new m04(m04Var, (byte) 27)), (byte) 23)), fq5.a(new n13(m04Var)), m04Var))));
    }

    @Override // defpackage.rr5
    public Object zza() {
        eb6 eb6Var = (eb6) this.o.zza();
        if (eb6Var != null) {
            return eb6Var;
        }
        kp.t("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public qk6(rr5 rr5Var) {
        this.o = rr5Var;
    }
}
