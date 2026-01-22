package defpackage;

import androidx.core.graphics.drawable.IconCompat;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: tv  reason: default package */
/* loaded from: classes.dex */
public final class tv {
    public final CharSequence a;
    public final IconCompat b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;

    public tv(tu tuVar) {
        this.a = tuVar.a;
        this.b = tuVar.b;
        this.c = tuVar.c;
        this.d = tuVar.d;
        this.e = tuVar.e;
        this.f = tuVar.f;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof tv)) {
            return false;
        }
        tv tvVar = (tv) obj;
        String str = this.d;
        String str2 = tvVar.d;
        if (str == null && str2 == null) {
            if (Objects.equals(Objects.toString(this.a), Objects.toString(tvVar.a)) && Objects.equals(this.c, tvVar.c)) {
                if (Objects.equals(Boolean.valueOf(this.e), Boolean.valueOf(tvVar.e))) {
                    if (Objects.equals(Boolean.valueOf(this.f), Boolean.valueOf(tvVar.f))) {
                        return true;
                    }
                }
            }
            return false;
        }
        return Objects.equals(str, str2);
    }

    public final int hashCode() {
        String str = this.d;
        if (str != null) {
            return str.hashCode();
        }
        return Objects.hash(this.a, this.c, Boolean.valueOf(this.e), Boolean.valueOf(this.f));
    }
}
