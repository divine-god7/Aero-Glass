package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.a3;
import defpackage.g1;
import defpackage.m36;
import defpackage.o35;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
@Deprecated
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class GoogleSignInAccount extends g1 implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a3((byte) 17);
    public final HashSet A = new HashSet();
    public final int o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final Uri t;
    public String u;
    public final long v;
    public final String w;
    public final List x;
    public final String y;
    public final String z;

    public GoogleSignInAccount(int i, String str, String str2, String str3, String str4, Uri uri, String str5, long j, String str6, ArrayList arrayList, String str7, String str8) {
        this.o = i;
        this.p = str;
        this.q = str2;
        this.r = str3;
        this.s = str4;
        this.t = uri;
        this.u = str5;
        this.v = j;
        this.w = str6;
        this.x = arrayList;
        this.y = str7;
        this.z = str8;
    }

    public static GoogleSignInAccount b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(1, jSONArray.getString(i)));
        }
        String optString2 = jSONObject.optString("id");
        String optString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String optString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String optString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String optString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String optString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        o35.q(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, optString3, optString4, optString5, parse, null, parseLong, string, new ArrayList(hashSet), optString6, optString7);
        googleSignInAccount.u = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.w.equals(this.w)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.x);
        hashSet.addAll(googleSignInAccount.A);
        HashSet hashSet2 = new HashSet(this.x);
        hashSet2.addAll(this.A);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int hashCode = this.w.hashCode() + 527;
        HashSet hashSet = new HashSet(this.x);
        hashSet.addAll(this.A);
        return (hashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int n = m36.n(parcel, 20293);
        m36.m(parcel, 1, 4);
        parcel.writeInt(this.o);
        m36.j(parcel, 2, this.p);
        m36.j(parcel, 3, this.q);
        m36.j(parcel, 4, this.r);
        m36.j(parcel, 5, this.s);
        m36.i(parcel, 6, this.t, i);
        m36.j(parcel, 7, this.u);
        m36.m(parcel, 8, 8);
        parcel.writeLong(this.v);
        m36.j(parcel, 9, this.w);
        m36.l(parcel, 10, this.x);
        m36.j(parcel, 11, this.y);
        m36.j(parcel, 12, this.z);
        m36.o(parcel, n);
    }
}
