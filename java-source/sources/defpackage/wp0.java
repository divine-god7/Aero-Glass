package defpackage;

import android.util.Base64OutputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wp0 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp0 b;

    public /* synthetic */ wp0(xp0 xp0Var, byte b) {
        this.a = b;
        this.b = xp0Var;
    }

    private final Object a() {
        String byteArrayOutputStream;
        xp0 xp0Var = this.b;
        synchronized (xp0Var) {
            try {
                dv1 dv1Var = (dv1) xp0Var.a.get();
                ArrayList a = dv1Var.a();
                synchronized (dv1Var) {
                }
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < a.size(); i++) {
                    tu tuVar = (tu) a.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", tuVar.a);
                    jSONObject.put("dates", new JSONArray((Collection) tuVar.b));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return byteArrayOutputStream;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        switch (this.a) {
            case u42.s /* 0 */:
                return a();
            default:
                xp0 xp0Var = this.b;
                synchronized (xp0Var) {
                    dv1 dv1Var = (dv1) xp0Var.a.get();
                    long currentTimeMillis = System.currentTimeMillis();
                    xq0 xq0Var = (xq0) xp0Var.c.get();
                    qs1 qs1Var = xq0Var.b;
                    synchronized (((HashSet) qs1Var.o)) {
                        unmodifiableSet = Collections.unmodifiableSet((HashSet) qs1Var.o);
                    }
                    boolean isEmpty = unmodifiableSet.isEmpty();
                    String str = xq0Var.a;
                    if (!isEmpty) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        sb.append(' ');
                        synchronized (((HashSet) qs1Var.o)) {
                            unmodifiableSet2 = Collections.unmodifiableSet((HashSet) qs1Var.o);
                        }
                        sb.append(xq0.a(unmodifiableSet2));
                        str = sb.toString();
                    }
                    synchronized (dv1Var) {
                        String b = dv1.b(currentTimeMillis);
                        iu3 iu3Var = new iu3(str);
                    }
                }
                return null;
        }
    }
}
