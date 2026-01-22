package b2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    private int f5509a;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f5510b;

    /* renamed from: c  reason: collision with root package name */
    private int f5511c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private int f5512a = 0;

        /* renamed from: b  reason: collision with root package name */
        private final List<String> f5513b = new ArrayList();

        /* renamed from: c  reason: collision with root package name */
        private int f5514c = 1;

        public a a(int... iArr) {
            for (int i10 : iArr) {
                this.f5512a = i10 | this.f5512a;
            }
            return this;
        }

        public a b(String... strArr) {
            this.f5513b.addAll(Arrays.asList(strArr));
            return this;
        }

        public k c() {
            return new k(this.f5512a, this.f5513b, this.f5514c);
        }

        public a d(int i10) {
            this.f5514c = i10;
            return this;
        }
    }

    public k(int i10, List<String> list, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f5510b = arrayList;
        this.f5509a = i10;
        arrayList.addAll(list);
        this.f5511c = i11;
    }

    public List<String> a() {
        return this.f5510b;
    }

    public int b() {
        return this.f5509a;
    }

    public int c() {
        return this.f5511c;
    }
}
