package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: PG */
/* renamed from: hle  reason: default package */
/* loaded from: classes.dex */
public final class hle extends hon implements hjs, hjt {
    private static final hie h = hoj.a;
    public final Context a;
    public final Handler b;
    public final Set c;
    public final hlq d;
    public hor e;
    public hkv f;
    public final hie g;

    public hle(Context context, Handler handler, hlq hlqVar) {
        hie hieVar = h;
        this.a = context;
        this.b = handler;
        this.d = hlqVar;
        this.c = hlqVar.b;
        this.g = hieVar;
    }

    @Override // defpackage.hkn
    public final void a(int i) {
        hkv hkvVar = this.f;
        hks hksVar = (hks) hkvVar.e.j.get(hkvVar.b);
        if (hksVar != null) {
            if (hksVar.f) {
                hksVar.l(new his(17));
            } else {
                hksVar.a(i);
            }
        }
    }

    @Override // defpackage.hkn
    public final void b() {
        GoogleSignInAccount googleSignInAccount;
        Uri uri;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        hor horVar = this.e;
        try {
            Account account = horVar.s.a;
            if (account == null) {
                account = new Account("<<default account>>", "com.google");
            }
            if ("<<default account>>".equals(account.name)) {
                Context context = horVar.b;
                hir.a.lock();
                if (hir.b == null) {
                    hir.b = new hir(context.getApplicationContext());
                }
                hir hirVar = hir.b;
                hir.a.unlock();
                String a = hirVar.a("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(a)) {
                    String a2 = hirVar.a("googleSignInAccount:" + a);
                    if (a2 != null) {
                        if (!TextUtils.isEmpty(a2)) {
                            JSONObject jSONObject = new JSONObject(a2);
                            String optString = jSONObject.optString("photoUrl");
                            if (!TextUtils.isEmpty(optString)) {
                                uri = Uri.parse(optString);
                            } else {
                                uri = null;
                            }
                            long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
                            HashSet hashSet = new HashSet();
                            JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
                            int length = jSONArray.length();
                            for (int i = 0; i < length; i++) {
                                hashSet.add(new Scope(jSONArray.getString(i)));
                            }
                            String optString2 = jSONObject.optString("id");
                            if (jSONObject.has("tokenId")) {
                                str = jSONObject.optString("tokenId");
                            } else {
                                str = null;
                            }
                            if (jSONObject.has("email")) {
                                str2 = jSONObject.optString("email");
                            } else {
                                str2 = null;
                            }
                            if (jSONObject.has("displayName")) {
                                str3 = jSONObject.optString("displayName");
                            } else {
                                str3 = null;
                            }
                            if (jSONObject.has("givenName")) {
                                str4 = jSONObject.optString("givenName");
                            } else {
                                str4 = null;
                            }
                            if (jSONObject.has("familyName")) {
                                str5 = jSONObject.optString("familyName");
                            } else {
                                str5 = null;
                            }
                            Long valueOf = Long.valueOf(parseLong);
                            String string = jSONObject.getString("obfuscatedIdentifier");
                            valueOf.getClass();
                            grx.m(string);
                            googleSignInAccount = new GoogleSignInAccount(optString2, str, str2, str3, uri, null, parseLong, string, new ArrayList(hashSet), str4, str5);
                            if (jSONObject.has("serverAuthCode")) {
                                str6 = jSONObject.optString("serverAuthCode");
                            } else {
                                str6 = null;
                            }
                            googleSignInAccount.f = str6;
                            Integer num = horVar.t;
                            grx.n(num);
                            hmq hmqVar = new hmq(2, account, num.intValue(), googleSignInAccount);
                            hoo hooVar = (hoo) horVar.q();
                            hos hosVar = new hos(1, hmqVar);
                            Parcel a3 = hooVar.a();
                            bjq.c(a3, hosVar);
                            bjq.e(a3, this);
                            hooVar.z(12, a3);
                        }
                    }
                }
            }
            googleSignInAccount = null;
            Integer num2 = horVar.t;
            grx.n(num2);
            hmq hmqVar2 = new hmq(2, account, num2.intValue(), googleSignInAccount);
            hoo hooVar2 = (hoo) horVar.q();
            hos hosVar2 = new hos(1, hmqVar2);
            Parcel a32 = hooVar2.a();
            bjq.c(a32, hosVar2);
            bjq.e(a32, this);
            hooVar2.z(12, a32);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                c(new hou(1, new his(8, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // defpackage.hon
    public final void c(hou houVar) {
        this.b.post(new hld(this, houVar));
    }

    @Override // defpackage.hkz
    public final void i(his hisVar) {
        this.f.b(hisVar);
    }
}
