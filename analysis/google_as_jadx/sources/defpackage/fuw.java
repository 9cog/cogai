package defpackage;

import android.app.RemoteAction;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.as.R;
import j$.time.ZoneId;
import j$.time.ZonedDateTime;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: fuw  reason: default package */
/* loaded from: classes.dex */
public final class fuw implements fus {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flo.a;
    private final Context c;
    private final bpq d;

    public fuw(Context context, bpq bpqVar) {
        this.c = context;
        this.d = bpqVar;
    }

    private final lgq e(String str) {
        Intent putExtra = new Intent().setType("text/plain").setClassName("com.google.android.as", "com.google.android.apps.miphone.aiai.matchmaker.CopyIntentReceiver").setFlags(268435456).putExtra("text", str);
        Context context = this.c;
        return lgq.l(new fpt[]{dor.T(context.getString(R.string.copy_text), putExtra), dor.T(context.getString(R.string.share), Intent.createChooser(new Intent("android.intent.action.SEND").putExtra("android.intent.extra.TEXT", str).setFlags(268435456).setType("text/plain"), null).setFlags(268435456)), dor.T(context.getString(R.string.action_search), new Intent("android.intent.action.WEB_SEARCH").putExtra("query", str).setFlags(268435456))});
    }

    @Override // defpackage.fus
    public final fpy a(String str, fpy fpyVar) {
        if (!TextUtils.isEmpty(str) && !fpyVar.b()) {
            bpq bpqVar = this.d;
            int i = fpyVar.b;
            int i2 = fpyVar.c;
            bpz a2 = bqa.a();
            a2.e(str);
            a2.d(i);
            a2.b(i2);
            a2.c = null;
            bqc e = bpqVar.e(a2.a(), true);
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/textmatcher/impl/TextMatcherImpl", "suggestSelection", 121, "TextMatcherImpl.java")).v("TextMatcherImpl.suggestSelectiontextSelection id = %s", e.c);
            return new fpq(e.a, e.b, !e.d.isEmpty(), dor.U(4));
        }
        ((lpe) ((lpe) b.g()).j("com/google/android/apps/miphone/aiai/matchmaker/textmatcher/impl/TextMatcherImpl", "suggestSelection", 112, "TextMatcherImpl.java")).s("The text provided was empty.");
        return fpy.a;
    }

