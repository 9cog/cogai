package defpackage;

import android.os.Bundle;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: miy  reason: default package */
/* loaded from: classes.dex */
public final class miy {
    public final String a;
    public final float b;
    public final Bundle c;
    public final int d;
    public final int e;

    public miy(String str, Float f, int i, int i2, Bundle bundle) {
        hgz.at(str);
        this.a = str;
        hgz.at(f);
        this.b = f.floatValue();
        this.c = bundle;
        this.d = i;
        this.e = i2;
    }

    public final String toString() {
        return String.format(Locale.US, "Entity {type=%s, score=%s, start=%s, end=%s, extras=%s}", this.a, Float.valueOf(this.b), Integer.valueOf(this.d), Integer.valueOf(this.e), this.c);
    }
}
