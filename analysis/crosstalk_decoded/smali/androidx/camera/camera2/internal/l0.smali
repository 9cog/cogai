.class public final Landroidx/camera/camera2/internal/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/f0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/camera2/internal/l0$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Landroidx/camera/camera2/internal/compat/f0;

.field private final c:Lw/h;

.field private final d:Ljava/lang/Object;

.field private e:Landroidx/camera/camera2/internal/s;

.field private f:Landroidx/camera/camera2/internal/l0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/camera2/internal/l0$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private g:Landroidx/camera/camera2/internal/l0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/camera2/internal/l0$a<",
            "Lx/n1;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Landroidx/camera/camera2/internal/l0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/camera2/internal/l0$a<",
            "Lx/r;",
            ">;"
        }
    .end annotation
.end field

.field private i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/util/Pair<",
            "Landroidx/camera/core/impl/k;",
            "Ljava/util/concurrent/Executor;",
            ">;>;"
        }
    .end annotation
.end field

.field private final j:Landroidx/camera/core/impl/b2;

.field private final k:Landroidx/camera/core/impl/d1;

.field private final l:Landroidx/camera/camera2/internal/compat/x0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroidx/camera/camera2/internal/compat/x0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Landroidx/camera/camera2/internal/l0;->d:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/camera/camera2/internal/l0;->f:Landroidx/camera/camera2/internal/l0$a;

    iput-object v0, p0, Landroidx/camera/camera2/internal/l0;->g:Landroidx/camera/camera2/internal/l0$a;

    iput-object v0, p0, Landroidx/camera/camera2/internal/l0;->i:Ljava/util/List;

    invoke-static {p1}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Landroidx/camera/camera2/internal/l0;->a:Ljava/lang/String;

    iput-object p2, p0, Landroidx/camera/camera2/internal/l0;->l:Landroidx/camera/camera2/internal/compat/x0;

    invoke-virtual {p2, v0}, Landroidx/camera/camera2/internal/compat/x0;->c(Ljava/lang/String;)Landroidx/camera/camera2/internal/compat/f0;

    move-result-object p2

    iput-object p2, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    new-instance v0, Lw/h;

    invoke-direct {v0, p0}, Lw/h;-><init>(Landroidx/camera/camera2/internal/l0;)V

    iput-object v0, p0, Landroidx/camera/camera2/internal/l0;->c:Lw/h;

    invoke-static {p1, p2}, Lt/g;->a(Ljava/lang/String;Landroidx/camera/camera2/internal/compat/f0;)Landroidx/camera/core/impl/b2;

    move-result-object p2

    iput-object p2, p0, Landroidx/camera/camera2/internal/l0;->j:Landroidx/camera/core/impl/b2;

    new-instance p2, Landroidx/camera/camera2/internal/g1;

    invoke-direct {p2, p1}, Landroidx/camera/camera2/internal/g1;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Landroidx/camera/camera2/internal/l0;->k:Landroidx/camera/core/impl/d1;

    new-instance p1, Landroidx/camera/camera2/internal/l0$a;

    sget-object p2, Lx/r$b;->CLOSED:Lx/r$b;

    invoke-static {p2}, Lx/r;->a(Lx/r$b;)Lx/r;

    move-result-object p2

    invoke-direct {p1, p2}, Landroidx/camera/camera2/internal/l0$a;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Landroidx/camera/camera2/internal/l0;->h:Landroidx/camera/camera2/internal/l0$a;

    return-void
.end method

.method private r()V
    .locals 0

    invoke-direct {p0}, Landroidx/camera/camera2/internal/l0;->s()V

    return-void
.end method

.method private s()V
    .locals 3

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/l0;->p()I

    move-result v0

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unknown value: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL"

    goto :goto_0

    :cond_1
    const-string v0, "INFO_SUPPORTED_HARDWARE_LEVEL_3"

    goto :goto_0

    :cond_2
    const-string v0, "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY"

    goto :goto_0

    :cond_3
    const-string v0, "INFO_SUPPORTED_HARDWARE_LEVEL_FULL"

    goto :goto_0

    :cond_4
    const-string v0, "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED"

    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Device Level: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Camera2CameraInfo"

    invoke-static {v1, v0}, Lx/r0;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroidx/camera/camera2/internal/l0;->h(I)I

    move-result v0

    return v0
