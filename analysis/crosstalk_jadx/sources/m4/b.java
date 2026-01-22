package m4;

import android.content.res.Resources;
import android.view.View;
/* loaded from: classes.dex */
public class b extends a<View> {

    /* renamed from: f  reason: collision with root package name */
    private final float f11691f;

    /* renamed from: g  reason: collision with root package name */
    private final float f11692g;

    public b(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f11691f = resources.getDimension(x3.d.m3_back_progress_bottom_container_max_scale_x_distance);
        this.f11692g = resources.getDimension(x3.d.m3_back_progress_bottom_container_max_scale_y_distance);
    }
}
