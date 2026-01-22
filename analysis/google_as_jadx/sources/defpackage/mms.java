package defpackage;

import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: mms  reason: default package */
/* loaded from: classes.dex */
public final class mms extends mmt {
    final /* synthetic */ mmy a;
    private int b = 0;
    private final int c;

    public mms(mmy mmyVar) {
        this.a = mmyVar;
        this.c = mmyVar.d();
    }

    @Override // defpackage.mmv
    public final byte a() {
        int i = this.b;
        if (i < this.c) {
            this.b = i + 1;
            return this.a.b(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b < this.c) {
            return true;
        }
        return false;
    }
}
