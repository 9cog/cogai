package defpackage;

import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: aiz  reason: default package */
/* loaded from: classes.dex */
public final class aiz {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public aiz(String str, Map map, Set set, Set set2) {
        ogo.e(map, "columns");
        ogo.e(set, "foreignKeys");
        this.a = str;
        this.b = map;
        this.c = set;
        this.d = set2;
    }

    public static final aiz a(ajm ajmVar, String str) {
        return wo.w(new bdx(ajmVar, (byte[]) null), str);
    }

    public final boolean equals(Object obj) {
        return wo.m(this, obj);
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final String toString() {
        return wo.i(this);
    }
}
