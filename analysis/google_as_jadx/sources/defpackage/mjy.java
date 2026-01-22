package defpackage;

import android.os.Bundle;
import androidx.core.app.RemoteActionCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mjy  reason: default package */
/* loaded from: classes.dex */
public final class mjy {
    public String a;
    public Bundle b;
    private String c;
    private final List d = new ArrayList();
    private final Map e = new pt();

    public final mka a() {
        Bundle deepCopy;
        String str = this.c;
        mja mjaVar = new mja(this.e);
        String str2 = this.a;
        Bundle bundle = this.b;
        if (bundle == null) {
            deepCopy = Bundle.EMPTY;
        } else {
            deepCopy = bundle.deepCopy();
        }
        return new mka(str, this.d, mjaVar, str2, deepCopy);
    }

    public final void b(RemoteActionCompat remoteActionCompat) {
        boolean z;
        if (remoteActionCompat != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.aa(z);
        this.d.add(remoteActionCompat);
    }

    public final void c(String str, float f) {
        this.e.put(str, Float.valueOf(f));
    }

    public final void d(CharSequence charSequence) {
        String charSequence2;
        if (charSequence == null) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence.toString();
        }
        this.c = charSequence2;
    }
}
