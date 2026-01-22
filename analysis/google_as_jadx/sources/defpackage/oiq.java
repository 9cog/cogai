package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: oiq  reason: default package */
/* loaded from: classes.dex */
final class oiq implements Serializable {
    private static final long serialVersionUID = 0;
    private final String a;
    private final int b;

    public oiq(String str, int i) {
        ogo.e(str, "pattern");
        this.a = str;
        this.b = i;
    }

    private final Object readResolve() {
        Pattern compile = Pattern.compile(this.a, this.b);
        ogo.d(compile, "compile(...)");
        return new oir(compile);
    }
}
