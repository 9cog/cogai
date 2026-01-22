package androidx.recyclerview.widget;

import android.view.View;
import com.pichillilorenzo.flutter_inappwebview_android.R;
/* loaded from: classes.dex */
class o {

    /* renamed from: a  reason: collision with root package name */
    final b f5141a;

    /* renamed from: b  reason: collision with root package name */
    a f5142b = new a();

    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f5143a = 0;

        /* renamed from: b  reason: collision with root package name */
        int f5144b;

        /* renamed from: c  reason: collision with root package name */
        int f5145c;

        /* renamed from: d  reason: collision with root package name */
        int f5146d;

        /* renamed from: e  reason: collision with root package name */
        int f5147e;

        a() {
        }

        void a(int i10) {
            this.f5143a = i10 | this.f5143a;
        }

        boolean b() {
            int i10 = this.f5143a;
            if ((i10 & 7) == 0 || (i10 & (c(this.f5146d, this.f5144b) << 0)) != 0) {
                int i11 = this.f5143a;
                if ((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) == 0 || (i11 & (c(this.f5146d, this.f5145c) << 4)) != 0) {
                    int i12 = this.f5143a;
                    if ((i12 & 1792) == 0 || (i12 & (c(this.f5147e, this.f5144b) << 8)) != 0) {
                        int i13 = this.f5143a;
                        return (i13 & 28672) == 0 || (i13 & (c(this.f5147e, this.f5145c) << 12)) != 0;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }

        int c(int i10, int i11) {
            if (i10 > i11) {
                return 1;
            }
            return i10 == i11 ? 2 : 4;
        }

        void d() {
            this.f5143a = 0;
        }

        void e(int i10, int i11, int i12, int i13) {
            this.f5144b = i10;
            this.f5145c = i11;
            this.f5146d = i12;
            this.f5147e = i13;
        }
    }

    /* loaded from: classes.dex */
    interface b {
        View a(int i10);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(b bVar) {
        this.f5141a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View a(int i10, int i11, int i12, int i13) {
        int c10 = this.f5141a.c();
        int d10 = this.f5141a.d();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View a10 = this.f5141a.a(i10);
            this.f5142b.e(c10, d10, this.f5141a.b(a10), this.f5141a.e(a10));
            if (i12 != 0) {
                this.f5142b.d();
                this.f5142b.a(i12);
                if (this.f5142b.b()) {
                    return a10;
                }
            }
            if (i13 != 0) {
                this.f5142b.d();
                this.f5142b.a(i13);
                if (this.f5142b.b()) {
                    view = a10;
                }
            }
            i10 += i14;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(View view, int i10) {
        this.f5142b.e(this.f5141a.c(), this.f5141a.d(), this.f5141a.b(view), this.f5141a.e(view));
        if (i10 != 0) {
            this.f5142b.d();
            this.f5142b.a(i10);
            return this.f5142b.b();
        }
        return false;
    }
}
