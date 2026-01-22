package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextLinks;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: ecg  reason: default package */
/* loaded from: classes.dex */
public final class ecg implements ebz {
    public static final lph a = flq.a;
    public final Context b;
    private final hdy c;

    public ecg(Context context, hdy hdyVar) {
        this.c = hdyVar;
        this.b = context;
    }

    @Override // defpackage.ebz
    public final void a(final ClipData clipData) {
        if (((ecb) this.c.f()).a) {
            dwy.f(new Runnable() { // from class: ecf
                @Override // java.lang.Runnable
                public final void run() {
                    CharSequence text;
                    ecg ecgVar = ecg.this;
                    TextClassifier createTextClassificationSession = ((TextClassificationManager) ecgVar.b.getSystemService(TextClassificationManager.class)).createTextClassificationSession(new TextClassificationContext.Builder(ecgVar.b.getPackageName(), "AiAiClipboardListener").build());
                    ((lpe) ecg.a.l().j("com/google/android/apps/miphone/aiai/common/clipboard/impl/ClipDataProcessorImpl", "process", 48, "ClipDataProcessorImpl.java")).s("Analyzing clipboard");
                    ClipData clipData2 = clipData;
                    try {
                        try {
                            if (clipData2.getItemCount() > 0 && (text = clipData2.getItemAt(0).getText()) != null) {
                                createTextClassificationSession.classifyText(new TextClassification.Request.Builder(text, 0, text.length()).build());
                                TextLinks.Request.Builder builder = new TextLinks.Request.Builder(text);
                                lhz lhzVar = dyn.a;
                                createTextClassificationSession.generateLinks(builder.setEntityConfig(dyn.a(lmi.a)).build());
                            }
                        } catch (RuntimeException e) {
                            ((lpe) ((lpe) ecg.a.h()).j("com/google/android/apps/miphone/aiai/common/clipboard/impl/ClipDataProcessorImpl", "process", 64, "ClipDataProcessorImpl.java")).v("Couldn't parse the clip data:\n%s", Arrays.toString(e.getStackTrace()));
                        }
                    } finally {
                        createTextClassificationSession.destroy();
                    }
                }
            });
        }
    }
}
