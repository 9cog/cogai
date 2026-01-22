package defpackage;

import android.app.Activity;
import android.content.Context;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: eps  reason: default package */
/* loaded from: classes.dex */
public final class eps {
    public final epu a;
    public final Activity b;
    public final Context c;
    public final String d;
    public final String e;
    public final int f;
    public final ol g;
    public final hfc h;

    public eps() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eps) {
            eps epsVar = (eps) obj;
            if (this.h.equals(epsVar.h) && this.a.equals(epsVar.a) && this.b.equals(epsVar.b) && this.c.equals(epsVar.c) && this.d.equals(epsVar.d) && this.e.equals(epsVar.e) && this.f == epsVar.f && this.g.equals(epsVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((((this.h.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        ol olVar = this.g;
        return ((this.f ^ (hashCode * 1000003)) * 1000003) ^ olVar.hashCode();
    }

    public final String toString() {
        ol olVar = this.g;
        Context context = this.c;
        Activity activity = this.b;
        epu epuVar = this.a;
        String valueOf = String.valueOf(this.h);
        String valueOf2 = String.valueOf(epuVar);
        String valueOf3 = String.valueOf(activity);
        String valueOf4 = String.valueOf(context);
        String valueOf5 = String.valueOf(olVar);
        return "RequestSurveyParameters{surveysClient=" + valueOf + ", surveyManagerClient=" + valueOf2 + ", activity=" + valueOf3 + ", context=" + valueOf4 + ", triggerId=" + this.d + ", apiKey=" + this.e + ", parentResId=" + this.f + ", activityResultRegistry=" + valueOf5 + "}";
    }

    public eps(hfc hfcVar, epu epuVar, Activity activity, Context context, String str, String str2, ol olVar) {
        this.h = hfcVar;
        this.a = epuVar;
        this.b = activity;
        this.c = context;
        this.d = str;
        this.e = str2;
        this.f = R.id.prompt_parent_sheet;
        this.g = olVar;
    }
}
