package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fsi  reason: default package */
/* loaded from: classes.dex */
public final class fsi {
    public long a;
    public long b;
    public boolean c;
    public boolean d;
    public List e;
    public boolean f;
    public boolean g;
    public String h;
    public boolean i;
    public String j;
    public boolean k;
    public fsh l;

    public fsi() {
    }

    public fsi(Bundle bundle) {
        if (bundle.containsKey("acquisitionStartTime")) {
            this.a = bundle.getLong("acquisitionStartTime");
        }
        if (bundle.containsKey("acquisitionEndTime")) {
            this.b = bundle.getLong("acquisitionEndTime");
        }
        if (bundle.containsKey("isHomeActivity")) {
            this.c = bundle.getBoolean("isHomeActivity");
        }
        if (bundle.containsKey("windows")) {
            this.d = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("windows");
            if (parcelableArrayList == null) {
                this.e = null;
            } else {
                this.e = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.e.add(null);
                    } else {
                        this.e.add(new fsk(bundle2));
                    }
                }
            }
        } else {
            this.d = false;
        }
        if (bundle.containsKey("hasKnownIssues")) {
            this.f = bundle.getBoolean("hasKnownIssues");
        }
        if (bundle.containsKey("packageName")) {
            this.g = true;
            this.h = bundle.getString("packageName");
        } else {
            this.g = false;
        }
        if (bundle.containsKey("activityClassName")) {
            this.i = true;
            this.j = bundle.getString("activityClassName");
        } else {
            this.i = false;
        }
        if (!bundle.containsKey("insetsRect")) {
            this.k = false;
            return;
        }
        this.k = true;
        Bundle bundle3 = bundle.getBundle("insetsRect");
        if (bundle3 == null) {
            this.l = null;
        } else {
            this.l = new fsh(bundle3);
        }
    }
}
