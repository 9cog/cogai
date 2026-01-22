package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: frw  reason: default package */
/* loaded from: classes.dex */
public final class frw {
    public List a;
    public long b;
    public boolean c;
    public String d;

    public frw() {
    }

    public frw(Bundle bundle) {
        if (bundle.containsKey("feedback")) {
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("feedback");
            if (parcelableArrayList == null) {
                this.a = null;
            } else {
                this.a = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.a.add(null);
                    } else {
                        this.a.add(new frv(bundle2));
                    }
                }
            }
        }
        if (bundle.containsKey("screenSessionId")) {
            this.b = bundle.getLong("screenSessionId");
        }
        if (!bundle.containsKey("overviewSessionId")) {
            this.c = false;
            return;
        }
        this.c = true;
        this.d = bundle.getString("overviewSessionId");
    }
}
