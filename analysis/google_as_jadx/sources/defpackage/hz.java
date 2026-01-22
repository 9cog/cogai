package defpackage;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hz  reason: default package */
/* loaded from: classes.dex */
public final class hz extends ui {
    final /* synthetic */ int a;
    final /* synthetic */ int b;
    final /* synthetic */ WeakReference c;
    final /* synthetic */ ic d;

    public hz(ic icVar, int i, int i2, WeakReference weakReference) {
        this.d = icVar;
        this.a = i;
        this.b = i2;
        this.c = weakReference;
    }

    @Override // defpackage.ui
    public final void a(Typeface typeface) {
        boolean z;
        int i = this.a;
        if (i != -1) {
            if ((this.b & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            typeface = Typeface.create(typeface, i, z);
        }
        ic icVar = this.d;
        WeakReference weakReference = this.c;
        if (icVar.c) {
            icVar.b = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new ia(textView, typeface, icVar.a));
                } else {
                    ic.b(textView, typeface, icVar.a);
                }
            }
        }
    }

    @Override // defpackage.ui
    public final void b() {
    }
}
