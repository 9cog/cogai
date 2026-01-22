package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: enw  reason: default package */
/* loaded from: classes.dex */
public final class enw {
    public final List a;

    public enw(List list) {
        ogo.e(list, "directoryStatsList");
        this.a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof enw) && ogo.i(this.a, ((enw) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DirectoryReportData(directoryStatsList=" + this.a + ")";
    }
}
