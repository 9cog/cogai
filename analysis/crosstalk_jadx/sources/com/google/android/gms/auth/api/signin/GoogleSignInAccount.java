package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import b3.r;
import c3.c;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import h3.b;
import h3.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class GoogleSignInAccount extends c3.a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new a();

    /* renamed from: r  reason: collision with root package name */
    public static final b f6296r = d.a();

    /* renamed from: e  reason: collision with root package name */
    final int f6297e;

    /* renamed from: f  reason: collision with root package name */
    private final String f6298f;

    /* renamed from: g  reason: collision with root package name */
    private final String f6299g;

    /* renamed from: h  reason: collision with root package name */
    private final String f6300h;

    /* renamed from: i  reason: collision with root package name */
    private final String f6301i;

    /* renamed from: j  reason: collision with root package name */
    private final Uri f6302j;

    /* renamed from: k  reason: collision with root package name */
    private String f6303k;

    /* renamed from: l  reason: collision with root package name */
    private final long f6304l;

    /* renamed from: m  reason: collision with root package name */
    private final String f6305m;

    /* renamed from: n  reason: collision with root package name */
    final List f6306n;

    /* renamed from: o  reason: collision with root package name */
    private final String f6307o;

    /* renamed from: p  reason: collision with root package name */
    private final String f6308p;

    /* renamed from: q  reason: collision with root package name */
    private final Set f6309q = new HashSet();

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, List list, String str7, String str8) {
        this.f6297e = i10;
        this.f6298f = str;
        this.f6299g = str2;
        this.f6300h = str3;
        this.f6301i = str4;
        this.f6302j = uri;
        this.f6303k = str5;
        this.f6304l = j10;
        this.f6305m = str6;
        this.f6306n = list;
        this.f6307o = str7;
        this.f6308p = str8;
    }

    public static GoogleSignInAccount v(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l10, String str7, Set set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, l10.longValue(), r.e(str7), new ArrayList((Collection) r.k(set)), str5, str6);
    }

    public static GoogleSignInAccount w(String str) {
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
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(jSONArray.getString(i10)));
        }
        GoogleSignInAccount v9 = v(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        v9.f6303k = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return v9;
    }

    public Account b() {
        String str = this.f6300h;
        if (str == null) {
            return null;
        }
        return new Account(str, "com.google");
    }

    public String c() {
        return this.f6301i;
    }

    public String d() {
        return this.f6300h;
    }

    public String e() {
        return this.f6308p;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof GoogleSignInAccount) {
            GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
            return googleSignInAccount.f6305m.equals(this.f6305m) && googleSignInAccount.s().equals(s());
        }
        return false;
    }

    public String f() {
        return this.f6307o;
    }

    public String h() {
        return this.f6298f;
    }

    public int hashCode() {
        return ((this.f6305m.hashCode() + 527) * 31) + s().hashCode();
    }

    public String j() {
        return this.f6299g;
    }

    public Uri l() {
        return this.f6302j;
    }

    public Set<Scope> s() {
        HashSet hashSet = new HashSet(this.f6306n);
        hashSet.addAll(this.f6309q);
        return hashSet;
    }

    public String t() {
        return this.f6303k;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int a10 = c.a(parcel);
        c.i(parcel, 1, this.f6297e);
        c.n(parcel, 2, h(), false);
        c.n(parcel, 3, j(), false);
        c.n(parcel, 4, d(), false);
        c.n(parcel, 5, c(), false);
        c.m(parcel, 6, l(), i10, false);
        c.n(parcel, 7, t(), false);
        c.k(parcel, 8, this.f6304l);
        c.n(parcel, 9, this.f6305m, false);
        c.r(parcel, 10, this.f6306n, false);
        c.n(parcel, 11, f(), false);
        c.n(parcel, 12, e(), false);
        c.b(parcel, a10);
    }
}
