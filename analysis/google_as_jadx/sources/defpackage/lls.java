package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: lls  reason: default package */
/* loaded from: classes.dex */
public abstract class lls implements Comparator {
    public lls a() {
        return new lmo(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);
}
