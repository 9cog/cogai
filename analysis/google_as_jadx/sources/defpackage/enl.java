package defpackage;

import android.text.TextPaint;
import android.text.style.URLSpan;
/* compiled from: PG */
/* renamed from: enl  reason: default package */
/* loaded from: classes.dex */
public final class enl extends URLSpan {
    public static final /* synthetic */ int a = 0;
    private final int b;

    public enl(String str, int i) {
        super(str);
        this.b = i;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        ogo.e(textPaint, "ds");
        super.updateDrawState(textPaint);
        textPaint.linkColor = this.b;
        textPaint.setUnderlineText(false);
    }
}
