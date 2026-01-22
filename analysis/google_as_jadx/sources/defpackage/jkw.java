package defpackage;

import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import java.util.Collection;
import java.util.Locale;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: jkw  reason: default package */
/* loaded from: classes.dex */
public final class jkw {
    public final Locale a;
    public final int b;
    public final lhz c;
    public final lgy d;
    public final long e;
    public final kzi f;
    public final kzi g;
    public final int h;

    public jkw() {
        throw null;
    }

    public static final String a(Collection collection) {
        return (String) Collection.EL.stream(collection).map(new Function() { // from class: jkt
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((jkw) obj).b();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.joining(", "));
    }

    public static jkw e(String str, int i, lhz lhzVar, lgy lgyVar, long j) {
        Locale forLanguageTag = Locale.forLanguageTag(str);
        kyi kyiVar = kyi.a;
        return new jkw(forLanguageTag, i, 2, lhzVar, lgyVar, j, kyiVar, kyiVar);
    }

    public final String b() {
        return String.format(Locale.US, "%s_v%d", this.a.toLanguageTag(), Integer.valueOf(this.b));
    }

    public final boolean c() {
        if (this.h != 2) {
            return false;
        }
        return true;
    }

    public final boolean d(jkw jkwVar) {
        if (this.a.equals(jkwVar.a) && this.b == jkwVar.b) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jkw) {
            jkw jkwVar = (jkw) obj;
            if (this.a.equals(jkwVar.a) && this.b == jkwVar.b && this.h == jkwVar.h && this.c.equals(jkwVar.c) && hie.L(this.d, jkwVar.d) && this.e == jkwVar.e && this.f.equals(jkwVar.f) && this.g.equals(jkwVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.h;
        a.J(i);
        int hashCode = ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ i) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode();
        long j = this.e;
        return this.g.hashCode() ^ (((((hashCode * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        String str;
        int i = this.h;
        String obj = this.a.toString();
        if (i != 1) {
            if (i != 2) {
                str = "SYSTEM_PARTITION";
            } else {
                str = "ZIPFILE_DOWNLOAD";
            }
        } else {
            str = "UNKNOWN";
        }
        int i2 = this.b;
        lhz lhzVar = this.c;
        lgy lgyVar = this.d;
        long j = this.e;
        kzi kziVar = this.f;
        kzi kziVar2 = this.g;
        String obj2 = lhzVar.toString();
        String obj3 = lgyVar.toString();
        String obj4 = kziVar.toString();
        String obj5 = kziVar2.toString();
        return "LanguagePackDescriptor{locale=" + obj + ", version=" + i2 + ", installType=" + str + ", applicationDomains=" + obj2 + ", featuresForDomains=" + obj3 + ", sizeBytes=" + j + ", zipfileParams=" + obj4 + ", readOnlyParams=" + obj5 + "}";
    }

    public jkw(Locale locale, int i, int i2, lhz lhzVar, lgy lgyVar, long j, kzi kziVar, kzi kziVar2) {
        if (locale == null) {
            throw new NullPointerException("Null locale");
        }
        this.a = locale;
        this.b = i;
        this.h = i2;
        if (lhzVar != null) {
            this.c = lhzVar;
            if (lgyVar != null) {
                this.d = lgyVar;
                this.e = j;
                this.f = kziVar;
                this.g = kziVar2;
                return;
            }
            throw new NullPointerException("Null featuresForDomains");
        }
        throw new NullPointerException("Null applicationDomains");
    }
}
