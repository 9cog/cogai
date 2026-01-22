package defpackage;

import java.util.AbstractSet;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ocx  reason: default package */
/* loaded from: classes.dex */
public abstract class ocx extends AbstractSet implements Set, oha {
    public abstract int a();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return a();
    }
}
