package n5;

import java.util.Date;
/* loaded from: classes.dex */
public abstract class d<T extends Date> {

    /* renamed from: b  reason: collision with root package name */
    public static final d<Date> f11901b = new a(Date.class);

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f11902a;

    /* loaded from: classes.dex */
    class a extends d<Date> {
        a(Class cls) {
            super(cls);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d(Class<T> cls) {
        this.f11902a = cls;
    }
}
