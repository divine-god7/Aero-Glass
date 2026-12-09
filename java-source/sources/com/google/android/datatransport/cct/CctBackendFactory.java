package com.google.android.datatransport.cct;

import android.content.Context;
import defpackage.e25;
import defpackage.kk0;
import defpackage.lu;
import defpackage.o40;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class CctBackendFactory {
    public e25 create(kk0 kk0Var) {
        Context context = ((lu) kk0Var).a;
        lu luVar = (lu) kk0Var;
        return new o40(context, luVar.b, luVar.c);
    }
}
