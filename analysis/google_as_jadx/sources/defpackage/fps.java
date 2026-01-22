package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: fps  reason: default package */
/* loaded from: classes.dex */
public class fps {
    public final Optional a;
    public final Optional b;
    public final Optional c;
    public final Optional d;
    public final Optional e;

    public fps() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof fps) {
            fps fpsVar = (fps) obj;
            if (this.a.equals(fpsVar.a) && this.b.equals(fpsVar.b) && this.c.equals(fpsVar.c) && this.d.equals(fpsVar.d) && this.e.equals(fpsVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
        return this.e.hashCode() ^ (((hashCode * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public String toString() {
        Optional optional = this.e;
        Optional optional2 = this.d;
        Optional optional3 = this.c;
        Optional optional4 = this.b;
        String obj = this.a.toString();
        String obj2 = optional4.toString();
        String obj3 = optional3.toString();
        String obj4 = optional2.toString();
        String obj5 = optional.toString();
        return "EntitySuggestion{intent=" + obj + ", pendingIntent=" + obj2 + ", icon=" + obj3 + ", intentType=" + obj4 + ", description=" + obj5 + "}";
    }

    public fps(Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5) {
        if (optional == null) {
            throw new NullPointerException("Null intent");
        }
        this.a = optional;
        if (optional2 != null) {
            this.b = optional2;
            if (optional3 != null) {
                this.c = optional3;
                if (optional4 != null) {
                    this.d = optional4;
                    if (optional5 != null) {
                        this.e = optional5;
                        return;
                    }
                    throw new NullPointerException("Null description");
                }
                throw new NullPointerException("Null intentType");
            }
            throw new NullPointerException("Null icon");
        }
        throw new NullPointerException("Null pendingIntent");
    }
}
