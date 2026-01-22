package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: hne  reason: default package */
/* loaded from: classes.dex */
public final class hne {
    private static final hne a = new hne();
    private ico b = null;

    public static ico b(Context context) {
        return a.a(context);
    }

    public final synchronized ico a(Context context) {
        if (this.b == null) {
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.b = new ico((Object) context);
        }
        return this.b;
    }
}
