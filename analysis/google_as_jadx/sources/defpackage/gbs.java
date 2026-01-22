package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.as.R;
import com.google.android.libraries.social.licenses.LicenseMenuActivity;
/* compiled from: PG */
/* renamed from: gbs  reason: default package */
/* loaded from: classes.dex */
public final class gbs {
    public static String a(gcb gcbVar) {
        return gcbVar.getClass().getSimpleName();
    }

    public static gcc b() {
        return new gcc(null, null);
    }

    public static final void c(Context context) {
        Intent intent = new Intent(context, LicenseMenuActivity.class);
        intent.setAction("android.intent.action.VIEW");
        context.startActivity(intent);
    }

    public static final htn d(Context context, mar marVar, hnd hndVar, hdy hdyVar, htn htnVar) {
        ogo.e(context, "context");
        ogo.e(hndVar, "clock");
        ogo.e(hdyVar, "configReader");
        ogo.e(htnVar, "oldCameraCapturer");
        if (!((fku) hdyVar.f()).a) {
            return htnVar;
        }
        Context createAttributionContext = context.createAttributionContext(context.getString(R.string.attention_service_attribution_tag));
        ogo.b(createAttributionContext);
        return hts.c(createAttributionContext, marVar);
    }
}
