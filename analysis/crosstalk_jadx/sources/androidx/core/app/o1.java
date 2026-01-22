package androidx.core.app;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.Person;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;
/* loaded from: classes.dex */
public class o1 {

    /* renamed from: a  reason: collision with root package name */
    CharSequence f3155a;

    /* renamed from: b  reason: collision with root package name */
    IconCompat f3156b;

    /* renamed from: c  reason: collision with root package name */
    String f3157c;

    /* renamed from: d  reason: collision with root package name */
    String f3158d;

    /* renamed from: e  reason: collision with root package name */
    boolean f3159e;

    /* renamed from: f  reason: collision with root package name */
    boolean f3160f;

    /* loaded from: classes.dex */
    static class a {
        static o1 a(Person person) {
            return new b().f(person.getName()).c(person.getIcon() != null ? IconCompat.a(person.getIcon()) : null).g(person.getUri()).e(person.getKey()).b(person.isBot()).d(person.isImportant()).a();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [android.app.Person$Builder] */
        static Person b(o1 o1Var) {
            return new Object() { // from class: android.app.Person.Builder
                static {
                    throw new NoClassDefFoundError();
                }

                @NonNull
                public native /* synthetic */ Person build();

                @NonNull
                public native /* synthetic */ Builder setBot(boolean z9);

                @NonNull
                public native /* synthetic */ Builder setIcon(@Nullable Icon icon);

                @NonNull
                public native /* synthetic */ Builder setImportant(boolean z9);

                @NonNull
                public native /* synthetic */ Builder setKey(@Nullable String str);

                @NonNull
                public native /* synthetic */ Builder setName(@Nullable CharSequence charSequence);

                @NonNull
                public native /* synthetic */ Builder setUri(@Nullable String str);
            }.setName(o1Var.c()).setIcon(o1Var.a() != null ? o1Var.a().s() : null).setUri(o1Var.d()).setKey(o1Var.b()).setBot(o1Var.e()).setImportant(o1Var.f()).build();
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        CharSequence f3161a;

        /* renamed from: b  reason: collision with root package name */
        IconCompat f3162b;

        /* renamed from: c  reason: collision with root package name */
        String f3163c;

        /* renamed from: d  reason: collision with root package name */
        String f3164d;

        /* renamed from: e  reason: collision with root package name */
        boolean f3165e;

        /* renamed from: f  reason: collision with root package name */
        boolean f3166f;

        public o1 a() {
            return new o1(this);
        }

        public b b(boolean z9) {
            this.f3165e = z9;
            return this;
        }

        public b c(IconCompat iconCompat) {
            this.f3162b = iconCompat;
            return this;
        }

        public b d(boolean z9) {
            this.f3166f = z9;
            return this;
        }

        public b e(String str) {
            this.f3164d = str;
            return this;
        }

        public b f(CharSequence charSequence) {
            this.f3161a = charSequence;
            return this;
        }

        public b g(String str) {
            this.f3163c = str;
            return this;
        }
    }

    o1(b bVar) {
        this.f3155a = bVar.f3161a;
        this.f3156b = bVar.f3162b;
        this.f3157c = bVar.f3163c;
        this.f3158d = bVar.f3164d;
        this.f3159e = bVar.f3165e;
        this.f3160f = bVar.f3166f;
    }

    public IconCompat a() {
        return this.f3156b;
    }

    public String b() {
        return this.f3158d;
    }

    public CharSequence c() {
        return this.f3155a;
    }

    public String d() {
        return this.f3157c;
    }

    public boolean e() {
        return this.f3159e;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof o1)) {
            o1 o1Var = (o1) obj;
            String b10 = b();
            String b11 = o1Var.b();
            return (b10 == null && b11 == null) ? Objects.equals(Objects.toString(c()), Objects.toString(o1Var.c())) && Objects.equals(d(), o1Var.d()) && Objects.equals(Boolean.valueOf(e()), Boolean.valueOf(o1Var.e())) && Objects.equals(Boolean.valueOf(f()), Boolean.valueOf(o1Var.f())) : Objects.equals(b10, b11);
        }
        return false;
    }

    public boolean f() {
        return this.f3160f;
    }

    public String g() {
        String str = this.f3157c;
        if (str != null) {
            return str;
        }
        if (this.f3155a != null) {
            return "name:" + ((Object) this.f3155a);
        }
        return "";
    }

    public Person h() {
        return a.b(this);
    }

    public int hashCode() {
        String b10 = b();
        return b10 != null ? b10.hashCode() : Objects.hash(c(), d(), Boolean.valueOf(e()), Boolean.valueOf(f()));
    }

    public Bundle i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f3155a);
        IconCompat iconCompat = this.f3156b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.r() : null);
        bundle.putString("uri", this.f3157c);
        bundle.putString("key", this.f3158d);
        bundle.putBoolean("isBot", this.f3159e);
        bundle.putBoolean("isImportant", this.f3160f);
        return bundle;
    }
}
