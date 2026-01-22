package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lfk  reason: default package */
/* loaded from: classes.dex */
public final class lfk extends let {
    public lfk(lfi lfiVar) {
        super(lfiVar);
    }

    private void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // defpackage.lif
    public final lnq bq() {
        return lio.a;
    }

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh
    public final lnq br() {
        return lio.a;
    }

    @Override // defpackage.lgh
    public final boolean bs() {
        return false;
    }

    @Override // defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return false;
    }

    @Override // defpackage.lif, java.util.NavigableSet
    public final /* synthetic */ Iterator descendingIterator() {
        return lio.a;
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj instanceof Set) {
            return ((Set) obj).isEmpty();
        }
        return false;
    }

    @Override // defpackage.lif, java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object first() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.lhz, java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return true;
    }

    @Override // defpackage.lif, defpackage.lhz, defpackage.lgh, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final /* synthetic */ Iterator iterator() {
        return lio.a;
    }

    @Override // defpackage.let, defpackage.lif
    public final lif k() {
        return lif.Q(lmn.a);
    }

    @Override // defpackage.lif, java.util.SortedSet
    public final /* bridge */ /* synthetic */ Object last() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.let, defpackage.lif
    public final /* bridge */ /* synthetic */ lif n(Object obj, boolean z) {
        Comparable comparable = (Comparable) obj;
        return this;
    }

    @Override // defpackage.let, defpackage.lif
    public final /* bridge */ /* synthetic */ lif q(Object obj, boolean z, Object obj2, boolean z2) {
        Comparable comparable = (Comparable) obj;
        Comparable comparable2 = (Comparable) obj2;
        return this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }

    @Override // defpackage.let, defpackage.lif
    public final /* bridge */ /* synthetic */ lif t(Object obj, boolean z) {
        Comparable comparable = (Comparable) obj;
        return this;
    }

    @Override // defpackage.let, java.util.AbstractCollection
    public final String toString() {
        return "[]";
    }

    @Override // defpackage.let
    public final llu u() {
        throw new NoSuchElementException();
    }

    @Override // defpackage.lhz, defpackage.lgh
    public final lgq w() {
        int i = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.let, defpackage.lif, defpackage.lhz, defpackage.lgh
    public Object writeReplace() {
        return new lfj(this.a);
    }

    @Override // defpackage.lhz
    public final boolean x() {
        return true;
    }

    @Override // defpackage.let
    public final let d(Comparable comparable, boolean z) {
        return this;
    }

    @Override // defpackage.let
    public final let j(Comparable comparable, boolean z) {
        return this;
    }

    @Override // defpackage.let
    public final let g(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return this;
    }
}
