package defpackage;

import android.content.Context;
import android.text.TextPaint;
/* compiled from: PG */
/* renamed from: kqu  reason: default package */
/* loaded from: classes.dex */
public final class kqu extends kqw {
    private final Context a;

    public kqu(Context context) {
        this.a = context;
    }

    @Override // defpackage.kqw, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        boolean z;
        super.updateDrawState(textPaint);
        if (this.a.getResources().getConfiguration().fontWeightAdjustment == 300) {
            z = true;
        } else {
            z = false;
        }
        textPaint.setFakeBoldText(z);
        textPaint.setUnderlineText(true);
    }
}
