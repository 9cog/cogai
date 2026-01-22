.class public Landroidx/camera/camera2/internal/d2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Landroidx/camera/camera2/internal/s;

.field private final b:Landroidx/camera/camera2/internal/e2;

.field private final c:Ljava/util/concurrent/Executor;

.field private d:Z

.field private e:Landroidx/concurrent/futures/c$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/c$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private f:Landroidx/camera/camera2/internal/s$c;


# direct methods
.method constructor <init>(Landroidx/camera/camera2/internal/s;Landroidx/camera/camera2/internal/compat/f0;Ljava/util/concurrent/Executor;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/camera/camera2/internal/d2;->d:Z

    iput-object p1, p0, Landroidx/camera/camera2/internal/d2;->a:Landroidx/camera/camera2/internal/s;

    new-instance p1, Landroidx/camera/camera2/internal/e2;

    invoke-direct {p1, p2, v0}, Landroidx/camera/camera2/internal/e2;-><init>(Landroidx/camera/camera2/internal/compat/f0;I)V

    iput-object p1, p0, Landroidx/camera/camera2/internal/d2;->b:Landroidx/camera/camera2/internal/e2;

    iput-object p3, p0, Landroidx/camera/camera2/internal/d2;->c:Ljava/util/concurrent/Executor;

    return-void
.end method

.method private a()V
    .locals 4

    iget-object v0, p0, Landroidx/camera/camera2/internal/d2;->e:Landroidx/concurrent/futures/c$a;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v2, Lx/j$a;

    const-string v3, "Cancelled by another setExposureCompensationIndex()"

    invoke-direct {v2, v3}, Lx/j$a;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroidx/concurrent/futures/c$a;->f(Ljava/lang/Throwable;)Z

    iput-object v1, p0, Landroidx/camera/camera2/internal/d2;->e:Landroidx/concurrent/futures/c$a;

    :cond_0
    iget-object v0, p0, Landroidx/camera/camera2/internal/d2;->f:Landroidx/camera/camera2/internal/s$c;

    if-eqz v0, :cond_1

    iget-object v2, p0, Landroidx/camera/camera2/internal/d2;->a:Landroidx/camera/camera2/internal/s;

    invoke-virtual {v2, v0}, Landroidx/camera/camera2/internal/s;->W(Landroidx/camera/camera2/internal/s$c;)V

    iput-object v1, p0, Landroidx/camera/camera2/internal/d2;->f:Landroidx/camera/camera2/internal/s$c;

    :cond_1
    return-void
.end method


# virtual methods
.method b(Z)V
    .locals 1

    iget-boolean v0, p0, Landroidx/camera/camera2/internal/d2;->d:Z

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput-boolean p1, p0, Landroidx/camera/camera2/internal/d2;->d:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Landroidx/camera/camera2/internal/d2;->b:Landroidx/camera/camera2/internal/e2;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/camera/camera2/internal/e2;->b(I)V

    invoke-direct {p0}, Landroidx/camera/camera2/internal/d2;->a()V

    :cond_1
    return-void
.end method

.method c(Lr/a$a;)V
    .locals 2

    sget-object v0, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AE_EXPOSURE_COMPENSATION:Landroid/hardware/camera2/CaptureRequest$Key;

    iget-object v1, p0, Landroidx/camera/camera2/internal/d2;->b:Landroidx/camera/camera2/internal/e2;

    invoke-virtual {v1}, Landroidx/camera/camera2/internal/e2;->a()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Lr/a$a;->e(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lr/a$a;

    return-void
.end method
