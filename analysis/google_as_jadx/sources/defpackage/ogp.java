package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: ogp  reason: default package */
/* loaded from: classes.dex */
public class ogp implements Serializable, ogm {
    private final int a;

    public ogp(int i) {
        this.a = i;
    }

    @Override // defpackage.ogm
    public final int i() {
        return this.a;
    }

    public final String toString() {
        int i = ogx.a;
        String k = ogo.k(this);
        ogo.d(k, "renderLambdaToString(...)");
        return k;
    }
}
