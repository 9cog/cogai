package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.util.Patterns;
import androidx.core.app.RemoteActionCompat;
import com.google.android.as.R;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: mjh  reason: default package */
/* loaded from: classes.dex */
final class mjh extends mkd {
    public static mjh a;
    private static final List c = DesugarCollections.unmodifiableList(Arrays.asList("url", "email", "phone"));
    private final mjj d;

    public mjh(mjj mjjVar) {
        this.d = mjjVar;
    }

    private final mka f(String str, String str2) {
        char c2;
        List<RemoteActionCompat> emptyList;
        RemoteActionCompat a2;
        RemoteActionCompat a3;
        mjy mjyVar = new mjy();
        mjyVar.d(str);
        mjyVar.c(str2, 1.0f);
        int hashCode = str2.hashCode();
        if (hashCode != 116079) {
            if (hashCode != 96619420) {
                if (hashCode == 106642798 && str2.equals("phone")) {
                    c2 = 2;
                }
                c2 = 65535;
            } else {
                if (str2.equals("email")) {
                    c2 = 1;
                }
                c2 = 65535;
            }
        } else {
            if (str2.equals("url")) {
                c2 = 0;
            }
            c2 = 65535;
        }
        mjj mjjVar = this.d;
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 != 2) {
                    emptyList = Collections.emptyList();
                } else {
                    String charSequence = str.toString();
                    ArrayList arrayList = new ArrayList();
                    mjg mjgVar = (mjg) mjjVar;
                    if (!mjgVar.b.getBoolean("no_outgoing_calls", false) && (a3 = mjgVar.a(new Intent("android.intent.action.DIAL").setData(Uri.parse(String.format("tel:%s", charSequence))), mjgVar.a.getString(R.string.dial), mjgVar.a.getString(R.string.dial_desc), 0)) != null) {
                        arrayList.add(a3);
                    }
                    RemoteActionCompat a4 = mjgVar.a(new Intent("android.intent.action.INSERT_OR_EDIT").setType("vnd.android.cursor.item/contact").putExtra("phone", charSequence), mjgVar.a.getString(R.string.add_contact), mjgVar.a.getString(R.string.add_contact_desc), charSequence.hashCode());
                    if (a4 != null) {
                        arrayList.add(a4);
                    }
                    if (!mjgVar.b.getBoolean("no_sms", false) && (a2 = mjgVar.a(new Intent("android.intent.action.SENDTO").setData(Uri.parse(String.format("smsto:%s", charSequence))), mjgVar.a.getString(R.string.sms), mjgVar.a.getString(R.string.sms_desc), 0)) != null) {
                        arrayList.add(a2);
                    }
                    if (!arrayList.isEmpty()) {
                        emptyList = DesugarCollections.unmodifiableList(arrayList);
                    } else {
                        emptyList = Collections.emptyList();
                    }
                }
            } else {
                String charSequence2 = str.toString();
                ArrayList arrayList2 = new ArrayList();
                Intent data = new Intent("android.intent.action.SENDTO").setData(Uri.parse(String.format("mailto:%s", charSequence2)));
                mjg mjgVar2 = (mjg) mjjVar;
                Context context = mjgVar2.a;
                RemoteActionCompat a5 = mjgVar2.a(data, context.getString(R.string.email), context.getString(R.string.email_desc), 0);
                if (a5 != null) {
                    arrayList2.add(a5);
                }
                RemoteActionCompat a6 = mjgVar2.a(new Intent("android.intent.action.INSERT_OR_EDIT").setType("vnd.android.cursor.item/contact").putExtra("email", charSequence2), mjgVar2.a.getString(R.string.add_contact), mjgVar2.a.getString(R.string.add_contact_desc), 0);
                if (a6 != null) {
                    arrayList2.add(a6);
                }
                if (!arrayList2.isEmpty()) {
                    emptyList = DesugarCollections.unmodifiableList(arrayList2);
                } else {
                    emptyList = Collections.emptyList();
                }
            }
        } else {
            String charSequence3 = str.toString();
            if (Uri.parse(charSequence3).getScheme() == null) {
                charSequence3 = "http://".concat(String.valueOf(charSequence3));
            }
            mjg mjgVar3 = (mjg) mjjVar;
            RemoteActionCompat a7 = mjgVar3.a(new Intent("android.intent.action.VIEW", Uri.parse(charSequence3)).putExtra("com.android.browser.application_id", mjgVar3.a.getPackageName()), mjgVar3.a.getString(R.string.browse), mjgVar3.a.getString(R.string.browse_desc), 0);
            if (a7 != null) {
                emptyList = DesugarCollections.unmodifiableList(Arrays.asList(a7));
            } else {
                emptyList = Collections.emptyList();
            }
        }
        for (RemoteActionCompat remoteActionCompat : emptyList) {
            mjyVar.b(remoteActionCompat);
        }
        return mjyVar.a();
    }

    @Override // defpackage.mkd
    public final mka a(mjz mjzVar) {
        String substring = mjzVar.a.toString().substring(mjzVar.b, mjzVar.c);
        if (Patterns.WEB_URL.matcher(substring).matches()) {
            return f(substring, "url");
        }
        if (Patterns.EMAIL_ADDRESS.matcher(substring).matches()) {
            return f(substring, "email");
        }
        if (Patterns.PHONE.matcher(substring).matches()) {
            return f(substring, "phone");
        }
        return mka.a;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.CharSequence, java.lang.Object] */
    @Override // defpackage.mkd
    public final mkw b(mpe mpeVar) {
        char c2;
        URLSpan[] uRLSpanArr;
        Collection<String> b = ((mkc) mpeVar.d).b(c);
        String charSequence = mpeVar.b.toString();
        hgz.at(charSequence);
        ArrayList arrayList = new ArrayList();
        for (String str : b) {
            int hashCode = str.hashCode();
            int i = 2;
            if (hashCode != 116079) {
                if (hashCode != 96619420) {
                    if (hashCode == 106642798 && str.equals("phone")) {
                        c2 = 1;
                    }
                    c2 = 65535;
                } else {
                    if (str.equals("email")) {
                        c2 = 2;
                    }
                    c2 = 65535;
                }
            } else {
                if (str.equals("url")) {
                    c2 = 0;
                }
                c2 = 65535;
            }
            if (c2 != 0) {
                if (c2 != 1) {
                    if (c2 != 2) {
                        i = 0;
                    }
                } else {
                    i = 4;
                }
            } else {
                i = 1;
            }
            if (i != 0) {
                SpannableString spannableString = new SpannableString(charSequence);
                if (Linkify.addLinks(spannableString, i)) {
                    for (URLSpan uRLSpan : (URLSpan[]) spannableString.getSpans(0, spannableString.length(), URLSpan.class)) {
                        mgb.q(spannableString.getSpanStart(uRLSpan), spannableString.getSpanEnd(uRLSpan), Collections.singletonMap(str, Float.valueOf(1.0f)), arrayList);
                    }
                }
            }
        }
        return mgb.p(charSequence, arrayList, null);
    }
}
