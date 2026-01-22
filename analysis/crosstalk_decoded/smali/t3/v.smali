.class public final Lt3/v;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ly2/c;

.field public static final b:Ly2/c;

.field public static final c:Ly2/c;

.field public static final d:Ly2/c;

.field public static final e:Ly2/c;

.field public static final f:Ly2/c;

.field public static final g:Ly2/c;

.field public static final h:Ly2/c;

.field public static final i:Ly2/c;

.field public static final j:Ly2/c;

.field public static final k:Ly2/c;

.field public static final l:Ly2/c;

.field public static final m:Ly2/c;

.field public static final n:Ly2/c;

.field public static final o:Ly2/c;

.field public static final p:[Ly2/c;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    new-instance v0, Ly2/c;

    const-string v1, "name_ulr_private"

    const-wide/16 v2, 0x1

    invoke-direct {v0, v1, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v0, Lt3/v;->a:Ly2/c;

    new-instance v1, Ly2/c;

    const-string v4, "name_sleep_segment_request"

    invoke-direct {v1, v4, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v1, Lt3/v;->b:Ly2/c;

    new-instance v4, Ly2/c;

    const-string v5, "get_last_activity_feature_id"

    invoke-direct {v4, v5, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v4, Lt3/v;->c:Ly2/c;

    new-instance v5, Ly2/c;

    const-string v6, "support_context_feature_id"

    invoke-direct {v5, v6, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v5, Lt3/v;->d:Ly2/c;

    new-instance v6, Ly2/c;

    const-string v7, "get_current_location"

    const-wide/16 v8, 0x2

    invoke-direct {v6, v7, v8, v9}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v6, Lt3/v;->e:Ly2/c;

    new-instance v7, Ly2/c;

    const-string v8, "get_last_location_with_request"

    invoke-direct {v7, v8, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v7, Lt3/v;->f:Ly2/c;

    new-instance v8, Ly2/c;

    const-string v9, "set_mock_mode_with_callback"

    invoke-direct {v8, v9, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v8, Lt3/v;->g:Ly2/c;

    new-instance v9, Ly2/c;

    const-string v10, "set_mock_location_with_callback"

    invoke-direct {v9, v10, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v9, Lt3/v;->h:Ly2/c;

    new-instance v10, Ly2/c;

    const-string v11, "inject_location_with_callback"

    invoke-direct {v10, v11, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v10, Lt3/v;->i:Ly2/c;

    new-instance v11, Ly2/c;

    const-string v12, "location_updates_with_callback"

    invoke-direct {v11, v12, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v11, Lt3/v;->j:Ly2/c;

    new-instance v12, Ly2/c;

    const-string v13, "use_safe_parcelable_in_intents"

    invoke-direct {v12, v13, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v12, Lt3/v;->k:Ly2/c;

    new-instance v13, Ly2/c;

    const-string v14, "flp_debug_updates"

    invoke-direct {v13, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v13, Lt3/v;->l:Ly2/c;

    new-instance v14, Ly2/c;

    const-string v15, "google_location_accuracy_enabled"

    invoke-direct {v14, v15, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v14, Lt3/v;->m:Ly2/c;

    new-instance v15, Ly2/c;

    move-object/from16 v16, v14

    const-string v14, "geofences_with_callback"

    invoke-direct {v15, v14, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v15, Lt3/v;->n:Ly2/c;

    new-instance v14, Ly2/c;

    move-object/from16 v17, v15

    const-string v15, "location_enabled"

    invoke-direct {v14, v15, v2, v3}, Ly2/c;-><init>(Ljava/lang/String;J)V

    sput-object v14, Lt3/v;->o:Ly2/c;

    const/16 v2, 0xf

    new-array v2, v2, [Ly2/c;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object v1, v2, v0

    const/4 v0, 0x2

    aput-object v4, v2, v0

    const/4 v0, 0x3

    aput-object v5, v2, v0

    const/4 v0, 0x4

    aput-object v6, v2, v0

    const/4 v0, 0x5

    aput-object v7, v2, v0

    const/4 v0, 0x6

    aput-object v8, v2, v0

    const/4 v0, 0x7

    aput-object v9, v2, v0

    const/16 v0, 0x8

    aput-object v10, v2, v0

    const/16 v0, 0x9

    aput-object v11, v2, v0

    const/16 v0, 0xa

    aput-object v12, v2, v0

    const/16 v0, 0xb

    aput-object v13, v2, v0

    const/16 v0, 0xc

    aput-object v16, v2, v0

    const/16 v0, 0xd

    aput-object v17, v2, v0

    const/16 v0, 0xe

    aput-object v14, v2, v0

    sput-object v2, Lt3/v;->p:[Ly2/c;

    return-void
.end method
