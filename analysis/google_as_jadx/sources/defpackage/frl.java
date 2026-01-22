package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: frl  reason: default package */
/* loaded from: classes.dex */
public final class frl {
    public boolean a;
    public List b;
    public boolean c;
    public List d;
    public boolean e;
    public String f;
    public int g;
    public boolean h;
    public List i;

    public frl() {
    }

    public final void a(List list) {
        this.b = list;
        this.a = true;
    }

    public final void b(List list) {
        this.d = list;
        this.c = true;
    }

    public frl(Bundle bundle) {
        if (bundle.containsKey("contentRects")) {
            this.a = true;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("contentRects");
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
        if (bundle.containsKey("selections")) {
            this.c = true;
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("selections");
            if (parcelableArrayList2 == null) {
                this.d = null;
            } else {
                this.d = new ArrayList(parcelableArrayList2.size());
                int size2 = parcelableArrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Bundle bundle3 = (Bundle) parcelableArrayList2.get(i2);
                    if (bundle3 == null) {
                        this.d.add(null);
                    } else {
                        this.d.add(new fro(bundle3));
                    }
                }
            }
        } else {
            this.c = false;
        }
        if (bundle.containsKey("text")) {
            this.e = true;
            this.f = bundle.getString("text");
        } else {
            this.e = false;
        }
        if (bundle.containsKey("numLines")) {
            this.g = bundle.getInt("numLines");
        }
        if (!bundle.containsKey("searchSuggestions")) {
            this.h = false;
            return;
        }
        this.h = true;
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList("searchSuggestions");
        if (parcelableArrayList3 == null) {
            this.i = null;
            return;
        }
        this.i = new ArrayList(parcelableArrayList3.size());
        int size3 = parcelableArrayList3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            Bundle bundle4 = (Bundle) parcelableArrayList3.get(i3);
            if (bundle4 == null) {
                this.i.add(null);
            } else {
                this.i.add(new frn(bundle4));
            }
        }
    }
}
