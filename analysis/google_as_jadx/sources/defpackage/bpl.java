package defpackage;

import android.app.Person;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import j$.time.ZonedDateTime;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: bpl  reason: default package */
/* loaded from: classes.dex */
public final class bpl {
    public static final Person a;
    public final CharSequence b;
    public final Person c;
    public final ZonedDateTime d;
    public final Bundle e;
    public final Object f;

    static {
        tv tvVar = mik.a;
        a = new Person.Builder().setName(tvVar.a).setIcon((Icon) Optional.ofNullable(tvVar.b).map(new Function() { // from class: bpk
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((IconCompat) obj).b();
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(null)).setUri(tvVar.c).setKey(tvVar.d).setBot(tvVar.e).setImportant(tvVar.f).build();
    }

    public bpl() {
        throw null;
    }

    public static oto a() {
        oto otoVar = new oto((byte[]) null);
        otoVar.x(Bundle.EMPTY);
        return otoVar;
    }

    public final boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof bpl) {
            bpl bplVar = (bpl) obj;
            CharSequence charSequence = this.b;
            if (charSequence != null ? charSequence.equals(bplVar.b) : bplVar.b == null) {
                Person person = this.c;
                if (person != null ? person.equals(bplVar.c) : bplVar.c == null) {
                    ZonedDateTime zonedDateTime = this.d;
                    if (zonedDateTime != null ? zonedDateTime.equals(bplVar.d) : bplVar.d == null) {
                        if (this.e.equals(bplVar.e) && ((obj2 = this.f) != null ? obj2.equals(bplVar.f) : bplVar.f == null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        CharSequence charSequence = this.b;
        int i = 0;
        if (charSequence == null) {
            hashCode = 0;
        } else {
            hashCode = charSequence.hashCode();
        }
        Person person = this.c;
        if (person == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = person.hashCode();
        }
        int i2 = hashCode ^ 1000003;
        ZonedDateTime zonedDateTime = this.d;
        if (zonedDateTime == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = zonedDateTime.hashCode();
        }
        int hashCode4 = ((((((i2 * 1000003) ^ hashCode2) * 1000003) ^ hashCode3) * 1000003) ^ this.e.hashCode()) * 1000003;
        Object obj = this.f;
        if (obj != null) {
            i = obj.hashCode();
        }
        return hashCode4 ^ i;
    }

    public final String toString() {
        Object obj = this.f;
        Bundle bundle = this.e;
        ZonedDateTime zonedDateTime = this.d;
        Person person = this.c;
        String valueOf = String.valueOf(this.b);
        String valueOf2 = String.valueOf(person);
        String valueOf3 = String.valueOf(zonedDateTime);
        String valueOf4 = String.valueOf(bundle);
        String valueOf5 = String.valueOf(obj);
        return "AiaiMessage{text=" + valueOf + ", author=" + valueOf2 + ", referenceTime=" + valueOf3 + ", extras=" + valueOf4 + ", systemRepresentation=" + valueOf5 + "}";
    }

    public bpl(CharSequence charSequence, Person person, ZonedDateTime zonedDateTime, Bundle bundle, Object obj) {
        this.b = charSequence;
        this.c = person;
        this.d = zonedDateTime;
        this.e = bundle;
        this.f = obj;
    }
}
