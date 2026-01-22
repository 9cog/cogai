package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import java.io.Serializable;
/* compiled from: PG */
/* renamed from: nf  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    private final /* synthetic */ int d;

    public /* synthetic */ nf(ol olVar, int i, IntentSender.SendIntentException sendIntentException, int i2) {
        this.d = i2;
        this.c = olVar;
        this.a = i;
        this.b = sendIntentException;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r2v8, types: [of, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        if (this.d != 0) {
            ol olVar = (ol) this.b;
            String str = (String) olVar.a.get(Integer.valueOf(this.a));
            if (str != null) {
                abs absVar = (abs) olVar.e.get(str);
                if (absVar != null) {
                    obj = absVar.b;
                } else {
                    obj = null;
                }
                Object obj2 = ((bdx) this.c).a;
                if (obj != null) {
                    ?? r2 = absVar.b;
                    if (olVar.d.remove(str)) {
                        r2.a(obj2);
                        return;
                    }
                    return;
                }
                olVar.g.remove(str);
                olVar.f.put(str, obj2);
                return;
            }
            return;
        }
        Intent putExtra = new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (Serializable) this.b);
        ((ol) this.c).e(this.a, 0, putExtra);
    }

    public /* synthetic */ nf(ol olVar, int i, bdx bdxVar, int i2) {
        this.d = i2;
        this.b = olVar;
        this.a = i;
        this.c = bdxVar;
    }
}
