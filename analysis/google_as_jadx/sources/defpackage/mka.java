package defpackage;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.List;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: mka  reason: default package */
/* loaded from: classes.dex */
public final class mka {
    static final mka a;
    public static final /* synthetic */ int g = 0;
    public final String b;
    public final List c;
    public final mja d;
    public final String e;
    public final Bundle f;

    static {
        IconCompat.g(new byte[0]);
        a = new mjy().a();
    }

    public mka(String str, List list, mja mjaVar, String str2, Bundle bundle) {
        this.b = str;
        this.c = list;
        this.d = mjaVar;
        this.e = str2;
        this.f = bundle;
    }

    public final String toString() {
        return String.format(Locale.US, "TextClassification {text=%s, entities=%s, actions=%s, id=%s}", this.b, this.d, this.c, this.e);
    }
}
