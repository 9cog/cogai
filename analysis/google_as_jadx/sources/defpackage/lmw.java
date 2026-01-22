package defpackage;

import java.util.AbstractSet;
import java.util.Collection;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lmw  reason: default package */
/* loaded from: classes.dex */
public abstract class lmw extends AbstractSet {
    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        return hie.w(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        hgz.at(collection);
        return super.retainAll(collection);
    }
}
