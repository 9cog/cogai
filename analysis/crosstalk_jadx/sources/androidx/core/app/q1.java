package androidx.core.app;

import android.app.RemoteInput;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class q1 {

    /* renamed from: a  reason: collision with root package name */
    private final String f3197a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f3198b;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence[] f3199c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f3200d;

    /* renamed from: e  reason: collision with root package name */
    private final int f3201e;

    /* renamed from: f  reason: collision with root package name */
    private final Bundle f3202f;

    /* renamed from: g  reason: collision with root package name */
    private final Set<String> f3203g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static void a(Object obj, Intent intent, Bundle bundle) {
            RemoteInput.addResultsToIntent((RemoteInput[]) obj, intent, bundle);
        }

        public static RemoteInput b(q1 q1Var) {
            Set<String> d10;
            RemoteInput.Builder addExtras = new RemoteInput.Builder(q1Var.i()).setLabel(q1Var.h()).setChoices(q1Var.e()).setAllowFreeFormInput(q1Var.c()).addExtras(q1Var.g());
            if (Build.VERSION.SDK_INT >= 26 && (d10 = q1Var.d()) != null) {
                for (String str : d10) {
                    b.d(addExtras, str, true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                c.b(addExtras, q1Var.f());
            }
            return addExtras.build();
        }

        static Bundle c(Intent intent) {
            return RemoteInput.getResultsFromIntent(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static void a(q1 q1Var, Intent intent, Map<String, Uri> map) {
            RemoteInput.addDataResultToIntent(q1.a(q1Var), intent, map);
        }

        static Set<String> b(Object obj) {
            Set<String> allowedDataTypes;
            allowedDataTypes = ((RemoteInput) obj).getAllowedDataTypes();
            return allowedDataTypes;
        }

        static Map<String, Uri> c(Intent intent, String str) {
            Map<String, Uri> dataResultsFromIntent;
            dataResultsFromIntent = RemoteInput.getDataResultsFromIntent(intent, str);
            return dataResultsFromIntent;
        }

        static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z9) {
            RemoteInput.Builder allowDataType;
            allowDataType = builder.setAllowDataType(str, z9);
            return allowDataType;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c {
        static int a(Object obj) {
            int editChoicesBeforeSending;
            editChoicesBeforeSending = ((RemoteInput) obj).getEditChoicesBeforeSending();
            return editChoicesBeforeSending;
        }

        static RemoteInput.Builder b(RemoteInput.Builder builder, int i10) {
            RemoteInput.Builder editChoicesBeforeSending;
            editChoicesBeforeSending = builder.setEditChoicesBeforeSending(i10);
            return editChoicesBeforeSending;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f3204a;

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f3207d;

        /* renamed from: e  reason: collision with root package name */
        private CharSequence[] f3208e;

        /* renamed from: b  reason: collision with root package name */
        private final Set<String> f3205b = new HashSet();

        /* renamed from: c  reason: collision with root package name */
        private final Bundle f3206c = new Bundle();

        /* renamed from: f  reason: collision with root package name */
        private boolean f3209f = true;

        /* renamed from: g  reason: collision with root package name */
        private int f3210g = 0;

        public d(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Result key can't be null");
            }
            this.f3204a = str;
        }

        public q1 a() {
            return new q1(this.f3204a, this.f3207d, this.f3208e, this.f3209f, this.f3210g, this.f3206c, this.f3205b);
        }

        public d b(CharSequence charSequence) {
            this.f3207d = charSequence;
            return this;
        }
    }

    q1(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z9, int i10, Bundle bundle, Set<String> set) {
        this.f3197a = str;
        this.f3198b = charSequence;
        this.f3199c = charSequenceArr;
        this.f3200d = z9;
        this.f3201e = i10;
        this.f3202f = bundle;
        this.f3203g = set;
        if (f() == 2 && !c()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    static RemoteInput a(q1 q1Var) {
        return a.b(q1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static RemoteInput[] b(q1[] q1VarArr) {
        if (q1VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[q1VarArr.length];
        for (int i10 = 0; i10 < q1VarArr.length; i10++) {
            remoteInputArr[i10] = a(q1VarArr[i10]);
        }
        return remoteInputArr;
    }

    public static Bundle j(Intent intent) {
        return a.c(intent);
    }

    public boolean c() {
        return this.f3200d;
    }

    public Set<String> d() {
        return this.f3203g;
    }

    public CharSequence[] e() {
        return this.f3199c;
    }

    public int f() {
        return this.f3201e;
    }

    public Bundle g() {
        return this.f3202f;
    }

    public CharSequence h() {
        return this.f3198b;
    }

    public String i() {
        return this.f3197a;
    }

    public boolean k() {
        return (c() || (e() != null && e().length != 0) || d() == null || d().isEmpty()) ? false : true;
    }
}
