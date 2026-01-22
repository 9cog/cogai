package defpackage;

import java.util.Arrays;
import java.util.List;
/* compiled from: PG */
/* renamed from: bcu  reason: default package */
/* loaded from: classes.dex */
public abstract class bcu implements bct {
    public final List a;

    public bcu(List list) {
        this.a = list;
    }

    @Override // defpackage.bct
    public final List b() {
        return this.a;
    }

    @Override // defpackage.bct
    public final boolean c() {
        if (this.a.isEmpty()) {
            return true;
        }
        if (this.a.size() == 1 && ((bfy) this.a.get(0)).e()) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.a.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.a.toArray()));
        }
        return sb.toString();
    }
}
