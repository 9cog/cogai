package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;
/* loaded from: classes.dex */
final class m implements l {

    /* renamed from: a  reason: collision with root package name */
    private final LocaleList f3489a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Object obj) {
        this.f3489a = (LocaleList) obj;
    }

    @Override // androidx.core.os.l
    public String a() {
        return this.f3489a.toLanguageTags();
    }

    @Override // androidx.core.os.l
    public Object b() {
        return this.f3489a;
    }

    public boolean equals(Object obj) {
        return this.f3489a.equals(((l) obj).b());
    }

    @Override // androidx.core.os.l
    public Locale get(int i10) {
        return this.f3489a.get(i10);
    }

    public int hashCode() {
        return this.f3489a.hashCode();
    }

    @Override // androidx.core.os.l
    public boolean isEmpty() {
        return this.f3489a.isEmpty();
    }

    @Override // androidx.core.os.l
    public int size() {
        return this.f3489a.size();
    }

    public String toString() {
        return this.f3489a.toString();
    }
}
