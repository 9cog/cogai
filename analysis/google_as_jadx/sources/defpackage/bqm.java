package defpackage;

import android.view.autofill.AutofillId;
/* compiled from: PG */
/* renamed from: bqm  reason: default package */
/* loaded from: classes.dex */
public final class bqm extends bqi {
    private volatile transient String b;
    private volatile transient int c;
    private volatile transient boolean d;

    public bqm(AutofillId autofillId) {
        super(autofillId);
    }

    @Override // defpackage.bqi
    public final String b() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.b = this.a.toString();
                    if (this.b == null) {
                        throw new NullPointerException("asString() cannot return null");
                    }
                }
            }
        }
        return this.b;
    }

    @Override // defpackage.bqi
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof bqm) && hashCode() == obj.hashCode()) {
            if (this == obj || ((obj instanceof bqi) && this.a.equals(((bqi) obj).a))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.bqi
    public final int hashCode() {
        if (!this.d) {
            synchronized (this) {
                if (!this.d) {
                    this.c = this.a.hashCode() ^ 1000003;
                    this.d = true;
                }
            }
        }
        return this.c;
    }
}
