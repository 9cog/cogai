package defpackage;

import androidx.window.extensions.embedding.ActivityStack;
import java.util.List;
/* compiled from: PG */
/* renamed from: amk  reason: default package */
/* loaded from: classes.dex */
public final class amk {
    private final List a;
    private final boolean b;
    private final ActivityStack.Token c;

    public amk(List list, boolean z, ActivityStack.Token token) {
        ogo.e(list, "activitiesInProcess");
        this.a = list;
        this.b = z;
        this.c = token;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof amk)) {
            return false;
        }
        amk amkVar = (amk) obj;
        if (ogo.i(this.a, amkVar.a) && this.b == amkVar.b && ogo.i(this.c, amkVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.a.hashCode() * 31;
        ActivityStack.Token token = this.c;
        if (token != null) {
            i = token.hashCode();
        } else {
            i = 0;
        }
        return ((hashCode + a.g(this.b)) * 31) + i;
    }

    public final String toString() {
        return "ActivityStack{activitiesInProcess=" + this.a + ", isEmpty=" + this.b + ", token=" + this.c + '}';
    }
}
