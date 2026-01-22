package b3;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final Account f5573a;

    /* renamed from: b  reason: collision with root package name */
    private final Set f5574b;

    /* renamed from: c  reason: collision with root package name */
    private final Set f5575c;

    /* renamed from: d  reason: collision with root package name */
    private final Map f5576d;

    /* renamed from: e  reason: collision with root package name */
    private final int f5577e;

    /* renamed from: f  reason: collision with root package name */
    private final View f5578f;

    /* renamed from: g  reason: collision with root package name */
    private final String f5579g;

    /* renamed from: h  reason: collision with root package name */
    private final String f5580h;

    /* renamed from: i  reason: collision with root package name */
    private final u3.a f5581i;

    /* renamed from: j  reason: collision with root package name */
    private Integer f5582j;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Account f5583a;

        /* renamed from: b  reason: collision with root package name */
        private l0.b f5584b;

        /* renamed from: c  reason: collision with root package name */
        private String f5585c;

        /* renamed from: d  reason: collision with root package name */
        private String f5586d;

        /* renamed from: e  reason: collision with root package name */
        private final u3.a f5587e = u3.a.f15646k;

        public e a() {
            return new e(this.f5583a, this.f5584b, null, 0, null, this.f5585c, this.f5586d, this.f5587e, false);
        }

        public a b(String str) {
            this.f5585c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f5584b == null) {
                this.f5584b = new l0.b();
            }
            this.f5584b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f5583a = account;
            return this;
        }

        public final a e(String str) {
            this.f5586d = str;
            return this;
        }
    }

    public e(Account account, Set set, Map map, int i10, View view, String str, String str2, u3.a aVar, boolean z9) {
        this.f5573a = account;
        Set emptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f5574b = emptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f5576d = map;
        this.f5578f = view;
        this.f5577e = i10;
        this.f5579g = str;
        this.f5580h = str2;
        this.f5581i = aVar == null ? u3.a.f15646k : aVar;
        HashSet hashSet = new HashSet(emptySet);
        for (c0 c0Var : map.values()) {
            hashSet.addAll(c0Var.f5564a);
        }
        this.f5575c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f5573a;
    }

    public Account b() {
        Account account = this.f5573a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set<Scope> c() {
        return this.f5575c;
    }

    public String d() {
        return this.f5579g;
    }

    public Set<Scope> e() {
        return this.f5574b;
    }

    public final u3.a f() {
        return this.f5581i;
    }

    public final Integer g() {
        return this.f5582j;
    }

    public final String h() {
        return this.f5580h;
    }

    public final void i(Integer num) {
        this.f5582j = num;
    }
}
