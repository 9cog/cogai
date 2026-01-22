package defpackage;

import android.content.ComponentName;
/* compiled from: PG */
/* renamed from: fvg  reason: default package */
/* loaded from: classes.dex */
public final class fvg extends fvj {
    public final String a;
    public final ComponentName b;

    public fvg(String str, ComponentName componentName) {
        ogo.e(str, "id");
        ogo.e(componentName, "componentName");
        this.a = str;
        this.b = componentName;
    }

    @Override // defpackage.fvj
    public final String a() {
        return this.a;
    }

    @Override // defpackage.fvj
    public final boolean b() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fvg)) {
            return false;
        }
        fvg fvgVar = (fvg) obj;
        if (ogo.i(this.a, fvgVar.a) && ogo.i(this.b, fvgVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        return "ConversationSessionId(id=" + this.a + ", componentName=" + this.b + ")";
    }
}
