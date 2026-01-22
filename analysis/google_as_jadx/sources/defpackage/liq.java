package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PG */
/* renamed from: liq  reason: default package */
/* loaded from: classes.dex */
public final class liq implements Iterator {
    public static final liq a;
    private static final /* synthetic */ liq[] b;

    static {
        liq liqVar = new liq();
        a = liqVar;
        b = new liq[]{liqVar};
    }

    private liq() {
    }

    public static liq[] values() {
        return (liq[]) b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        hgz.R(false);
    }
}
