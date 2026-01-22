package m4;

import android.content.res.Resources;
import android.view.View;
/* loaded from: classes.dex */
public class d extends a<View> {

    /* renamed from: f  reason: collision with root package name */
    private final float f11693f;

    /* renamed from: g  reason: collision with root package name */
    private final float f11694g;

    /* renamed from: h  reason: collision with root package name */
    private final float f11695h;

    public d(View view) {
        super(view);
        Resources resources = view.getResources();
        this.f11693f = resources.getDimension(x3.d.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.f11694g = resources.getDimension(x3.d.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.f11695h = resources.getDimension(x3.d.m3_back_progress_side_container_max_scale_y_distance);
    }
}
