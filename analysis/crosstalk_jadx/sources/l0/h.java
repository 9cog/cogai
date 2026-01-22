package l0;
/* loaded from: classes.dex */
public class h<E> implements Cloneable {

    /* renamed from: i  reason: collision with root package name */
    private static final Object f11530i = new Object();

    /* renamed from: e  reason: collision with root package name */
    private boolean f11531e;

    /* renamed from: f  reason: collision with root package name */
    private int[] f11532f;

    /* renamed from: g  reason: collision with root package name */
    private Object[] f11533g;

    /* renamed from: h  reason: collision with root package name */
    private int f11534h;

    public h() {
        this(10);
    }

    public h(int i10) {
        this.f11531e = false;
        if (i10 == 0) {
            this.f11532f = c.f11492a;
            this.f11533g = c.f11494c;
            return;
        }
        int e10 = c.e(i10);
        this.f11532f = new int[e10];
        this.f11533g = new Object[e10];
    }

    private void f() {
        int i10 = this.f11534h;
        int[] iArr = this.f11532f;
        Object[] objArr = this.f11533g;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f11530i) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        this.f11531e = false;
        this.f11534h = i11;
    }

    public void c(int i10, E e10) {
        int i11 = this.f11534h;
        if (i11 != 0 && i10 <= this.f11532f[i11 - 1]) {
            l(i10, e10);
            return;
        }
        if (this.f11531e && i11 >= this.f11532f.length) {
            f();
        }
        int i12 = this.f11534h;
        if (i12 >= this.f11532f.length) {
            int e11 = c.e(i12 + 1);
            int[] iArr = new int[e11];
            Object[] objArr = new Object[e11];
            int[] iArr2 = this.f11532f;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f11533g;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f11532f = iArr;
            this.f11533g = objArr;
        }
        this.f11532f[i12] = i10;
        this.f11533g[i12] = e10;
        this.f11534h = i12 + 1;
    }

    public void d() {
        int i10 = this.f11534h;
        Object[] objArr = this.f11533g;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f11534h = 0;
        this.f11531e = false;
    }

    /* renamed from: e */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f11532f = (int[]) this.f11532f.clone();
            hVar.f11533g = (Object[]) this.f11533g.clone();
            return hVar;
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public E h(int i10) {
        return i(i10, null);
    }

    public E i(int i10, E e10) {
        E e11;
        int a10 = c.a(this.f11532f, this.f11534h, i10);
        return (a10 < 0 || (e11 = (E) this.f11533g[a10]) == f11530i) ? e10 : e11;
    }

    public int j(E e10) {
        if (this.f11531e) {
            f();
        }
        for (int i10 = 0; i10 < this.f11534h; i10++) {
            if (this.f11533g[i10] == e10) {
                return i10;
            }
        }
        return -1;
    }

    public int k(int i10) {
        if (this.f11531e) {
            f();
        }
        return this.f11532f[i10];
    }

    public void l(int i10, E e10) {
        int a10 = c.a(this.f11532f, this.f11534h, i10);
        if (a10 >= 0) {
            this.f11533g[a10] = e10;
            return;
        }
        int i11 = ~a10;
        int i12 = this.f11534h;
        if (i11 < i12) {
            Object[] objArr = this.f11533g;
            if (objArr[i11] == f11530i) {
                this.f11532f[i11] = i10;
                objArr[i11] = e10;
                return;
            }
        }
        if (this.f11531e && i12 >= this.f11532f.length) {
            f();
            i11 = ~c.a(this.f11532f, this.f11534h, i10);
        }
        int i13 = this.f11534h;
        if (i13 >= this.f11532f.length) {
            int e11 = c.e(i13 + 1);
            int[] iArr = new int[e11];
            Object[] objArr2 = new Object[e11];
            int[] iArr2 = this.f11532f;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f11533g;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f11532f = iArr;
            this.f11533g = objArr2;
        }
        int i14 = this.f11534h;
        if (i14 - i11 != 0) {
            int[] iArr3 = this.f11532f;
            int i15 = i11 + 1;
            System.arraycopy(iArr3, i11, iArr3, i15, i14 - i11);
            Object[] objArr4 = this.f11533g;
            System.arraycopy(objArr4, i11, objArr4, i15, this.f11534h - i11);
        }
        this.f11532f[i11] = i10;
        this.f11533g[i11] = e10;
        this.f11534h++;
    }

    public int n() {
        if (this.f11531e) {
            f();
        }
        return this.f11534h;
    }

    public E p(int i10) {
        if (this.f11531e) {
            f();
        }
        return (E) this.f11533g[i10];
    }

    public String toString() {
        if (n() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f11534h * 28);
        sb.append('{');
        for (int i10 = 0; i10 < this.f11534h; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            sb.append(k(i10));
            sb.append('=');
            E p10 = p(i10);
            if (p10 != this) {
                sb.append(p10);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
