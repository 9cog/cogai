package defpackage;

import android.app.Application;
import android.content.Context;
/* compiled from: PG */
/* renamed from: axx  reason: default package */
/* loaded from: classes.dex */
public final class axx {
    static {
        apt.a("ProcessUtils");
    }

    public static final boolean a(Context context, aot aotVar) {
        ogo.e(context, "context");
        ogo.e(aotVar, "configuration");
        String processName = Application.getProcessName();
        ogo.d(processName, "getProcessName()");
        return ogo.i(processName, context.getApplicationInfo().processName);
    }
}
