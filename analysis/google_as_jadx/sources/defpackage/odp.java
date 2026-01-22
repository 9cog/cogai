package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: odp  reason: default package */
/* loaded from: classes.dex */
public final class odp extends odr implements Iterator, ogz {
    public odp(odt odtVar) {
        super(odtVar);
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        a();
        odt odtVar = this.a;
        int i = this.b;
        if (i < odtVar.e) {
            this.b = i + 1;
            this.c = i;
            odq odqVar = new odq(odtVar, i);
            b();
            return odqVar;
        }
        throw new NoSuchElementException();
    }
}
