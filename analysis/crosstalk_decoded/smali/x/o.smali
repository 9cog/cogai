.class public interface abstract Lx/o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroidx/camera/core/impl/h1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {v0}, Landroidx/camera/core/impl/h1;->a(Ljava/lang/Object;)Landroidx/camera/core/impl/h1;

    move-result-object v0

    sput-object v0, Lx/o;->a:Landroidx/camera/core/impl/h1;

    return-void
.end method


# virtual methods
.method public abstract a()Landroidx/camera/core/impl/h1;
.end method

.method public abstract b(Ljava/util/List;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lx/p;",
            ">;)",
            "Ljava/util/List<",
            "Lx/p;",
            ">;"
        }
    .end annotation
.end method
