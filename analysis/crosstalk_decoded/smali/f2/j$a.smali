.class Lf2/j$a;
.super Lt3/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/j;-><init>(Landroid/content/Context;Lf2/t;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lf2/t;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Lf2/j;


# direct methods
.method constructor <init>(Lf2/j;Lf2/t;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lf2/j$a;->c:Lf2/j;

    iput-object p2, p0, Lf2/j$a;->a:Lf2/t;

    iput-object p3, p0, Lf2/j$a;->b:Landroid/content/Context;

    invoke-direct {p0}, Lt3/e;-><init>()V

    return-void
.end method


# virtual methods
.method public declared-synchronized a(Lcom/google/android/gms/location/LocationAvailability;)V
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Lcom/google/android/gms/location/LocationAvailability;->b()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lf2/j$a;->c:Lf2/j;

    iget-object v0, p0, Lf2/j$a;->b:Landroid/content/Context;

    invoke-virtual {p1, v0}, Lf2/j;->r(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {p1}, Lf2/j;->m(Lf2/j;)Le2/a;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {p1}, Lf2/j;->m(Lf2/j;)Le2/a;

    move-result-object p1

    sget-object v0, Le2/b;->locationServicesDisabled:Le2/b;

    invoke-interface {p1, v0}, Le2/a;->a(Le2/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized b(Lcom/google/android/gms/location/LocationResult;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {v0}, Lf2/j;->j(Lf2/j;)Lf2/c0;

    move-result-object v0

    if-nez v0, :cond_1

    const-string p1, "FlutterGeolocator"

    const-string v0, "LocationCallback was called with empty locationResult or no positionChangedCallback was registered."

    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {p1}, Lf2/j;->l(Lf2/j;)Lt3/b;

    move-result-object p1

    iget-object v0, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {v0}, Lf2/j;->k(Lf2/j;)Lt3/e;

    move-result-object v0

    invoke-interface {p1, v0}, Lt3/b;->c(Lt3/e;)Lw3/l;

    iget-object p1, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {p1}, Lf2/j;->m(Lf2/j;)Le2/a;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {p1}, Lf2/j;->m(Lf2/j;)Le2/a;

    move-result-object p1

    sget-object v0, Le2/b;->errorWhileAcquiringPosition:Le2/b;

    invoke-interface {p1, v0}, Le2/a;->a(Le2/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    invoke-virtual {p1}, Lcom/google/android/gms/location/LocationResult;->b()Landroid/location/Location;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez p1, :cond_2

    monitor-exit p0

    return-void

    :cond_2
    :try_start_2
    invoke-virtual {p1}, Landroid/location/Location;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_3

    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    invoke-virtual {p1, v0}, Landroid/location/Location;->setExtras(Landroid/os/Bundle;)V

    :cond_3
    iget-object v0, p0, Lf2/j$a;->a:Lf2/t;

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Landroid/location/Location;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "geolocator_use_mslAltitude"

    iget-object v2, p0, Lf2/j$a;->a:Lf2/t;

    invoke-virtual {v2}, Lf2/t;->d()Z

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_4
    iget-object v0, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {v0}, Lf2/j;->n(Lf2/j;)Lf2/b0;

    move-result-object v0

    invoke-virtual {v0, p1}, Lf2/b0;->f(Landroid/location/Location;)V

    iget-object v0, p0, Lf2/j$a;->c:Lf2/j;

    invoke-static {v0}, Lf2/j;->j(Lf2/j;)Lf2/c0;

    move-result-object v0

    invoke-interface {v0, p1}, Lf2/c0;->a(Landroid/location/Location;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
