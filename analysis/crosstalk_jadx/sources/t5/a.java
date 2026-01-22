package t5;

import b3.r;
/* loaded from: classes.dex */
public class a extends Exception {

    /* renamed from: e  reason: collision with root package name */
    private final int f15533e;

    public a(String str, int i10) {
        super(r.f(str, "Provided message must not be empty."));
        this.f15533e = i10;
    }

    public a(String str, int i10, Throwable th) {
        super(r.f(str, "Provided message must not be empty."), th);
        this.f15533e = i10;
    }

    public int a() {
        return this.f15533e;
    }
}
