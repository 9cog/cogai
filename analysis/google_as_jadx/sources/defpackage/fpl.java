package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: fpl  reason: default package */
/* loaded from: classes.dex */
public final class fpl extends fps {
    private volatile transient String f;

    public fpl(Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5) {
        super(optional, optional2, optional3, optional4, optional5);
    }

    @Override // defpackage.fps
    public final String toString() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    String obj = this.a.toString();
                    String obj2 = this.b.toString();
                    String obj3 = this.c.toString();
                    String obj4 = this.d.toString();
                    String obj5 = this.e.toString();
                    this.f = "EntitySuggestion{intent=" + obj + ", pendingIntent=" + obj2 + ", icon=" + obj3 + ", intentType=" + obj4 + ", description=" + obj5 + "}";
                    if (this.f == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.f;
    }
}
