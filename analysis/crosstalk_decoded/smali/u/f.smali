.class public Lu/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lt/q;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-class v0, Lt/q;

    invoke-static {v0}, Lt/l;->a(Ljava/lang/Class;)Landroidx/camera/core/impl/a2;

    move-result-object v0

    check-cast v0, Lt/q;

    iput-object v0, p0, Lu/f;->a:Lt/q;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;I)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I)",
            "Ljava/util/List<",
            "Landroidx/camera/core/impl/l2;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lu/f;->a:Lt/q;

    if-nez v0, :cond_0

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    return-object p1

    :cond_0
    invoke-virtual {v0, p1, p2}, Lt/q;->d(Ljava/lang/String;I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
