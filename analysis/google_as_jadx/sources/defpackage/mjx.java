package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: mjx  reason: default package */
/* loaded from: classes.dex */
public final class mjx {
    public final boolean a;
    public final Object b;
    public final Object c;

    private mjx(kzx kzxVar, boolean z, kyt kytVar) {
        this.c = kzxVar;
        this.a = z;
        this.b = kytVar;
    }

    public static mjx e(char c) {
        return new mjx(new kzu(new kyn(c), 1));
    }

    public static mjx f(String str) {
        boolean z;
        if (str.length() != 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ab(z, "The separator may not be the empty string.");
        if (str.length() == 1) {
            return e(str.charAt(0));
        }
        return new mjx(new kzu(str, 0));
    }

    public static mjx g(String str) {
        kzc kzcVar = new kzc(Pattern.compile(str));
        hgz.af(!((Matcher) kzcVar.a("").a).matches(), "The pattern may not match the empty string: %s", kzcVar);
        return new mjx(new kzu(kzcVar, 2));
    }

    public final Iterable a(CharSequence charSequence) {
        hgz.at(charSequence);
        return new kzw(this, charSequence);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [kzx, java.lang.Object] */
    public final Iterator b(CharSequence charSequence) {
        return this.c.a(this, charSequence);
    }

    public final List c(CharSequence charSequence) {
        hgz.at(charSequence);
        Iterator b = b(charSequence);
        ArrayList arrayList = new ArrayList();
        while (b.hasNext()) {
            arrayList.add((String) b.next());
        }
        return DesugarCollections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [kzx, java.lang.Object] */
    public final mjx d() {
        return new mjx((kzx) this.c, true, (kyt) this.b);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [kzx, java.lang.Object] */
    public final mjx h() {
        kyt kytVar = kys.b;
        hgz.at(kytVar);
        return new mjx((kzx) this.c, this.a, kytVar);
    }

    public mjx(mjz mjzVar, kzi kziVar, boolean z) {
        this.c = mjzVar;
        this.b = kziVar;
        this.a = z;
    }

    public mjx(mkx mkxVar, kzi kziVar, boolean z) {
        this.b = mkxVar;
        this.c = kziVar;
        this.a = z;
    }

    private mjx(kzx kzxVar) {
        this(kzxVar, false, kyq.a);
    }
}
