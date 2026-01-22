package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: kby  reason: default package */
/* loaded from: classes.dex */
public abstract class kby {
    static final String a = System.getProperty("http.agent");
    protected final List b = new ArrayList();
    protected final Context c;
    protected final String d;

    /* JADX INFO: Access modifiers changed from: protected */
    public kby(Context context, String str) {
        this.c = context;
        this.d = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static final String e() {
        String str;
        if (true != kbi.a.b) {
            str = "scone-pa.googleapis.com";
        } else {
            str = "feedback-pa.googleapis.com";
        }
        return "https://".concat(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract String a();

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean f(kpr kprVar) {
        int i = kprVar.a;
        if (i >= 200 && i <= 299) {
            if (kprVar.b == null) {
                Log.e("SurveyHttpBaseReq", "Received no data for successful response for ".concat(String.valueOf(getClass().getSimpleName())));
                return false;
            }
            return true;
        }
        String simpleName = getClass().getSimpleName();
        Log.e("SurveyHttpBaseReq", "Received non-success status code " + i + " for " + simpleName);
        return false;
    }
}