.end method

.method public b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->a:Ljava/lang/String;

    return-object v0
.end method

.method public c()Landroidx/lifecycle/LiveData;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->e:Landroidx/camera/camera2/internal/s;

    if-nez v1, :cond_1

    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->f:Landroidx/camera/camera2/internal/l0$a;

    if-nez v1, :cond_0

    new-instance v1, Landroidx/camera/camera2/internal/l0$a;

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/camera/camera2/internal/l0$a;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Landroidx/camera/camera2/internal/l0;->f:Landroidx/camera/camera2/internal/l0$a;

    :cond_0
    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->f:Landroidx/camera/camera2/internal/l0$a;

    monitor-exit v0

    return-object v1

    :cond_1
    iget-object v2, p0, Landroidx/camera/camera2/internal/l0;->f:Landroidx/camera/camera2/internal/l0$a;

    if-eqz v2, :cond_2

    monitor-exit v0

    return-object v2

    :cond_2
    invoke-virtual {v1}, Landroidx/camera/camera2/internal/s;->E()Landroidx/camera/camera2/internal/o3;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/camera/camera2/internal/o3;->f()Landroidx/lifecycle/LiveData;

    move-result-object v1

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public synthetic d()Landroidx/camera/core/impl/f0;
    .locals 1

    invoke-static {p0}, Landroidx/camera/core/impl/e0;->a(Landroidx/camera/core/impl/f0;)Landroidx/camera/core/impl/f0;

    move-result-object v0

    return-object v0
.end method

.method public e()Landroidx/lifecycle/LiveData;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Lx/r;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->h:Landroidx/camera/camera2/internal/l0$a;

    return-object v0
.end method

