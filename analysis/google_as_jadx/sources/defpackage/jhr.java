package defpackage;

import android.content.Context;
import java.util.Map;
/* compiled from: PG */
/* renamed from: jhr  reason: default package */
/* loaded from: classes.dex */
public final class jhr {
    public static final Object a = new Object();
    public static volatile Map b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final int g;

    public jhr(Context context, jhs jhsVar) {
        String str;
        if (jhsVar.c) {
            String str2 = jhsVar.b;
            int i = jgt.a;
            if (!str2.contains("#")) {
                str = str2 + "#" + context.getPackageName();
            } else {
                throw new IllegalArgumentException("The passed in package cannot already have a subpackage: ".concat(String.valueOf(str2)));
            }
        } else {
            str = jhsVar.b;
        }
        this.c = str;
        int F = dor.F(jhsVar.d);
        this.g = F == 0 ? 1 : F;
        this.d = jhsVar.g;
        this.e = jhsVar.e;
        this.f = jhsVar.f;
    }
}
