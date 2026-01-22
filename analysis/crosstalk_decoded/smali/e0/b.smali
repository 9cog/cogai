.class public Le0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Landroidx/camera/core/impl/b2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/camera/core/impl/b2;

    invoke-static {}, Le0/c;->a()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/camera/core/impl/b2;-><init>(Ljava/util/List;)V

    sput-object v0, Le0/b;->a:Landroidx/camera/core/impl/b2;

    return-void
.end method

.method public static a(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Landroidx/camera/core/impl/a2;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    sget-object v0, Le0/b;->a:Landroidx/camera/core/impl/b2;

    invoke-virtual {v0, p0}, Landroidx/camera/core/impl/b2;->b(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;

    move-result-object p0

    return-object p0
.end method

.method public static b()Landroidx/camera/core/impl/b2;
    .locals 1

    sget-object v0, Le0/b;->a:Landroidx/camera/core/impl/b2;

    return-object v0
.end method