.method public f()I
    .locals 3

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "Unable to get the lens facing of the camera."

    invoke-static {v1, v2}, Lw0/h;->b(ZLjava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {v0}, Landroidx/camera/camera2/internal/j2;->a(I)I

    move-result v0

    return v0
.end method

.method public g(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/f0;->b()Landroidx/camera/camera2/internal/compat/g1;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/compat/g1;->a(I)[Landroid/util/Size;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public h(I)I
    .locals 3

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/l0;->o()I

    move-result v0

    invoke-static {p1}, Landroidx/camera/core/impl/utils/c;->b(I)I

    move-result p1

    invoke-virtual {p0}, Landroidx/camera/camera2/internal/l0;->f()I

    move-result v1

    const/4 v2, 0x1

    if-ne v2, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-static {p1, v0, v2}, Landroidx/camera/core/impl/utils/c;->a(IIZ)I

    move-result p1

    return p1
.end method

.method public i()Z
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Landroidx/camera/camera2/internal/j0;

    invoke-direct {v1, v0}, Landroidx/camera/camera2/internal/j0;-><init>(Landroidx/camera/camera2/internal/compat/f0;)V

    invoke-static {v1}, Lu/g;->a(Lu/c;)Z

    move-result v0

    return v0
.end method

.method public j()Landroidx/camera/core/impl/b2;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->j:Landroidx/camera/core/impl/b2;

    return-object v0
.end method

.method public k(I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Ljava/util/List<",
            "Landroid/util/Size;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    invoke-virtual {v0}, Landroidx/camera/camera2/internal/compat/f0;->b()Landroidx/camera/camera2/internal/compat/g1;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/compat/g1;->b(I)[Landroid/util/Size;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public l()Landroidx/lifecycle/LiveData;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/LiveData<",
            "Lx/n1;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->e:Landroidx/camera/camera2/internal/s;

    if-nez v1, :cond_1

    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->g:Landroidx/camera/camera2/internal/l0$a;

    if-nez v1, :cond_0

    new-instance v1, Landroidx/camera/camera2/internal/l0$a;

    iget-object v2, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    invoke-static {v2}, Landroidx/camera/camera2/internal/t3;->g(Landroidx/camera/camera2/internal/compat/f0;)Lx/n1;

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/camera/camera2/internal/l0$a;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Landroidx/camera/camera2/internal/l0;->g:Landroidx/camera/camera2/internal/l0$a;

    :cond_0
    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->g:Landroidx/camera/camera2/internal/l0$a;

    monitor-exit v0

    return-object v1

    :cond_1
    iget-object v2, p0, Landroidx/camera/camera2/internal/l0;->g:Landroidx/camera/camera2/internal/l0$a;

    if-eqz v2, :cond_2

    monitor-exit v0

    return-object v2

    :cond_2
    invoke-virtual {v1}, Landroidx/camera/camera2/internal/s;->G()Landroidx/camera/camera2/internal/t3;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/camera/camera2/internal/t3;->i()Landroidx/lifecycle/LiveData;

    move-result-object v1

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public m()Lw/h;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->c:Lw/h;

    return-object v0
.end method

.method public n()Landroidx/camera/camera2/internal/compat/f0;
    .locals 1

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    return-object v0
.end method

.method o()I
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->SENSOR_ORIENTATION:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-static {v0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0
.end method

.method p()I
    .locals 2

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->b:Landroidx/camera/camera2/internal/compat/f0;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->INFO_SUPPORTED_HARDWARE_LEVEL:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroidx/camera/camera2/internal/compat/f0;->a(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-static {v0}, Lw0/h;->k(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    return v0
.end method

.method q(Landroidx/camera/camera2/internal/s;)V
    .locals 4

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p0, Landroidx/camera/camera2/internal/l0;->e:Landroidx/camera/camera2/internal/s;

    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->g:Landroidx/camera/camera2/internal/l0$a;

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroidx/camera/camera2/internal/s;->G()Landroidx/camera/camera2/internal/t3;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/camera/camera2/internal/t3;->i()Landroidx/lifecycle/LiveData;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/camera/camera2/internal/l0$a;->r(Landroidx/lifecycle/LiveData;)V

    :cond_0
    iget-object p1, p0, Landroidx/camera/camera2/internal/l0;->f:Landroidx/camera/camera2/internal/l0$a;

    if-eqz p1, :cond_1

    iget-object v1, p0, Landroidx/camera/camera2/internal/l0;->e:Landroidx/camera/camera2/internal/s;

    invoke-virtual {v1}, Landroidx/camera/camera2/internal/s;->E()Landroidx/camera/camera2/internal/o3;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/camera/camera2/internal/o3;->f()Landroidx/lifecycle/LiveData;

    move-result-object v1

    invoke-virtual {p1, v1}, Landroidx/camera/camera2/internal/l0$a;->r(Landroidx/lifecycle/LiveData;)V

    :cond_1
    iget-object p1, p0, Landroidx/camera/camera2/internal/l0;->i:Ljava/util/List;

    if-eqz p1, :cond_3

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/util/Pair;

    iget-object v2, p0, Landroidx/camera/camera2/internal/l0;->e:Landroidx/camera/camera2/internal/s;

    iget-object v3, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/Executor;

    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Landroidx/camera/core/impl/k;

    invoke-virtual {v2, v3, v1}, Landroidx/camera/camera2/internal/s;->u(Ljava/util/concurrent/Executor;Landroidx/camera/core/impl/k;)V

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/camera/camera2/internal/l0;->i:Ljava/util/List;

    :cond_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-direct {p0}, Landroidx/camera/camera2/internal/l0;->r()V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method t(Landroidx/lifecycle/LiveData;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/LiveData<",
            "Lx/r;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/camera/camera2/internal/l0;->h:Landroidx/camera/camera2/internal/l0$a;

    invoke-virtual {v0, p1}, Landroidx/camera/camera2/internal/l0$a;->r(Landroidx/lifecycle/LiveData;)V

    return-void
.end method
