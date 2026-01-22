package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: oio  reason: default package */
/* loaded from: classes.dex */
public final class oio implements Iterator, ogz {
    final /* synthetic */ oip a;
    private int b = -1;
    private int c;
    private int d;
    private ohj e;

    public oio(oip oipVar) {
        this.a = oipVar;
        int p = ogl.p(0, oipVar.a.length());
        this.c = p;
        this.d = p;
    }

    private final void a() {
        int i = this.d;
        int i2 = 0;
        if (i >= 0) {
            if (i > this.a.a.length()) {
                this.e = new ohj(this.c, ogy.o(this.a.a));
                this.d = -1;
            } else {
                oip oipVar = this.a;
                Object a = oipVar.b.a(oipVar.a, Integer.valueOf(this.d));
                if (a == null) {
                    this.e = new ohj(this.c, ogy.o(this.a.a));
                    this.d = -1;
                } else {
                    ocb ocbVar = (ocb) a;
                    int intValue = ((Number) ocbVar.a).intValue();
                    int intValue2 = ((Number) ocbVar.b).intValue();
                    this.e = ogl.o(this.c, intValue);
                    int i3 = intValue + intValue2;
                    this.c = i3;
                    if (intValue2 == 0) {
                        i2 = 1;
                    }
                    this.d = i3 + i2;
                }
            }
            this.b = 1;
            return;
        }
        this.b = 0;
        this.e = null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b == -1) {
            a();
        }
        if (this.b == 1) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.b == -1) {
            a();
        }
        if (this.b != 0) {
            ohj ohjVar = this.e;
            ogo.c(ohjVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.e = null;
            this.b = -1;
            return ohjVar;
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        a.b();
    }
}
