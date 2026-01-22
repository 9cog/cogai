.class Landroidx/core/location/m$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/location/LocationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/location/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field volatile a:Landroidx/core/location/m$c;

.field final b:Ljava/util/concurrent/Executor;


# direct methods
.method public static synthetic a(Landroidx/core/location/m$d;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/core/location/m$d;->l(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Landroidx/core/location/m$d;Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/core/location/m$d;->m(Ljava/lang/String;ILandroid/os/Bundle;)V

    return-void
.end method

.method public static synthetic c(Landroidx/core/location/m$d;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/core/location/m$d;->j(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic d(Landroidx/core/location/m$d;I)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/core/location/m$d;->h(I)V

    return-void
.end method

.method public static synthetic e(Landroidx/core/location/m$d;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/core/location/m$d;->k(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic f(Landroidx/core/location/m$d;Landroid/location/Location;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/core/location/m$d;->i(Landroid/location/Location;)V

    return-void
.end method

.method private synthetic h(I)V
    .locals 1

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Landroidx/core/location/m$c;->b:Landroidx/core/location/l;

    invoke-interface {v0, p1}, Landroidx/core/location/l;->onFlushComplete(I)V

    return-void
.end method

.method private synthetic i(Landroid/location/Location;)V
    .locals 1

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Landroidx/core/location/m$c;->b:Landroidx/core/location/l;

    invoke-interface {v0, p1}, Landroid/location/LocationListener;->onLocationChanged(Landroid/location/Location;)V

    return-void
.end method

.method private synthetic j(Ljava/util/List;)V
    .locals 1

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Landroidx/core/location/m$c;->b:Landroidx/core/location/l;

    invoke-interface {v0, p1}, Landroidx/core/location/l;->onLocationChanged(Ljava/util/List;)V

    return-void
.end method

.method private synthetic k(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Landroidx/core/location/m$c;->b:Landroidx/core/location/l;

    invoke-interface {v0, p1}, Landroidx/core/location/l;->onProviderDisabled(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic l(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Landroidx/core/location/m$c;->b:Landroidx/core/location/l;

    invoke-interface {v0, p1}, Landroidx/core/location/l;->onProviderEnabled(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic m(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v0, Landroidx/core/location/m$c;->b:Landroidx/core/location/l;

    invoke-interface {v0, p1, p2, p3}, Landroidx/core/location/l;->onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method public g()Landroidx/core/location/m$c;
    .locals 1

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    invoke-static {v0}, Lw0/c;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/core/location/m$c;

    return-object v0
.end method

.method public n()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    return-void
.end method

.method public onFlushComplete(I)V
    .locals 2

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/core/location/m$d;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/core/location/r;

    invoke-direct {v1, p0, p1}, Landroidx/core/location/r;-><init>(Landroidx/core/location/m$d;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onLocationChanged(Landroid/location/Location;)V
    .locals 2

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/core/location/m$d;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/core/location/u;

    invoke-direct {v1, p0, p1}, Landroidx/core/location/u;-><init>(Landroidx/core/location/m$d;Landroid/location/Location;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onLocationChanged(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroid/location/Location;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/core/location/m$d;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/core/location/s;

    invoke-direct {v1, p0, p1}, Landroidx/core/location/s;-><init>(Landroidx/core/location/m$d;Ljava/util/List;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onProviderDisabled(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/core/location/m$d;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/core/location/t;

    invoke-direct {v1, p0, p1}, Landroidx/core/location/t;-><init>(Landroidx/core/location/m$d;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onProviderEnabled(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/core/location/m$d;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/core/location/q;

    invoke-direct {v1, p0, p1}, Landroidx/core/location/q;-><init>(Landroidx/core/location/m$d;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Landroidx/core/location/m$d;->a:Landroidx/core/location/m$c;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/core/location/m$d;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Landroidx/core/location/v;

    invoke-direct {v1, p0, p1, p2, p3}, Landroidx/core/location/v;-><init>(Landroidx/core/location/m$d;Ljava/lang/String;ILandroid/os/Bundle;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
