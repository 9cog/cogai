package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
/* compiled from: PG */
/* renamed from: ia  reason: default package */
/* loaded from: classes.dex */
final class ia implements Runnable {
    final /* synthetic */ TextView a;
    final /* synthetic */ Typeface b;
    final /* synthetic */ int c;

    public ia(TextView textView, Typeface typeface, int i) {
        this.a = textView;
        this.b = typeface;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ic.b(this.a, this.b, this.c);
    }
}
