.class final Landroidx/camera/camera2/internal/i2;
.super Landroidx/camera/camera2/internal/n0;
.source "SourceFile"


# static fields
.field static final c:Landroidx/camera/camera2/internal/i2;


# instance fields
.field private final b:Lu/j;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/camera/camera2/internal/i2;

    new-instance v1, Lu/j;

    invoke-direct {v1}, Lu/j;-><init>()V

    invoke-direct {v0, v1}, Landroidx/camera/camera2/internal/i2;-><init>(Lu/j;)V

    sput-object v0, Landroidx/camera/camera2/internal/i2;->c:Landroidx/camera/camera2/internal/i2;

    return-void
.end method

.method private constructor <init>(Lu/j;)V
    .locals 0

    invoke-direct {p0}, Landroidx/camera/camera2/internal/n0;-><init>()V

    iput-object p1, p0, Landroidx/camera/camera2/internal/i2;->b:Lu/j;

    return-void
.end method


# virtual methods
.method public a(Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/q0$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/impl/u2<",
            "*>;",
            "Landroidx/camera/core/impl/q0$a;",
            ")V"
        }
    .end annotation

    invoke-super {p0, p1, p2}, Landroidx/camera/camera2/internal/n0;->a(Landroidx/camera/core/impl/u2;Landroidx/camera/core/impl/q0$a;)V

    instance-of v0, p1, Landroidx/camera/core/impl/j1;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/camera/core/impl/j1;

    new-instance v0, Lr/a$a;

    invoke-direct {v0}, Lr/a$a;-><init>()V

    invoke-virtual {p1}, Landroidx/camera/core/impl/j1;->X()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Landroidx/camera/camera2/internal/i2;->b:Lu/j;

    invoke-virtual {p1}, Landroidx/camera/core/impl/j1;->S()I

    move-result p1

    invoke-virtual {v1, p1, v0}, Lu/j;->a(ILr/a$a;)V

    :cond_0
    invoke-virtual {v0}, Lr/a$a;->c()Lr/a;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/camera/core/impl/q0$a;->e(Landroidx/camera/core/impl/t0;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "config is not ImageCaptureConfig"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
