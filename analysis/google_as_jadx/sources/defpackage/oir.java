package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: oir  reason: default package */
/* loaded from: classes.dex */
public final class oir implements Serializable {
    private final Pattern a;

    public oir(Pattern pattern) {
        ogo.e(pattern, "nativePattern");
        this.a = pattern;
    }

    private final Object writeReplace() {
        String pattern = this.a.pattern();
        ogo.d(pattern, "pattern(...)");
        return new oiq(pattern, this.a.flags());
    }

    public final boolean a(CharSequence charSequence) {
        ogo.e(charSequence, "input");
        return this.a.matcher(charSequence).matches();
    }

    public final String b(CharSequence charSequence) {
        String replaceAll = this.a.matcher(charSequence).replaceAll("");
        ogo.d(replaceAll, "replaceAll(...)");
        return replaceAll;
    }

    public final String toString() {
        String pattern = this.a.toString();
        ogo.d(pattern, "toString(...)");
        return pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oir(String str) {
        this(r2);
        Pattern compile = Pattern.compile(str);
        ogo.d(compile, "compile(...)");
    }
}
