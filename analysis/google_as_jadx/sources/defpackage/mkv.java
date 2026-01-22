package defpackage;

import java.util.Locale;
import java.util.Map;
/* compiled from: PG */
/* renamed from: mkv  reason: default package */
/* loaded from: classes.dex */
public final class mkv {
    public final mja a;
    public final int b;
    public final int c;

    public mkv(int i, int i2, Map map) {
        hgz.aa(!map.isEmpty());
        hgz.aa(i <= i2);
        this.b = i;
        this.c = i2;
        this.a = new mja(map);
    }

    public final String toString() {
        return String.format(Locale.US, "TextLink{start=%s, end=%s, entityScores=%s}", Integer.valueOf(this.b), Integer.valueOf(this.c), this.a);
    }
}
