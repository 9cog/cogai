package defpackage;

import android.graphics.Typeface;
/* compiled from: PG */
/* renamed from: ux  reason: default package */
/* loaded from: classes.dex */
public final class ux implements Runnable {
    final /* synthetic */ Typeface a;
    final /* synthetic */ bdx b;

    public ux(bdx bdxVar, Typeface typeface) {
        this.b = bdxVar;
        this.a = typeface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.b.a;
        if (obj != null) {
            ((ui) obj).a(this.a);
        }
    }
}
