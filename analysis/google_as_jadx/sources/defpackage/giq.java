package defpackage;

import android.content.Intent;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: giq  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class giq implements Consumer {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ giq(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        if (this.b != 0) {
            int i = gir.a;
            ((jpp) obj).a((String) this.a, myf.ERRORTYPE_MDD_NOT_SUPPORTED);
            return;
        }
        int i2 = gir.a;
        ((Intent) this.a).getBooleanExtra("com.google.recognition.extra.ENABLE_PERSONALIZATION", true);
        ((fkm) obj).a();
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        if (this.b != 0) {
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
