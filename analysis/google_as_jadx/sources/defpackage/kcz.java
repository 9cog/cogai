package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
/* compiled from: PG */
/* renamed from: kcz  reason: default package */
/* loaded from: classes.dex */
public abstract class kcz extends ac {
    public mwt a;
    protected mvt b;
    protected Integer c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle a(mwt mwtVar, Integer num, int i) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("Question", mwtVar.toByteArray());
        if (num != null) {
            bundle.putInt("DisplayLogoResId", num.intValue());
        }
        bundle.putInt("QuestionIndex", i);
        return bundle;
    }

    public abstract void aw(String str);

    /* JADX INFO: Access modifiers changed from: protected */
    public final kfm b() {
        kfm kfmVar;
        Activity b;
        Context u = u();
        ac acVar = this.D;
        if (acVar instanceof kfm) {
            return (kfm) acVar;
        }
        if (!(u instanceof kfm) || (b = (kfmVar = (kfm) u).b()) == null || b.isFinishing() || b.isDestroyed()) {
            return null;
        }
        return kfmVar;
    }

    public abstract mwe e();

    @Override // defpackage.ac
    public void g(Bundle bundle) {
        Integer num;
        super.g(bundle);
        Bundle bundle2 = this.l;
        byte[] byteArray = bundle2.getByteArray("Question");
        if (byteArray != null) {
            this.a = (mwt) kcu.c(mwt.a, byteArray);
        }
        if (bundle2.containsKey("DisplayLogoResId")) {
            num = Integer.valueOf(bundle2.getInt("DisplayLogoResId", 0));
        } else {
            num = null;
        }
        this.c = num;
        bundle2.getInt("QuestionIndex");
        byte[] byteArray2 = bundle2.getByteArray("Completion");
        if (byteArray2 != null) {
            this.b = (mvt) kcu.c(mvt.b, byteArray2);
        }
    }

    public abstract void p();

    public void o() {
    }
}
