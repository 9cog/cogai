.class Lcom/baseflow/geolocator/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf7/d$d;


# instance fields
.field private final e:Lg2/b;

.field private f:Lf7/d;

.field private g:Landroid/content/Context;

.field private h:Landroid/app/Activity;

.field private i:Lcom/baseflow/geolocator/GeolocatorLocationService;

.field private j:Lf2/k;

.field private k:Lf2/p;


# direct methods
.method public constructor <init>(Lg2/b;Lf2/k;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/baseflow/geolocator/m;->e:Lg2/b;

    iput-object p2, p0, Lcom/baseflow/geolocator/m;->j:Lf2/k;

    return-void
.end method

.method public static synthetic c(Lf7/d$b;Le2/b;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/baseflow/geolocator/m;->g(Lf7/d$b;Le2/b;)V

    return-void
.end method

.method public static synthetic d(Lf7/d$b;Landroid/location/Location;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/baseflow/geolocator/m;->f(Lf7/d$b;Landroid/location/Location;)V

    return-void
.end method

.method private e(Z)V
    .locals 2

    const-string v0, "FlutterGeolocator"

    const-string v1, "Geolocator position updates stopped"

    invoke-static {v0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, p0, Lcom/baseflow/geolocator/m;->i:Lcom/baseflow/geolocator/GeolocatorLocationService;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->c(Z)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/baseflow/geolocator/m;->i:Lcom/baseflow/geolocator/GeolocatorLocationService;

    invoke-virtual {p1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->q()V

    iget-object p1, p0, Lcom/baseflow/geolocator/m;->i:Lcom/baseflow/geolocator/GeolocatorLocationService;

    invoke-virtual {p1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->e()V

    goto :goto_0

    :cond_0
    const-string p1, "There is still another flutter engine connected, not stopping location service"

    invoke-static {v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    iget-object p1, p0, Lcom/baseflow/geolocator/m;->k:Lf2/p;

    if-eqz p1, :cond_1

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->j:Lf2/k;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lf2/k;->g(Lf2/p;)V

    const/4 p1, 0x0

    iput-object p1, p0, Lcom/baseflow/geolocator/m;->k:Lf2/p;

    :cond_1
    return-void
.end method

.method private static synthetic f(Lf7/d$b;Landroid/location/Location;)V
    .locals 0

    invoke-static {p1}, Lf2/s;->b(Landroid/location/Location;)Ljava/util/Map;

    move-result-object p1

    invoke-interface {p0, p1}, Lf7/d$b;->success(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic g(Lf7/d$b;Le2/b;)V
    .locals 2

    invoke-virtual {p1}, Le2/b;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Le2/b;->i()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    invoke-interface {p0, v0, p1, v1}, Lf7/d$b;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 0

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lcom/baseflow/geolocator/m;->e(Z)V

    return-void
.end method

.method public b(Ljava/lang/Object;Lf7/d$b;)V
    .locals 5

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lcom/baseflow/geolocator/m;->e:Lg2/b;

    iget-object v2, p0, Lcom/baseflow/geolocator/m;->g:Landroid/content/Context;

    invoke-virtual {v1, v2}, Lg2/b;->e(Landroid/content/Context;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object p1, Le2/b;->permissionDenied:Le2/b;

    invoke-virtual {p1}, Le2/b;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Le2/b;->i()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v1, p1, v0}, Lf7/d$b;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_0
    .catch Le2/c; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/baseflow/geolocator/m;->i:Lcom/baseflow/geolocator/GeolocatorLocationService;

    const-string v2, "FlutterGeolocator"

    if-nez v1, :cond_1

    const-string p1, "Location background service has not started correctly"

    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_1
    check-cast p1, Ljava/util/Map;

    const/4 v1, 0x0

    if-eqz p1, :cond_2

    const-string v3, "forceLocationManager"

    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-interface {p1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :cond_2
    invoke-static {p1}, Lf2/t;->e(Ljava/util/Map;)Lf2/t;

    move-result-object v3

    if-eqz p1, :cond_3

    const-string v0, "foregroundNotificationConfig"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-static {p1}, Lf2/d;->i(Ljava/util/Map;)Lf2/d;

    move-result-object v0

    :cond_3
    if-eqz v0, :cond_4

    const-string p1, "Geolocator position updates started using Android foreground service"

    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lcom/baseflow/geolocator/m;->i:Lcom/baseflow/geolocator/GeolocatorLocationService;

    invoke-virtual {p1, v1, v3, p2}, Lcom/baseflow/geolocator/GeolocatorLocationService;->p(ZLf2/t;Lf7/d$b;)V

    iget-object p1, p0, Lcom/baseflow/geolocator/m;->i:Lcom/baseflow/geolocator/GeolocatorLocationService;

    invoke-virtual {p1, v0}, Lcom/baseflow/geolocator/GeolocatorLocationService;->f(Lf2/d;)V

    goto :goto_0

    :cond_4
    const-string p1, "Geolocator position updates started"

    invoke-static {v2, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lcom/baseflow/geolocator/m;->j:Lf2/k;

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->g:Landroid/content/Context;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p1, v0, v1, v3}, Lf2/k;->a(Landroid/content/Context;ZLf2/t;)Lf2/p;

    move-result-object p1

    iput-object p1, p0, Lcom/baseflow/geolocator/m;->k:Lf2/p;

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->j:Lf2/k;

    iget-object v1, p0, Lcom/baseflow/geolocator/m;->h:Landroid/app/Activity;

    new-instance v2, Lcom/baseflow/geolocator/k;

    invoke-direct {v2, p2}, Lcom/baseflow/geolocator/k;-><init>(Lf7/d$b;)V

    new-instance v3, Lcom/baseflow/geolocator/l;

    invoke-direct {v3, p2}, Lcom/baseflow/geolocator/l;-><init>(Lf7/d$b;)V

    invoke-virtual {v0, p1, v1, v2, v3}, Lf2/k;->f(Lf2/p;Landroid/app/Activity;Lf2/c0;Le2/a;)V

    :goto_0
    return-void

    :catch_0
    sget-object p1, Le2/b;->permissionDefinitionsNotFound:Le2/b;

    invoke-virtual {p1}, Le2/b;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Le2/b;->i()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, v1, p1, v0}, Lf7/d$b;->error(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public h(Landroid/app/Activity;)V
    .locals 1

    if-nez p1, :cond_0

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->k:Lf2/p;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->f:Lf7/d;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/baseflow/geolocator/m;->k()V

    :cond_0
    iput-object p1, p0, Lcom/baseflow/geolocator/m;->h:Landroid/app/Activity;

    return-void
.end method

.method public i(Lcom/baseflow/geolocator/GeolocatorLocationService;)V
    .locals 0

    iput-object p1, p0, Lcom/baseflow/geolocator/m;->i:Lcom/baseflow/geolocator/GeolocatorLocationService;

    return-void
.end method

.method j(Landroid/content/Context;Lf7/c;)V
    .locals 2

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->f:Lf7/d;

    if-eqz v0, :cond_0

    const-string v0, "FlutterGeolocator"

    const-string v1, "Setting a event call handler before the last was disposed."

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lcom/baseflow/geolocator/m;->k()V

    :cond_0
    new-instance v0, Lf7/d;

    const-string v1, "flutter.baseflow.com/geolocator_updates_android"

    invoke-direct {v0, p2, v1}, Lf7/d;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/baseflow/geolocator/m;->f:Lf7/d;

    invoke-virtual {v0, p0}, Lf7/d;->d(Lf7/d$d;)V

    iput-object p1, p0, Lcom/baseflow/geolocator/m;->g:Landroid/content/Context;

    return-void
.end method

.method k()V
    .locals 2

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->f:Lf7/d;

    if-nez v0, :cond_0

    const-string v0, "FlutterGeolocator"

    const-string v1, "Tried to stop listening when no MethodChannel had been initialized."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/baseflow/geolocator/m;->e(Z)V

    iget-object v0, p0, Lcom/baseflow/geolocator/m;->f:Lf7/d;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lf7/d;->d(Lf7/d$d;)V

    iput-object v1, p0, Lcom/baseflow/geolocator/m;->f:Lf7/d;

    return-void
.end method
