package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nn5 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ long q;
    public final /* synthetic */ e36 r;

    public /* synthetic */ nn5(e36 e36Var, String str, long j, byte b) {
        this.o = b;
        this.p = str;
        this.q = j;
        this.r = e36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        long j = this.q;
        String str = this.p;
        e36 e36Var = this.r;
        switch (b) {
            case u42.s /* 0 */:
                e36Var.G();
                o35.q(str);
                xp xpVar = e36Var.q;
                if (xpVar.isEmpty()) {
                    e36Var.r = j;
                }
                Integer num = (Integer) xpVar.get(str);
                if (num == null) {
                    if (xpVar.q < 100) {
                        xpVar.put(str, 1);
                        e36Var.p.put(str, Long.valueOf(j));
                        break;
                    } else {
                        gf6 gf6Var = ((ui6) e36Var.o).t;
                        ui6.m(gf6Var);
                        gf6Var.w.a("Too many ads visible");
                        break;
                    }
                } else {
                    xpVar.put(str, Integer.valueOf(num.intValue() + 1));
                    break;
                }
            default:
                e36Var.G();
                o35.q(str);
                xp xpVar2 = e36Var.q;
                Integer num2 = (Integer) xpVar2.get(str);
                ui6 ui6Var = (ui6) e36Var.o;
                if (num2 == null) {
                    gf6 gf6Var2 = ui6Var.t;
                    ui6.m(gf6Var2);
                    gf6Var2.t.b(str, "Call to endAdUnitExposure for unknown ad unit id");
                    break;
                } else {
                    ld6 ld6Var = ui6Var.z;
                    gf6 gf6Var3 = ui6Var.t;
                    ui6.l(ld6Var);
                    nc6 Y = ld6Var.Y(false);
                    int intValue = num2.intValue() - 1;
                    if (intValue != 0) {
                        xpVar2.put(str, Integer.valueOf(intValue));
                        break;
                    } else {
                        xpVar2.remove(str);
                        xp xpVar3 = e36Var.p;
                        Long l = (Long) xpVar3.get(str);
                        if (l == null) {
                            ui6.m(gf6Var3);
                            gf6Var3.t.a("First ad unit exposure time was never set");
                        } else {
                            long longValue = j - l.longValue();
                            xpVar3.remove(str);
                            e36Var.W(str, longValue, Y);
                        }
                        if (xpVar2.isEmpty()) {
                            long j2 = e36Var.r;
                            if (j2 != 0) {
                                e36Var.V(j - j2, Y);
                                e36Var.r = 0L;
                                break;
                            } else {
                                ui6.m(gf6Var3);
                                gf6Var3.t.a("First ad exposure time was never set");
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
