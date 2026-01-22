.class public interface abstract Landroidx/camera/core/impl/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/d2;


# static fields
.field public static final a:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/v2;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/h1;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/impl/i2;",
            ">;"
        }
    .end annotation
.end field

.field public static final e:Landroidx/camera/core/impl/t0$a;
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

    const-class v0, Landroidx/camera/core/impl/v2;

    const-string v1, "camerax.core.camera.useCaseConfigFactory"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/w;->a:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/h1;

    const-string v1, "camerax.core.camera.compatibilityId"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/w;->b:Landroidx/camera/core/impl/t0$a;

    const-class v0, Ljava/lang/Integer;

    const-string v1, "camerax.core.camera.useCaseCombinationRequiredRule"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/w;->c:Landroidx/camera/core/impl/t0$a;

    const-class v0, Landroidx/camera/core/impl/i2;

    const-string v1, "camerax.core.camera.SessionProcessor"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/w;->d:Landroidx/camera/core/impl/t0$a;

    const-class v0, Ljava/lang/Boolean;

    const-string v1, "camerax.core.camera.isZslDisabled"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Landroidx/camera/core/impl/w;->e:Landroidx/camera/core/impl/t0$a;

    return-void
.end method


# virtual methods
.method public abstract A()I
.end method

.method public abstract L()Landroidx/camera/core/impl/h1;
.end method

.method public abstract Q(Landroidx/camera/core/impl/i2;)Landroidx/camera/core/impl/i2;
.end method

.method public abstract f()Landroidx/camera/core/impl/v2;
.end method
