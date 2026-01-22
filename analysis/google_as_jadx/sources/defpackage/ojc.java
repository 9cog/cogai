package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* compiled from: PG */
/* renamed from: ojc  reason: default package */
/* loaded from: classes.dex */
public final class ojc {
    private static final AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(ojc.class, Object.class, "a");
    public volatile Object a;
    private final ogl c;

    public ojc(Object obj, ogl oglVar) {
        this.c = oglVar;
        this.a = obj;
    }

    public final Object a(Object obj) {
        Object andSet = b.getAndSet(this, obj);
        if (this.c != ojd.a) {
            Objects.toString(obj);
            Objects.toString(andSet);
        }
        return andSet;
    }

    public final void b(Object obj) {
        b.lazySet(this, obj);
        if (this.c != ojd.a) {
            Objects.toString(obj);
        }
    }

    public final void c(Object obj) {
        this.a = obj;
        if (this.c != ojd.a) {
            Objects.toString(obj);
        }
    }

    public final boolean d(Object obj, Object obj2) {
        boolean h = a.h(b, this, obj, obj2);
        if (h && this.c != ojd.a) {
            Objects.toString(obj);
            Objects.toString(obj2);
            return true;
        }
        return h;
    }

    public final String toString() {
        return String.valueOf(this.a);
    }
}
