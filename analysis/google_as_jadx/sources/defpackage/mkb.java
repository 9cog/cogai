package defpackage;

import android.content.Context;
import android.view.textclassifier.TextClassificationManager;
import java.util.WeakHashMap;
/* compiled from: PG */
/* renamed from: mkb  reason: default package */
/* loaded from: classes.dex */
public final class mkb {
    public static final Object a = new Object();
    public static final WeakHashMap b = new WeakHashMap();
    public final mkd c;

    public mkb(Context context) {
        this.c = new mjm(context, ((TextClassificationManager) context.getSystemService("textclassification")).getTextClassifier());
    }
}
