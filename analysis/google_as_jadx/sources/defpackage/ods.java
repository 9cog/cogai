package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
/* compiled from: PG */
/* renamed from: ods  reason: default package */
/* loaded from: classes.dex */
public final class ods extends odr implements Iterator, ogz {
    private final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ods(odt odtVar, int i, byte[] bArr) {
        super(odtVar);
        this.d = i;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.d != 0) {
            a();
            int i = this.b;
            odt odtVar = this.a;
            if (i < odtVar.e) {
                this.b = i + 1;
                this.c = i;
                Object obj = odtVar.b[i];
                b();
                return obj;
            }
            throw new NoSuchElementException();
        }
        a();
        int i2 = this.b;
        odt odtVar2 = this.a;
        if (i2 < odtVar2.e) {
            this.b = i2 + 1;
            this.c = i2;
            Object[] objArr = odtVar2.c;
            ogo.b(objArr);
            Object obj2 = objArr[this.c];
            b();
            return obj2;
        }
        throw new NoSuchElementException();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ods(odt odtVar, int i) {
        super(odtVar);
        this.d = i;
    }
}
