package androidx.appcompat.widget;
/* loaded from: classes.dex */
class c2 {

    /* renamed from: a  reason: collision with root package name */
    private int f1076a = 0;

    /* renamed from: b  reason: collision with root package name */
    private int f1077b = 0;

    /* renamed from: c  reason: collision with root package name */
    private int f1078c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    private int f1079d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    private int f1080e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f1081f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f1082g = false;

    /* renamed from: h  reason: collision with root package name */
    private boolean f1083h = false;

    public int a() {
        return this.f1082g ? this.f1076a : this.f1077b;
    }

    public int b() {
        return this.f1076a;
    }

    public int c() {
        return this.f1077b;
    }

    public int d() {
        return this.f1082g ? this.f1077b : this.f1076a;
    }

    public void e(int i10, int i11) {
        this.f1083h = false;
        if (i10 != Integer.MIN_VALUE) {
            this.f1080e = i10;
            this.f1076a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1081f = i11;
            this.f1077b = i11;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001a, code lost:
        if (r2 != Integer.MIN_VALUE) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0028, code lost:
        if (r2 != Integer.MIN_VALUE) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(boolean z9) {
        int i10;
        if (z9 == this.f1082g) {
            return;
        }
        this.f1082g = z9;
        if (!this.f1083h) {
            this.f1076a = this.f1080e;
        } else if (z9) {
            int i11 = this.f1079d;
            if (i11 == Integer.MIN_VALUE) {
                i11 = this.f1080e;
            }
            this.f1076a = i11;
            i10 = this.f1078c;
        } else {
            int i12 = this.f1078c;
            if (i12 == Integer.MIN_VALUE) {
                i12 = this.f1080e;
            }
            this.f1076a = i12;
            i10 = this.f1079d;
        }
        i10 = this.f1081f;
        this.f1077b = i10;
    }

    public void g(int i10, int i11) {
        this.f1078c = i10;
        this.f1079d = i11;
        this.f1083h = true;
        if (this.f1082g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f1076a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f1077b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f1076a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f1077b = i11;
        }
    }
}
