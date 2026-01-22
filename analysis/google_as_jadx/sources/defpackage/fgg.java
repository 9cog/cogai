package defpackage;

import android.util.Range;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fgg  reason: default package */
/* loaded from: classes.dex */
final class fgg extends ogp implements oft {
    final /* synthetic */ Range a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgg(Range range) {
        super(1);
        this.a = range;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Instant instant = (Instant) obj;
        ogo.e(instant, "it");
        return Boolean.valueOf(this.a.contains((Range) instant));
    }
}
