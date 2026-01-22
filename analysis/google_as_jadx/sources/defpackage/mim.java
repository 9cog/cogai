package defpackage;

import android.os.Bundle;
import j$.util.DesugarCollections;
import java.util.List;
/* compiled from: PG */
/* renamed from: mim  reason: default package */
/* loaded from: classes.dex */
public final class mim {
    public mkc a;
    public List b;
    public Bundle c;
    private final List d;
    private int e = -1;

    public mim(List list) {
        hgz.at(list);
        this.d = list;
    }

    public final min a() {
        List unmodifiableList;
        List unmodifiableList2 = DesugarCollections.unmodifiableList(this.d);
        mkc mkcVar = this.a;
        if (mkcVar == null) {
            mkcVar = new mkc(null, null, true);
        }
        mkc mkcVar2 = mkcVar;
        int i = this.e;
        List list = this.b;
        if (list == null) {
            int i2 = lgq.d;
            unmodifiableList = lmc.a;
        } else {
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        List list2 = unmodifiableList;
        Bundle bundle = this.c;
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        return new min(unmodifiableList2, mkcVar2, i, list2, bundle);
    }

    public final void b(int i) {
        if (i >= -1) {
            this.e = i;
            return;
        }
        throw new IllegalArgumentException("maxSuggestions has to be greater than or equal to -1.");
    }
}