    @Override // defpackage.fus
    public final String b(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 50) {
            bpq bpqVar = this.d;
            nqj a2 = bpr.a();
            a2.v(str);
            bpt c = bpqVar.c(a2.t(), true);
            if (!c.b.isEmpty()) {
                bpg bpgVar = (bpg) Collection.EL.stream(c.b).max(new Comparator() { // from class: fuv
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        double d = ((bpg) obj2).b;
                        int i = fuw.a;
                        return Double.compare(((bpg) obj).b, d);
                    }
                }).get();
                if (bpgVar.b >= 0.8d) {
                    return bpgVar.a;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x011d, code lost:
        if (r20 == false) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011d A[SYNTHETIC] */
    @Override // defpackage.fus
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final fpx c(String str, fpy fpyVar, fpy fpyVar2, boolean z, String str2) {
        int d;
        lgq lgqVar;
        byte[] bArr;
        bpg bpgVar;
        int i;
        lgq lgqVar2;
        ArrayList arrayList;
        int i2;
        Bundle bundle;
        String str3;
        String str4;
        ArrayList parcelableArrayList;
        List<ResolveInfo> queryIntentActivities;
        Drawable drawable;
        boolean z2;
        int i3 = fpyVar.b;
        String a2 = fpyVar.a(str);
        String a3 = fpyVar2.a(str);
        if (i3 == fpyVar.c) {
            return fpx.a("", fpyVar2, a3, -1, e(a2), 5, mfa.UNKNOWN_VERTICAL_TYPE, dor.U(5), "", "");
        }
        bpq bpqVar = this.d;
        bpm a4 = bpn.a();
        a4.e(str);
        a4.d(fpyVar.b);
        a4.b(fpyVar.c);
        a4.b = ZonedDateTime.now(ZoneId.systemDefault());
        a4.e = "overview";
        a4.c(Bundle.EMPTY);
        a4.c = str2;
        bpp b2 = bpqVar.b(a4.a(), true);
        ((lpe) b.l().j("com/google/android/apps/miphone/aiai/matchmaker/textmatcher/impl/TextMatcherImpl", "getEntity", 188, "TextMatcherImpl.java")).v("getEntity textClassification %s", b2);
        String str5 = b2.e;
        String c = gng.c(str5);
        if (!c.isEmpty()) {
            try {
                d = mgb.d(c.toUpperCase(Locale.ENGLISH));
            } catch (IllegalArgumentException unused) {
            }
            Iterable e = e(a2);
            lgqVar = b2.d;
            mfa mfaVar = mfa.UNKNOWN_VERTICAL_TYPE;
            bArr = null;
            bpgVar = null;
            for (i = 0; i < ((lmc) lgqVar).c; i++) {
                bpg bpgVar2 = (bpg) lgqVar.get(i);
                if (bpgVar != null) {
                    if (bpgVar.b >= bpgVar2.b) {
                    }
                }
                bpgVar = bpgVar2;
            }
            if (bpgVar == null) {
                mfaVar = doz.y(bpgVar);
            } else {
                bpgVar = null;
            }
            lgqVar2 = b2.c;
            arrayList = new ArrayList();
            i2 = 0;
            while (true) {
                if (i2 >= lgqVar2.size()) {
                    RemoteAction remoteAction = (RemoteAction) lgqVar2.get(i2);
                    oto otoVar = new oto(bArr, bArr, bArr, bArr);
                    otoVar.k(remoteAction.getActionIntent());
                    if (remoteAction.shouldShowIcon()) {
                        drawable = remoteAction.getIcon().loadDrawable(this.c);
                    } else {
                        drawable = null;
                    }
                    otoVar.i(drawable);
                    fps h = otoVar.h();
                    String charSequence = remoteAction.getTitle().toString();
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    arrayList.add(new fpm(charSequence, lgq.m(h), z2));
                    if (z) {
                        break;
                    }
                    i2++;
                    bArr = null;
                }
            }
            e = new ArrayList();
            lgl lglVar = new lgl();
            if (!arrayList.isEmpty()) {
                lglVar.h((fpt) arrayList.get(0));
            }
            lglVar.i(e);
            if (arrayList.size() > 1) {
                lglVar.j(arrayList.listIterator(1));
            }
            lgq f = lglVar.f();
            int U = dor.U(d);
            bundle = b2.b;
            if (bundle != null && (parcelableArrayList = bundle.getParcelableArrayList("actions-intents")) != null && !parcelableArrayList.isEmpty()) {
                queryIntentActivities = this.c.getPackageManager().queryIntentActivities((Intent) parcelableArrayList.get(0), 0);
                if (queryIntentActivities != null && !queryIntentActivities.isEmpty()) {
                    str3 = queryIntentActivities.get(0).activityInfo.packageName;
                    if (bpgVar != null) {
                        str4 = "";
                    } else {
                        str4 = bpgVar.a;
                    }
                    return fpx.a(str5, fpyVar, a2, -1, f, d, mfaVar, U, str3, str4);
                }
            }
            str3 = "";
            if (bpgVar != null) {
            }
            return fpx.a(str5, fpyVar, a2, -1, f, d, mfaVar, U, str3, str4);
        }
        d = 1;
        Iterable e2 = e(a2);
        lgqVar = b2.d;
        mfa mfaVar2 = mfa.UNKNOWN_VERTICAL_TYPE;
        bArr = null;
        bpgVar = null;
        while (i < ((lmc) lgqVar).c) {
        }
        if (bpgVar == null) {
        }
        lgqVar2 = b2.c;
        arrayList = new ArrayList();
        i2 = 0;
        while (true) {
            if (i2 >= lgqVar2.size()) {
            }
            i2++;
            bArr = null;
        }
        e2 = new ArrayList();
        lgl lglVar2 = new lgl();
        if (!arrayList.isEmpty()) {
        }
        lglVar2.i(e2);
        if (arrayList.size() > 1) {
        }
        lgq f2 = lglVar2.f();
        int U2 = dor.U(d);
        bundle = b2.b;
        if (bundle != null) {
            queryIntentActivities = this.c.getPackageManager().queryIntentActivities((Intent) parcelableArrayList.get(0), 0);
            if (queryIntentActivities != null) {
                str3 = queryIntentActivities.get(0).activityInfo.packageName;
                if (bpgVar != null) {
                }
                return fpx.a(str5, fpyVar, a2, -1, f2, d, mfaVar2, U2, str3, str4);
            }
        }
        str3 = "";
        if (bpgVar != null) {
        }
        return fpx.a(str5, fpyVar, a2, -1, f2, d, mfaVar2, U2, str3, str4);
    }

    @Override // defpackage.fus
    public final void d() {
    }
}
