package defpackage;

import android.os.Bundle;
import j$.util.DesugarCollections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
/* compiled from: PG */
/* renamed from: mkw  reason: default package */
/* loaded from: classes.dex */
public final class mkw {
    public static final /* synthetic */ int d = 0;
    public final CharSequence a;
    public final List b;
    public final Bundle c;

    static {
        Executors.newFixedThreadPool(1);
        new mji();
    }

    public mkw(CharSequence charSequence, List list, Bundle bundle) {
        this.a = charSequence;
        this.b = DesugarCollections.unmodifiableList(list);
        this.c = bundle;
    }

    public final String toString() {
        return String.format(Locale.US, "TextLinks{fullText=%s, links=%s}", this.a, this.b);
    }
}
