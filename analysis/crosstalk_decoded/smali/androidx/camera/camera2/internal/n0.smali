.class Landroidx/camera/camera2/internal/n0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/q0$b;


# static fields
.field static final a:Landroidx/camera/camera2/internal/n0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/camera/camera2/internal/n0;

    invoke-direct {v0}, Landroidx/camera/camera2/internal/n0;-><init>()V

    sput-object v0, Landroidx/camera/camera2/internal/n0;->a:Landroidx/camera/camera2/internal/n0;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/q0$a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/u2<",
            "*>;",
            "Landroidx/camera/core/impl/q0$a;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Landroidx/camera/core/impl/u2;->w(Landroidx/camera/core/impl/q0;)Landroidx/camera/core/impl/q0;

    move-result-object v0

    invoke-static {}, Landroidx/camera/core/impl/x1;->S()Landroidx/camera/core/impl/x1;

    move-result-object v1

    invoke-static {}, Landroidx/camera/core/impl/q0;->a()Landroidx/camera/core/impl/q0;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/camera/core/impl/q0;->h()I

    move-result v2

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/camera/core/impl/q0;->h()I

    move-result v2

    invoke-virtual {v0}, Landroidx/camera/core/impl/q0;->b()Ljava/util/List;

    move-result-object v1

    invoke-virtual {p2, v1}, Landroidx/camera/core/impl/q0$a;->a(Ljava/util/Collection;)V

    invoke-virtual {v0}, Landroidx/camera/core/impl/q0;->e()Landroidx/camera/core/impl/t0;

    move-result-object v1

    :cond_0
    invoke-virtual {p2, v1}, Landroidx/camera/core/impl/q0$a;->q(Landroidx/camera/core/impl/t0;)V

    new-instance v0, Lr/a;

    invoke-direct {v0, p1}, Lr/a;-><init>(Landroidx/camera/core/impl/t0;)V

    invoke-virtual {v0, v2}, Lr/a;->V(I)I

    move-result p1

    invoke-virtual {p2, p1}, Landroidx/camera/core/impl/q0$a;->r(I)V

    invoke-static {}, Landroidx/camera/camera2/internal/m0;->c()Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;

    move-result-object p1

    invoke-virtual {v0, p1}, Lr/a;->Y(Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;)Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;

    move-result-object p1

    invoke-static {p1}, Landroidx/camera/camera2/internal/r1;->d(Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;)Landroidx/camera/camera2/internal/r1;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/camera/core/impl/q0$a;->c(Landroidx/camera/core/impl/k;)V

    invoke-virtual {v0}, Lr/a;->T()Lw/j;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/camera/core/impl/q0$a;->e(Landroidx/camera/core/impl/t0;)V

    return-void
.end method
