package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: nka  reason: default package */
/* loaded from: classes.dex */
public final class nka implements Comparator {
    final /* synthetic */ nkb a;

    public nka(nkb nkbVar) {
        this.a = nkbVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.a.a(obj);
        this.a.a(obj2);
        return obj.getClass().getName().compareTo(obj2.getClass().getName());
    }
}
