package defpackage;

import android.content.Context;
import com.google.android.apps.miphone.aiai.echo.persistence.EchoDatabase;
/* compiled from: PG */
/* renamed from: fcf  reason: default package */
/* loaded from: classes.dex */
public final class fcf implements ned {
    public static EchoDatabase b(Context context) {
        ogo.b(context);
        ogo.e(context, "context");
        Context applicationContext = context.getApplicationContext();
        ogo.d(applicationContext, "getApplicationContext(...)");
        agm f = xf.f(applicationContext, EchoDatabase.class, "echo_db");
        f.b(fcu.a);
        f.c();
        EchoDatabase echoDatabase = (EchoDatabase) f.a();
        ogl.V(echoDatabase);
        return echoDatabase;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
