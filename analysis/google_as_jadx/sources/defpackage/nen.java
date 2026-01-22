package defpackage;
/* compiled from: PG */
/* renamed from: nen  reason: default package */
/* loaded from: classes.dex */
public final class nen implements jio {
    private final jin a;
    private neo b = new neo();

    public nen(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        neo neoVar = this.b;
        this.b = new neo();
        return neoVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "Attention";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"Attention__accel_sensor_collection_enabled", "Attention__accel_sensor_enabled", "Attention__accel_sensor_max_extension_millis", "Attention__accel_sensor_threshold_mss", "Attention__capture_interval_millis", "Attention__enabled", "Attention__face_pose_num_frames", "Attention__margin_horizontal_px", "Attention__margin_vertical_px", "Attention__max_face_pose_request_duration_millis", "Attention__max_request_duration_millis", "Attention__max_yaw_allowed_degrees", "Attention__min_delay_between_requests_millis", "Attention__min_number_of_frames_required_for_single_check", "Attention__num_frames", "Attention__proximity_sensor_enabled", "Attention__sensors_only_budget_millis"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("Attention__accel_sensor_collection_enabled", true);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("Attention__accel_sensor_enabled", false);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.d("Attention__accel_sensor_max_extension_millis", 120000L);
        jin jinVar4 = this.a;
        this.b.d = jinVar4.c("Attention__accel_sensor_threshold_mss", 0.2d);
        jin jinVar5 = this.a;
        this.b.e = jinVar5.d("Attention__capture_interval_millis", 150L);
        jin jinVar6 = this.a;
        this.b.f = jinVar6.b("Attention__enabled", true);
        jin jinVar7 = this.a;
        this.b.g = jinVar7.d("Attention__face_pose_num_frames", 5L);
        jin jinVar8 = this.a;
        this.b.h = jinVar8.d("Attention__margin_horizontal_px", 1000L);
        jin jinVar9 = this.a;
        this.b.i = jinVar9.d("Attention__margin_vertical_px", 1000L);
        jin jinVar10 = this.a;
        this.b.j = jinVar10.d("Attention__max_face_pose_request_duration_millis", 1000L);
        jin jinVar11 = this.a;
        this.b.k = jinVar11.d("Attention__max_request_duration_millis", 4000L);
        jin jinVar12 = this.a;
        this.b.l = jinVar12.d("Attention__max_yaw_allowed_degrees", 15L);
        jin jinVar13 = this.a;
        this.b.m = jinVar13.d("Attention__min_delay_between_requests_millis", 1000L);
        jin jinVar14 = this.a;
        this.b.n = jinVar14.d("Attention__min_number_of_frames_required_for_single_check", 7L);
        jin jinVar15 = this.a;
        this.b.o = jinVar15.d("Attention__num_frames", 10L);
        jin jinVar16 = this.a;
        this.b.p = jinVar16.b("Attention__proximity_sensor_enabled", false);
        jin jinVar17 = this.a;
        this.b.q = jinVar17.d("Attention__sensors_only_budget_millis", 100L);
    }
}
