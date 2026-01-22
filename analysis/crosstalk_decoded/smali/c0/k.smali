.class public interface abstract Lc0/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/d2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/camera/core/impl/d2;"
    }
.end annotation


# static fields
.field public static final C:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public static final D:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Ljava/lang/Class<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Ljava/lang/String;

    const-string v1, "camerax.core.target.name"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lc0/k;->C:Landroidx/camera/core/impl/t0$a;

    const-class v0, Ljava/lang/Class;

    const-string v1, "camerax.core.target.class"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lc0/k;->D:Landroidx/camera/core/impl/t0$a;

    return-void
.end method


# virtual methods
.method public abstract G()Ljava/lang/String;
.end method

.method public abstract z(Ljava/lang/String;)Ljava/lang/String;
.end method
