package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* renamed from: nvs  reason: default package */
/* loaded from: classes.dex */
final class nvs {
    final boolean a;
    final List b;
    final Collection c;
    final Collection d;
    final int e;
    final nvw f;
    final boolean g;
    final boolean h;

    public nvs(List list, Collection collection, Collection collection2, nvw nvwVar, boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        boolean z5;
        boolean z6;
        this.b = list;
        a.x(collection, "drainedSubstreams");
        this.c = collection;
        this.f = nvwVar;
        this.d = collection2;
        this.g = z;
        this.a = z2;
        this.h = z3;
        this.e = i;
        boolean z7 = false;
        if (z2 && list != null) {
            z4 = false;
        } else {
            z4 = true;
        }
        hgz.an(z4, "passThrough should imply buffer is null");
        if (z2 && nvwVar == null) {
            z5 = false;
        } else {
            z5 = true;
        }
        hgz.an(z5, "passThrough should imply winningSubstream != null");
        if (z2 && ((collection.size() != 1 || !collection.contains(nvwVar)) && (collection.size() != 0 || !nvwVar.b))) {
            z6 = false;
        } else {
            z6 = true;
        }
        hgz.an(z6, "passThrough should imply winningSubstream is drained");
        hgz.an((z && nvwVar == null) ? z7 : true, "cancelled should imply committed");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final nvs a(nvw nvwVar) {
        boolean z;
        Collection unmodifiableCollection;
        hgz.an(!this.h, "hedging frozen");
        if (this.f == null) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "already committed");
        Collection collection = this.d;
        if (collection == null) {
            unmodifiableCollection = Collections.singleton(nvwVar);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(nvwVar);
            unmodifiableCollection = DesugarCollections.unmodifiableCollection(arrayList);
        }
        return new nvs(this.b, this.c, unmodifiableCollection, this.f, this.g, this.a, this.h, this.e + 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final nvs b() {
        if (this.h) {
            return this;
        }
        return new nvs(this.b, this.c, this.d, this.f, this.g, this.a, true, this.e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final nvs c(nvw nvwVar) {
        Collection unmodifiableCollection;
        boolean z;
        boolean z2 = true;
        hgz.an(!this.a, "Already passThrough");
        if (nvwVar.b) {
            unmodifiableCollection = this.c;
        } else if (this.c.isEmpty()) {
            unmodifiableCollection = Collections.singletonList(nvwVar);
        } else {
            ArrayList arrayList = new ArrayList(this.c);
            arrayList.add(nvwVar);
            unmodifiableCollection = DesugarCollections.unmodifiableCollection(arrayList);
        }
        Collection collection = unmodifiableCollection;
        nvw nvwVar2 = this.f;
        if (nvwVar2 != null) {
            z = true;
        } else {
            z = false;
        }
        List list = this.b;
        if (z) {
            if (nvwVar2 != nvwVar) {
                z2 = false;
            }
            hgz.an(z2, "Another RPC attempt has already committed");
            list = null;
        }
        return new nvs(list, collection, this.d, this.f, this.g, z, this.h, this.e);
    }
}
