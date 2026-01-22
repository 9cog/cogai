package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: fsq  reason: default package */
/* loaded from: classes.dex */
public final class fsq {
    public boolean a;
    public List b;
    public boolean c;
    public String d;
    public boolean e;
    public List f;

    public fsq() {
    }

    public final void a(List list) {
        boolean z;
        this.f = list;
        if (list != null) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
    }

    public final void b(List list) {
        this.b = list;
        this.a = true;
    }

    public final void c(String str) {
        boolean z;
        this.d = str;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    public fsq(Bundle bundle) {
        if (bundle.containsKey("rects")) {
            this.a = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("rects");
            if (parcelableArrayList == null) {
                this.b = null;
            } else {
                this.b = new ArrayList(parcelableArrayList.size());
                int size = parcelableArrayList.size();
                for (int i = 0; i < size; i++) {
                    Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                    if (bundle2 == null) {
                        this.b.add(null);
                    } else {
                        this.b.add(new fsn(bundle2));
                    }
                }
            }
        } else {
            this.a = false;
        }
        if (bundle.containsKey("selectionId")) {
            this.c = true;
            this.d = bundle.getString("selectionId");
        } else {
            this.c = false;
        }
        if (!bundle.containsKey("rectIndices")) {
            this.e = false;
            return;
        }
        this.e = true;
        this.f = bundle.getIntegerArrayList("rectIndices");
    }
}
