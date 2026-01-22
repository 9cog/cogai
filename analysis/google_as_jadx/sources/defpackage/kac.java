package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: kac  reason: default package */
/* loaded from: classes.dex */
public final class kac {
    public final Context a;
    public final Executor b;
    public final String c;
    public final lab d;
    public SharedPreferences e;
    public final pac f;

    public kac(kaa kaaVar) {
        this.a = kaaVar.a;
        this.b = kaaVar.b;
        this.c = kaaVar.c;
        this.f = kaaVar.e;
        this.d = kaaVar.d;
    }

    public static kaa a(Context context, Executor executor) {
        return new kaa(context.getApplicationContext(), executor);
    }
}
