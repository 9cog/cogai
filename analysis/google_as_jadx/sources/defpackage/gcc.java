package defpackage;
/* compiled from: PG */
/* renamed from: gcc  reason: default package */
/* loaded from: classes.dex */
public final class gcc {
    public final msg a;
    public final msg b;

    public gcc() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof gcc) {
            gcc gccVar = (gcc) obj;
            msg msgVar = this.a;
            if (msgVar != null ? msgVar.equals(gccVar.a) : gccVar.a == null) {
                msg msgVar2 = this.b;
                if (msgVar2 != null ? msgVar2.equals(gccVar.b) : gccVar.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        msg msgVar = this.a;
        int i = 0;
        if (msgVar == null) {
            hashCode = 0;
        } else {
            hashCode = msgVar.hashCode();
        }
        msg msgVar2 = this.b;
        if (msgVar2 != null) {
            i = msgVar2.hashCode();
        }
        return (((hashCode ^ 1000003) * 1000003) ^ i) * 1000003;
    }

    public final String toString() {
        msg msgVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(msgVar);
        return "ScreenProcessorOps{parseContents=" + valueOf + ", classifySelections=" + valueOf2 + ", suggestSelections=null}";
    }

    public gcc(msg msgVar, msg msgVar2) {
        this.a = msgVar;
        this.b = msgVar2;
    }
}
