package defpackage;

import java.io.File;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dx4 {
    public final mx4 a;
    public final ki0 b;
    public final th0 c;
    public final ai0 d;
    public final zf1 e;
    public final kn4 f;
    public final m93 g;
    public long h;
    public final gr4 i;
    public final gr4 j;
    public final ay3 k;

    public dx4(mx4 mx4Var, ki0 ki0Var, th0 th0Var, ai0 ai0Var) {
        mx4Var.getClass();
        ai0Var.getClass();
        yw4 yw4Var = yw4.v;
        this.a = mx4Var;
        this.b = ki0Var;
        this.c = th0Var;
        this.d = ai0Var;
        this.e = yw4Var;
        t31 t31Var = t31.o;
        kn4 f = o35.f(new rx4(null, false, false, t31Var, null, null, t31Var));
        this.f = f;
        this.g = new m93();
        final byte b = 0;
        this.i = new gr4(new zf1(this) { // from class: xw4
            public final /* synthetic */ dx4 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                dx4 dx4Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        return new File(dx4Var.a.d(), "before.json");
                    default:
                        return new File(dx4Var.a.d(), "before.jpg");
                }
            }
        });
        final byte b2 = 1;
        this.j = new gr4(new zf1(this) { // from class: xw4
            public final /* synthetic */ dx4 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                dx4 dx4Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return new File(dx4Var.a.d(), "before.json");
                    default:
                        return new File(dx4Var.a.d(), "before.jpg");
                }
            }
        });
        this.k = or4.e(f);
        kp0.M(ai0Var, null, new ej((Object) this, (ne0) null, (byte) 21), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0229, code lost:
    
        if (r13.B(r0, r3) != r15) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.l40 r20, defpackage.pe0 r21) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx4.a(l40, pe0):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00db, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dx4.b():void");
    }

    public final bx4 c() {
        Object k24Var;
        i95 h95Var;
        try {
            JSONObject jSONObject = new JSONObject(a81.R((File) this.i.getValue()));
            String optString = jSONObject.optString("pack");
            optString.getClass();
            if (optString.length() <= 0) {
                optString = null;
            }
            String string = jSONObject.getString("style");
            string.getClass();
            n32 valueOf = n32.valueOf(string);
            int optInt = jSONObject.optInt("tint");
            Integer valueOf2 = Integer.valueOf(optInt);
            if (optInt == 0) {
                valueOf2 = null;
            }
            String string2 = jSONObject.getString("accent");
            string2.getClass();
            uw4 uw4Var = new uw4(optString, valueOf, valueOf2, q1.valueOf(string2));
            if (jSONObject.has("bundled")) {
                String string3 = jSONObject.getString("bundled");
                string3.getClass();
                h95Var = new g95(d20.valueOf(string3));
            } else {
                h95Var = jSONObject.optBoolean("picture") ? new h95(a81.Q((File) this.j.getValue())) : null;
            }
            k24Var = new bx4(uw4Var, h95Var);
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        return (bx4) (k24Var instanceof k24 ? null : k24Var);
    }

    public final void d() {
        Object k24Var;
        kn4 kn4Var;
        Object value;
        try {
            k24Var = new JSONObject(a81.R((File) this.a.f.getValue()));
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (k24Var instanceof k24) {
            k24Var = null;
        }
        JSONObject jSONObject = (JSONObject) k24Var;
        if (jSONObject == null) {
            return;
        }
        this.h = jSONObject.optLong("fetchedAt");
        String optString = jSONObject.optString("catalog");
        optString.getClass();
        if (optString.length() <= 0) {
            optString = null;
        }
        ow4 c = optString != null ? pw4.c(optString) : null;
        do {
            kn4Var = this.f;
            value = kn4Var.getValue();
        } while (!kn4Var.i(value, rx4.a((rx4) value, c, false, false, null, null, null, null, 126)));
    }
}
