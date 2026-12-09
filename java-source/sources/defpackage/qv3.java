package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qv3 {
    public final Context a;
    public final gr4 b;
    public final int c;
    public final gr4 d;
    public final gr4 e;
    public boolean f;

    public qv3(Context context, b65 b65Var) {
        context.getClass();
        b65Var.getClass();
        this.a = context;
        final byte b = 0;
        this.b = new gr4(new zf1(this) { // from class: pv3
            public final /* synthetic */ qv3 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                qv3 qv3Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        return ((rv3) qv3Var.e.getValue()).a;
                    default:
                        return ez5.b(qv3Var.a);
                }
            }
        });
        this.c = Process.myPid();
        this.d = new gr4(new vf3(b65Var, (byte) 4));
        final byte b2 = 1;
        this.e = new gr4(new zf1(this) { // from class: pv3
            public final /* synthetic */ qv3 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                qv3 qv3Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return ((rv3) qv3Var.e.getValue()).a;
                    default:
                        return ez5.b(qv3Var.a);
                }
            }
        });
    }

    public final String a() {
        return (String) this.b.getValue();
    }

    public final String b() {
        Object value = this.d.getValue();
        value.getClass();
        return (String) value;
    }

    public final Map c(Map map) {
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(a(), new ov3(Process.myPid(), b()));
            return v23.c0(linkedHashMap);
        }
        Map singletonMap = Collections.singletonMap(a(), new ov3(Process.myPid(), b()));
        singletonMap.getClass();
        return singletonMap;
    }
}
