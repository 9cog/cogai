package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: ajo  reason: default package */
/* loaded from: classes.dex */
public final class ajo {
    public String a;
    public ajn b;
    public boolean c;
    public boolean d;
    private final Context e;

    public ajo(Context context) {
        ogo.e(context, "context");
        this.e = context;
    }

    public final ajp a() {
        String str;
        ajn ajnVar = this.b;
        if (ajnVar != null) {
            if (this.c && ((str = this.a) == null || str.length() == 0)) {
                throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
            }
            return new ajp(this.e, this.a, ajnVar, this.c, this.d);
        }
        throw new IllegalArgumentException("Must set a callback to create the configuration.");
    }
}
