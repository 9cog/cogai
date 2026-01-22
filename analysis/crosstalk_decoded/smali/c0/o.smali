.class public interface abstract Lc0/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/d2;


# static fields
.field public static final F:Landroidx/camera/core/impl/t0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/camera/core/impl/t0$a<",
            "Landroidx/camera/core/w$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-class v0, Landroidx/camera/core/w$b;

    const-string v1, "camerax.core.useCaseEventCallback"

    invoke-static {v1, v0}, Landroidx/camera/core/impl/t0$a;->a(Ljava/lang/String;Ljava/lang/Class;)Landroidx/camera/core/impl/t0$a;

    move-result-object v0

    sput-object v0, Lc0/o;->F:Landroidx/camera/core/impl/t0$a;

    return-void
.end method


# virtual methods
.method public abstract M(Landroidx/camera/core/w$b;)Landroidx/camera/core/w$b;
.end method
