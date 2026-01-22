package defpackage;

import android.view.ViewTreeObserver;
import android.widget.TextView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: kqz  reason: default package */
/* loaded from: classes.dex */
public final class kqz implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ TextView a;
    final /* synthetic */ kra b;

    public kqz(kra kraVar, TextView textView) {
        this.a = textView;
        this.b = kraVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.a.getViewTreeObserver().removeOnPreDrawListener(this);
        int lineCount = this.a.getLineCount();
        kra kraVar = this.b;
        if (lineCount > kraVar.e) {
            this.a.setTextSize(0, kraVar.c);
            TextView textView = this.a;
            kra kraVar2 = this.b;
            textView.setLineHeight(Math.round(kraVar2.d + kraVar2.c));
            this.a.invalidate();
            return false;
        }
        return true;
    }
}
