package c5;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements j5.b {

    /* renamed from: a  reason: collision with root package name */
    private final m f5871a;

    /* renamed from: b  reason: collision with root package name */
    private final c f5872b;

    private i(m mVar, c cVar) {
        this.f5871a = mVar;
        this.f5872b = cVar;
    }

    public static j5.b a(m mVar, c cVar) {
        return new i(mVar, cVar);
    }

    @Override // j5.b
    public Object get() {
        Object a10;
        a10 = r1.d().a(new b0(this.f5872b, this.f5871a));
        return a10;
    }
}
