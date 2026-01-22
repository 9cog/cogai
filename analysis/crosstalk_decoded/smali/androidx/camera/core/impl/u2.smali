.class public interface abstract Landroidx/camera/core/impl/u2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc0/k;
.implements Lc0/o;
.implements Landroidx/camera/core/impl/l1;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/impl/u2$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/camera/core/w;",
        ">",
        "Ljava/lang/Object;",
        "Lc0/k<",
        "TT;>;",
        "Lc0/o;",
        "Landroidx/camera/core/impl/l1;"
    }
.end annotation


# static fields
.field public static final A:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/v2$b;",
            ">;"
        }
    .end annotation
.end field

.field public static final r:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/h2;",
            ">;"
        }
    .end annotation
.end field

.field public static final s:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/q0;",
            ">;"
        }
    .end annotation
.end field

.field public static final t:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/h2$d;",
            ">;"
        }
    .end annotation
.end field

.field public static final u:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/q0$b;",
            ">;"
        }
    .end annotation
.end field

.field public static final v:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final w:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Lx/q;",
            ">;"
        }
    .end annotation
.end field

.field public static final x:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field

.field public static final y:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final z:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Landroidx/camera/core/impl/h2;

    const-string v1, "camerax.core.useCase.defaultSessionConfig"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->r:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/q0;

    const-string v1, "camerax.core.useCase.defaultCaptureConfig"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->s:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/h2$d;

    const-string v1, "camerax.core.useCase.sessionConfigUnpacker"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->t:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/q0$b;

    const-string v1, "camerax.core.useCase.captureConfigUnpacker"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->u:Landroidx/camera/core/impl/t0$a;

    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const-string v1, "camerax.core.useCase.surfaceOccupancyPriority"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->v:Landroidx/camera/core/impl/t0$a;

    const-class v0, Lx/q;

    const-string v1, "camerax.core.useCase.cameraSelector"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->w:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroid/util/Range;

    const-string v1, "camerax.core.useCase.targetFrameRate"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->x:Landroidx/camera/core/impl/t0$a;

    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    const-string v1, "camerax.core.useCase.zslDisabled"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v1

    sput-object v1, Landroidx/camera/core/impl/u2;->y:Landroidx/camera/core/impl/t0$a;

    const-string v1, "camerax.core.useCase.highResolutionDisabled"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->z:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/v2$b;

    const-string v1, "camerax.core.useCase.captureType"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/u2;->A:Landroidx/camera/core/impl/t0$a;

    return-void
.end method


# virtual methods
.method public abstract D()Landroidx/camera/core/impl/v2$b;
.end method

.method public abstract E(Landroid/util/Range;)Landroid/util/Range;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;)",
            "Landroid/util/Range<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end method

.method public abstract I(I)I
.end method

.method public abstract K(Lx/q;)Lx/q;
.end method

.method public abstract N(Landroidx/camera/core/impl/h2$d;)Landroidx/camera/core/impl/h2$d;
.end method

.method public abstract m(Z)Z
.end method

.method public abstract n(Landroidx/camera/core/impl/h2;)Landroidx/camera/core/impl/h2;
.end method

.method public abstract r(Landroidx/camera/core/impl/q0$b;)Landroidx/camera/core/impl/q0$b;
.end method

.method public abstract t(Z)Z
.end method

.method public abstract u()I
.end method

.method public abstract w(Landroidx/camera/core/impl/q0;)Landroidx/camera/core/impl/q0;
.end method
