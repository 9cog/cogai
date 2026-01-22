.class final Ldsf;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ldsf;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldsf;

    .line 2
    .line 3
    invoke-direct {v0}, Ldsf;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldsf;->a:Ldsf;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lizc;

    .line 2
    .line 3
    const-string p0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "timestampMillis"

    .line 9
    .line 10
    sget-object v0, Lizr;->c:Lizr;

    .line 11
    .line 12
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 13
    .line 14
    .line 15
    const-string p0, "featureEnabled"

    .line 16
    .line 17
    sget-object v0, Lizg;->c:Lizg;

    .line 18
    .line 19
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, Lizm;

    .line 23
    .line 24
    const-string v6, "RESOURCES_NOT_LOADED"

    .line 25
    .line 26
    const-string v7, "USER_NOTICE_NOTIFICATION_NOT_SEEN"

    .line 27
    .line 28
    const-string v0, "UNKNOWN"

    .line 29
    .line 30
    const-string v1, "NOT_INITIALIZED"

    .line 31
    .line 32
    const-string v2, "DISABLED_IN_CONFIG"

    .line 33
    .line 34
    const-string v3, "DISABLED_IN_SETTINGS"

    .line 35
    .line 36
    const-string v4, "CONTENT_CAPTURE_DISABLED"

    .line 37
    .line 38
    const-string v5, "NOT_CURRENT_NAS"

    .line 39
    .line 40
    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.FeatureDisableReason"

    .line 49
    .line 50
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "featureDisableReason"

    .line 54
    .line 55
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
