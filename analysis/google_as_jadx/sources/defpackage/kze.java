package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: kze  reason: default package */
/* loaded from: classes.dex */
public class kze {
    public final String b;

    public kze(kze kzeVar) {
        this.b = kzeVar.b;
    }

    public static kze b(char c) {
        return new kze(String.valueOf(c));
    }

    public static final CharSequence e(Object obj) {
        Objects.requireNonNull(obj);
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        return obj.toString();
    }

    public void a(Appendable appendable, Iterator it) {
        if (it.hasNext()) {
            appendable.append(e(it.next()));
            while (it.hasNext()) {
                appendable.append(this.b);
                appendable.append(e(it.next()));
            }
        }
    }

    public final String c(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sb = new StringBuilder();
        d(sb, it);
        return sb.toString();
    }

    public final void d(StringBuilder sb, Iterator it) {
        try {
            a(sb, it);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final void f(StringBuilder sb, Iterable iterable) {
        d(sb, iterable.iterator());
    }

    public kze(String str) {
        hgz.at(str);
        this.b = str;
    }
}
