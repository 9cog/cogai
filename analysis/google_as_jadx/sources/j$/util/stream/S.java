package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
/* loaded from: classes2.dex */
final class S extends AbstractC0079c {
    private final L j;
    private final boolean k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public S(L l, boolean z, AbstractC0073b abstractC0073b, Spliterator spliterator) {
        super(abstractC0073b, spliterator);
        this.k = z;
        this.j = l;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final Object a() {
        CountedCompleter completer;
        AbstractC0073b abstractC0073b = this.a;
        InterfaceC0078b4 interfaceC0078b4 = (InterfaceC0078b4) this.j.d.get();
        abstractC0073b.R(this.b, interfaceC0078b4);
        Object obj = interfaceC0078b4.get();
        if (!this.k) {
            if (obj != null) {
                j$.util.concurrent.n.a(this.h, null, obj);
            }
            return null;
        } else if (obj == null) {
            return null;
        } else {
            AbstractC0091e abstractC0091e = this;
            while (true) {
                if (abstractC0091e != null) {
                    completer = abstractC0091e.getCompleter();
                    AbstractC0091e abstractC0091e2 = (AbstractC0091e) completer;
                    if (abstractC0091e2 != null && abstractC0091e2.d != abstractC0091e) {
                        i();
                        break;
                    }
                    abstractC0091e = abstractC0091e2;
                } else {
                    j$.util.concurrent.n.a(this.h, null, obj);
                    break;
                }
            }
            return obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j$.util.stream.AbstractC0091e
    public final AbstractC0091e e(Spliterator spliterator) {
        return new S(this, spliterator);
    }

    @Override // j$.util.stream.AbstractC0079c
    protected final Object j() {
        return this.j.b;
    }

    @Override // j$.util.stream.AbstractC0091e, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        CountedCompleter completer;
        if (this.k) {
            S s = (S) this.d;
            S s2 = null;
            while (true) {
                if (s != s2) {
                    Object c = s.c();
                    if (c != null && this.j.c.test(c)) {
                        f(c);
                        AbstractC0091e abstractC0091e = this;
                        while (true) {
                            if (abstractC0091e != null) {
                                completer = abstractC0091e.getCompleter();
                                AbstractC0091e abstractC0091e2 = (AbstractC0091e) completer;
                                if (abstractC0091e2 != null && abstractC0091e2.d != abstractC0091e) {
                                    i();
                                    break;
                                }
                                abstractC0091e = abstractC0091e2;
                            } else {
                                j$.util.concurrent.n.a(this.h, null, c);
                                break;
                            }
                        }
                    } else {
                        s2 = s;
                        s = (S) this.e;
                    }
                } else {
                    break;
                }
            }
        }
        super.onCompletion(countedCompleter);
    }

    S(S s, Spliterator spliterator) {
        super(s, spliterator);
        this.k = s.k;
        this.j = s.j;
    }
}
