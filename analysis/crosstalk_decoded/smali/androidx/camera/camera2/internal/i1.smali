.class final Landroidx/camera/camera2/internal/i1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/h2$d;


# static fields
.field static final a:Landroidx/camera/camera2/internal/i1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/camera/camera2/internal/i1;

    invoke-direct {v0}, Landroidx/camera/camera2/internal/i1;-><init>()V

    sput-object v0, Landroidx/camera/camera2/internal/i1;->a:Landroidx/camera/camera2/internal/i1;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/util/Size;Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/h2$b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Size;",
            "Landroidx/camera/core/impl/u2<",
            "*>;",
            "Landroidx/camera/core/impl/h2$b;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Landroidx/camera/core/impl/u2;->n(Landroidx/camera/core/impl/h2;)Landroidx/camera/core/impl/h2;

    move-result-object v1

    invoke-static {}, Landroidx/camera/core/impl/x1;->S()Landroidx/camera/core/impl/x1;

    move-result-object v2

    invoke-static {}, Landroidx/camera/core/impl/h2;->a()Landroidx/camera/core/impl/h2;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/camera/core/impl/h2;->l()I

    move-result v3

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Landroidx/camera/core/impl/h2;->l()I

    move-result v3

    invoke-virtual {v1}, Landroidx/camera/core/impl/h2;->b()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p3, v2}, Landroidx/camera/core/impl/h2$b;->a(Ljava/util/Collection;)Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v1}, Landroidx/camera/core/impl/h2;->i()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p3, v2}, Landroidx/camera/core/impl/h2$b;->c(Ljava/util/List;)Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v1}, Landroidx/camera/core/impl/h2;->g()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p3, v2}, Landroidx/camera/core/impl/h2$b;->b(Ljava/util/Collection;)Landroidx/camera/core/impl/h2$b;

    invoke-virtual {v1}, Landroidx/camera/core/impl/h2;->d()Landroidx/camera/core/impl/t0;

    move-result-object v2

    :cond_0
    invoke-virtual {p3, v2}, Landroidx/camera/core/impl/h2$b;->r(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    instance-of v1, p2, Landroidx/camera/core/impl/z1;

    if-eqz v1, :cond_1

    invoke-static {p1, p3}, Lu/o;->b(Landroid/util/Size;Landroidx/camera/core/impl/h2$b;)V

    :cond_1
    new-instance p1, Lr/a;

    invoke-direct {p1, p2}, Lr/a;-><init>(Landroidx/camera/core/impl/t0;)V

    invoke-virtual {p1, v3}, Lr/a;->V(I)I

    move-result p2

    invoke-virtual {p3, p2}, Landroidx/camera/core/impl/h2$b;->t(I)Landroidx/camera/core/impl/h2$b;

    invoke-static {}, Landroidx/camera/camera2/internal/m1;->b()Landroid/hardware/camera2/CameraDevice$StateCallback;

    move-result-object p2

    invoke-virtual {p1, p2}, Lr/a;->W(Landroid/hardware/camera2/CameraDevice$StateCallback;)Landroid/hardware/camera2/CameraDevice$StateCallback;

    move-result-object p2

    invoke-virtual {p3, p2}, Landroidx/camera/core/impl/h2$b;->e(Landroid/hardware/camera2/CameraDevice$StateCallback;)Landroidx/camera/core/impl/h2$b;

    invoke-static {}, Landroidx/camera/camera2/internal/l1;->b()Landroid/hardware/camera2/CameraCaptureSession$StateCallback;

    move-result-object p2

    invoke-virtual {p1, p2}, Lr/a;->Z(Landroid/hardware/camera2/CameraCaptureSession$StateCallback;)Landroid/hardware/camera2/CameraCaptureSession$StateCallback;

    move-result-object p2

    invoke-virtual {p3, p2}, Landroidx/camera/core/impl/h2$b;->k(Landroid/hardware/camera2/CameraCaptureSession$StateCallback;)Landroidx/camera/core/impl/h2$b;

    invoke-static {}, Landroidx/camera/camera2/internal/m0;->c()Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;

    move-result-object p2

    invoke-virtual {p1, p2}, Lr/a;->Y(Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;)Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;

    move-result-object p2

    invoke-static {p2}, Landroidx/camera/camera2/internal/r1;->d(Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;)Landroidx/camera/camera2/internal/r1;

    move-result-object p2

    invoke-virtual {p3, p2}, Landroidx/camera/core/impl/h2$b;->d(Landroidx/camera/core/impl/k;)Landroidx/camera/core/impl/h2$b;

    invoke-static {}, Landroidx/camera/core/impl/u1;->V()Landroidx/camera/core/impl/u1;

    move-result-object p2

    sget-object v1, Lr/a;->M:Landroidx/camera/core/impl/t0$a;

    invoke-static {}, Lr/c;->e()Lr/c;

    move-result-object v2

    invoke-virtual {p1, v2}, Lr/a;->S(Lr/c;)Lr/c;

    move-result-object v2

    invoke-virtual {p2, v1, v2}, Landroidx/camera/core/impl/u1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    sget-object v1, Lr/a;->O:Landroidx/camera/core/impl/t0$a;

    invoke-virtual {p1, v0}, Lr/a;->X(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v1, v0}, Landroidx/camera/core/impl/u1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    sget-object v0, Lr/a;->I:Landroidx/camera/core/impl/t0$a;

    const-wide/16 v1, -0x1

    invoke-virtual {p1, v1, v2}, Lr/a;->a0(J)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, Landroidx/camera/core/impl/u1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    invoke-virtual {p3, p2}, Landroidx/camera/core/impl/h2$b;->g(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    invoke-virtual {p1}, Lr/a;->T()Lw/j;

    move-result-object p1

    invoke-virtual {p3, p1}, Landroidx/camera/core/impl/h2$b;->g(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/h2$b;

    return-void
.end method
