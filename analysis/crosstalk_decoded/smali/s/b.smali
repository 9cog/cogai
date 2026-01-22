.class public final Ls/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ls/b$a;
    }
.end annotation


# instance fields
.field private final a:Ls/b$a;


# direct methods
.method constructor <init>(Ls/b$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ls/b;->a:Ls/b$a;

    return-void
.end method

.method public static a(Landroidx/camera/camera2/internal/compat/f0;)Ls/b;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    sget-object v0, Landroid/hardware/camera2/CameraCharacteristics;->REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/hardware/camera2/params/DynamicRangeProfiles;

    invoke-static {p0}, Ls/b;->e(Landroid/hardware/camera2/params/DynamicRangeProfiles;)Ls/b;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    sget-object p0, Ls/d;->a:Ls/b;

    :cond_1
    return-object p0
.end method

.method public static e(Landroid/hardware/camera2/params/DynamicRangeProfiles;)Ls/b;
    .locals 2

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_1

    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const-string v1, "DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    new-instance v0, Ls/b;

    new-instance v1, Ls/c;

    invoke-direct {v1, p0}, Ls/c;-><init>(Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Ls/b;-><init>(Ls/b$a;)V

    return-object v0
.end method


# virtual methods
.method public b(Lx/z;)Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lx/z;",
            ")",
            "Ljava/util/Set<",
            "Lx/z;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Ls/b;->a:Ls/b$a;

    invoke-interface {v0, p1}, Ls/b$a;->c(Lx/z;)Ljava/util/Set;

    move-result-object p1

    return-object p1
.end method

.method public c()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lx/z;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Ls/b;->a:Ls/b$a;

    invoke-interface {v0}, Ls/b$a;->b()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public d()Landroid/hardware/camera2/params/DynamicRangeProfiles;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v1, "DynamicRangesCompat can only be converted to DynamicRangeProfiles on API 33 or higher."

    invoke-static {v0, v1}, Lw0/h;->n(ZLjava/lang/String;)V

    iget-object v0, p0, Ls/b;->a:Ls/b$a;

    invoke-interface {v0}, Ls/b$a;->a()Landroid/hardware/camera2/params/DynamicRangeProfiles;

    move-result-object v0

    return-object v0
.end method
