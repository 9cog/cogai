.class public final synthetic Lc0/j;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method public static a(Lc0/k;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lc0/k;->C:Landroidx/camera/core/impl/t0$a;

    invoke-interface {p0, v0}, Landroidx/camera/core/impl/d2;->a(Landroidx/camera/core/impl/t0$a;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method

.method public static b(Lc0/k;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lc0/k;->C:Landroidx/camera/core/impl/t0$a;

    invoke-interface {p0, v0, p1}, Landroidx/camera/core/impl/d2;->d(Landroidx/camera/core/impl/t0$a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method
