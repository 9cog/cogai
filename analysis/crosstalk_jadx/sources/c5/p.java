package c5;

import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public class p extends q {

    /* renamed from: e  reason: collision with root package name */
    private final List<c<?>> f5896e;

    public p(List<c<?>> list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f5896e = list;
    }
}
