package androidx.datastore.preferences.protobuf;

import java.util.List;
/* loaded from: classes.dex */
public class m1 extends RuntimeException {

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f3925e;

    public m1(r0 r0Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f3925e = null;
    }

    public b0 a() {
        return new b0(getMessage());
    }
}
