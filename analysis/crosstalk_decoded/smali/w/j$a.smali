.class public final Lw/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lx/a0<",
        "Lw/j;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Landroidx/camera/core/impl/u1;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Landroidx/camera/core/impl/u1;->V()Landroidx/camera/core/impl/u1;

    move-result-object v0

    iput-object v0, p0, Lw/j$a;->a:Landroidx/camera/core/impl/u1;

    return-void
.end method

.method public static synthetic c(Lw/j$a;Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0$a;)Z
    .locals 0

    invoke-static {p0, p1, p2}, Lw/j$a;->f(Lw/j$a;Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0$a;)Z

    move-result p0

    return p0
.end method

.method public static e(Landroidx/camera/core/impl/t0;)Lw/j$a;
    .locals 3

    new-instance v0, Lw/j$a;

    invoke-direct {v0}, Lw/j$a;-><init>()V

    new-instance v1, Lw/i;

    invoke-direct {v1, v0, p0}, Lw/i;-><init>(Lw/j$a;Landroidx/camera/core/impl/t0;)V

    const-string v2, "camera2.captureRequest.option."

    invoke-interface {p0, v2, v1}, Landroidx/camera/core/impl/t0;->p(Ljava/lang/String;Landroidx/camera/core/impl/t0$b;)V

    return-object v0
.end method

.method private static synthetic f(Lw/j$a;Landroidx/camera/core/impl/t0;Landroidx/camera/core/impl/t0$a;)Z
    .locals 1

    invoke-virtual {p0}, Lw/j$a;->a()Landroidx/camera/core/impl/t1;

    move-result-object p0

    invoke-interface {p1, p2}, Landroidx/camera/core/impl/t0;->B(Landroidx/camera/core/impl/t0$a;)Landroidx/camera/core/impl/t0$c;

    move-result-object v0

    invoke-interface {p1, p2}, Landroidx/camera/core/impl/t0;->a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {p0, p2, v0, p1}, Landroidx/camera/core/impl/t1;->o(Landroidx/camera/core/impl/t0$a;Landroidx/camera/core/impl/t0$c;Ljava/lang/Object;)V

    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public a()Landroidx/camera/core/impl/t1;
    .locals 1

    iget-object v0, p0, Lw/j$a;->a:Landroidx/camera/core/impl/u1;

    return-object v0
.end method

.method public d()Lw/j;
    .locals 2

    new-instance v0, Lw/j;

    iget-object v1, p0, Lw/j$a;->a:Landroidx/camera/core/impl/u1;

    invoke-static {v1}, Landroidx/camera/core/impl/x1;->T(Landroidx/camera/core/impl/t0;)Landroidx/camera/core/impl/x1;

    move-result-object v1

    invoke-direct {v0, v1}, Lw/j;-><init>(Landroidx/camera/core/impl/t0;)V

    return-object v0
.end method

.method public g(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)Lw/j$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<ValueT:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/hardware/camera2/CaptureRequest$Key<",
            "TValueT;>;TValueT;)",
            "Lw/j$a;"
        }
    .end annotation

    invoke-static {p1}, Lr/a;->R(Landroid/hardware/camera2/CaptureRequest$Key;)Landroidx/camera/core/impl/t0$a;

    move-result-object p1

    iget-object v0, p0, Lw/j$a;->a:Landroidx/camera/core/impl/u1;

    invoke-virtual {v0, p1, p2}, Landroidx/camera/core/impl/u1;->v(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)V

    return-object p0
.end method
