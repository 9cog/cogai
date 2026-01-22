package defpackage;

import android.os.Bundle;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: mky  reason: default package */
/* loaded from: classes.dex */
public final class mky {
    public final int a;
    public final int b;
    public final mja c;
    public final String d;
    public final mka e;
    public final Bundle f;

    public mky(int i, int i2, mja mjaVar, String str, mka mkaVar, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = mjaVar;
        this.d = str;
        this.e = mkaVar;
        this.f = bundle;
    }

    public final String toString() {
        return String.format(Locale.US, "TextSelection {id=%s, startIndex=%d, endIndex=%d, entities=%s}", this.d, Integer.valueOf(this.a), Integer.valueOf(this.b), this.c);
    }
}
