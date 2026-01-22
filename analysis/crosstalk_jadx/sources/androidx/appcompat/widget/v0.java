package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
/* loaded from: classes.dex */
final class v0 {

    /* renamed from: a  reason: collision with root package name */
    private TextView f1394a;

    /* renamed from: b  reason: collision with root package name */
    private TextClassifier f1395b;

    /* loaded from: classes.dex */
    private static final class a {
        static TextClassifier a(TextView textView) {
            Object systemService;
            systemService = textView.getContext().getSystemService(TextClassificationManager.class);
            TextClassificationManager textClassificationManager = (TextClassificationManager) systemService;
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v0(TextView textView) {
        this.f1394a = (TextView) w0.h.k(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1395b;
        return textClassifier == null ? a.a(this.f1394a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f1395b = textClassifier;
    }
}
