package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class l implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ v p;

    public /* synthetic */ l(v vVar, byte b) {
        this.o = b;
        this.p = vVar;
    }

    @Override // defpackage.zf1
    public final Object a() {
        fr0 fr0Var;
        byte b = this.o;
        v vVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                n62 n62Var = (n62) x92.s(vVar, l62.a);
                if (n62Var == null) {
                    k72.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + n62Var);
                }
                n62 n62Var2 = vVar.L;
                vVar.L = n62Var;
                if (n62Var2 != null && !x92.j(n62Var, n62Var2) && ((fr0Var = vVar.O) != null || !vVar.V)) {
                    if (fr0Var != null) {
                        vVar.f1(fr0Var);
                    }
                    vVar.O = null;
                    vVar.o1();
                }
                return t45.a;
            default:
                vVar.s1();
                return Boolean.TRUE;
        }
    }
}
