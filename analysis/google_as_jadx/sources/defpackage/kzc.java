package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: kzc  reason: default package */
/* loaded from: classes.dex */
public final class kzc extends kyu implements Serializable {
    private static final long serialVersionUID = 0;
    private final Pattern a;

    public kzc(Pattern pattern) {
        hgz.at(pattern);
        this.a = pattern;
    }

    @Override // defpackage.kyu
    public final bdy a(CharSequence charSequence) {
        return new bdy(this.a.matcher(charSequence));
    }

    public final String toString() {
        return this.a.toString();
    }
}
