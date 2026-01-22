package defpackage;

import android.os.Looper;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: mkd  reason: default package */
/* loaded from: classes.dex */
public class mkd {
    public static final mkd b = new mkd();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return;
        }
        throw new IllegalStateException("Must not be on main thread");
    }

    public mka a(mjz mjzVar) {
        e();
        return mka.a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.CharSequence, java.lang.Object] */
    public mkw b(mpe mpeVar) {
        e();
        String charSequence = mpeVar.b.toString();
        hgz.at(charSequence);
        return mgb.p(charSequence, new ArrayList(), null);
    }

    public mio c(min minVar) {
        e();
        int i = lgq.d;
        return mio.a(lmc.a).a();
    }

    public mky d(mkx mkxVar) {
        boolean z;
        e();
        pt ptVar = new pt();
        int i = mkxVar.b;
        boolean z2 = true;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        int i2 = mkxVar.c;
        if (i2 <= i) {
            z2 = false;
        }
        hgz.aa(z2);
        return mgb.n(i, i2, ptVar, null, null, null);
    }
}
