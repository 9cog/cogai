package defpackage;

import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: bdg  reason: default package */
/* loaded from: classes.dex */
public final class bdg implements bcw {
    public final String a;
    public final List b;
    public final boolean c;

    public bdg(String str, List list, boolean z) {
        this.a = str;
        this.b = list;
        this.c = z;
    }

    @Override // defpackage.bcw
    public final bak a(azw azwVar, azj azjVar, bdl bdlVar) {
        return new bal(azwVar, bdlVar, this, azjVar);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.b.toArray());
        return "ShapeGroup{name='" + this.a + "' Shapes: " + arrays + "}";
    }
}
