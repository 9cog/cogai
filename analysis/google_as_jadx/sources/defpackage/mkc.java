package defpackage;

import android.view.textclassifier.TextClassifier;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: mkc  reason: default package */
/* loaded from: classes.dex */
public final class mkc {
    private final List a;
    private final List b;
    private final List c;
    private final boolean d;

    public mkc(Collection collection, Collection collection2, boolean z) {
        List arrayList;
        List arrayList2;
        if (collection == null) {
            arrayList = Collections.emptyList();
        } else {
            arrayList = new ArrayList(collection);
        }
        this.c = arrayList;
        this.b = Collections.emptyList();
        if (collection2 == null) {
            int i = lgq.d;
            arrayList2 = lmc.a;
        } else {
            arrayList2 = new ArrayList(collection2);
        }
        this.a = arrayList2;
        this.d = z;
    }

    public final TextClassifier.EntityConfig a() {
        return new TextClassifier.EntityConfig.Builder().setIncludedTypes(this.c).setExcludedTypes(this.b).setHints(this.a).includeTypesFromTextClassifier(this.d).build();
    }

    public final Collection b(Collection collection) {
        pv pvVar = new pv();
        if (this.d && collection != null) {
            pvVar.addAll(collection);
        }
        pvVar.addAll(this.c);
        pvVar.removeAll(this.b);
        return DesugarCollections.unmodifiableCollection(pvVar);
    }
}
