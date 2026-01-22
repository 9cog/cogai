package defpackage;

import android.graphics.Paint;
import android.widget.TextView;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: ib  reason: default package */
/* loaded from: classes.dex */
final class ib {
    public static final pz a = new pz(30);
    public static Paint b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(TextView textView, String str) {
        if (Objects.equals(textView.getFontVariationSettings(), str)) {
            textView.setFontVariationSettings("");
        }
        textView.setFontVariationSettings(str);
    }
}
