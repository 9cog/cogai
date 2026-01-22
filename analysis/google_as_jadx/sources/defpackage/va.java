package defpackage;

import j$.util.Objects;
import java.util.List;
/* compiled from: PG */
/* renamed from: va  reason: default package */
/* loaded from: classes.dex */
final class va {
    final String a;
    final String b;
    final List c;

    public va(String str, String str2, List list) {
        this.a = str;
        this.b = str2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof va)) {
            return false;
        }
        va vaVar = (va) obj;
        if (Objects.equals(this.a, vaVar.a) && Objects.equals(this.b, vaVar.b) && Objects.equals(this.c, vaVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c);
    }
}
