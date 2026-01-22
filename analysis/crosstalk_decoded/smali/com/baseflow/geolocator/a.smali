.class public Lcom/baseflow/geolocator/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lx6/a;
.implements Ly6/a;


# instance fields
.field private final e:Lg2/b;

.field private final f:Lf2/k;

.field private final g:Lf2/m;

.field private h:Lcom/baseflow/geolocator/GeolocatorLocationService;

.field private i:Lcom/baseflow/geolocator/j;

.field private j:Lcom/baseflow/geolocator/m;

.field private final k:Landroid/content/ServiceConnection;

.field private l:Lcom/baseflow/geolocator/b;

.field private m:Ly6/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/baseflow/geolocator/a$a;

    invoke-direct {v0, p0}, Lcom/baseflow/geolocator/a$a;-><init>(Lcom/baseflow/geolocator/a;)V

    iput-object v0, p0, Lcom/baseflow/geolocator/a;->k:Landroid/content/ServiceConnection;

    invoke-static {}, Lg2/b;->b()Lg2/b;

    move-result-object v0

    iput-object v0, p0, Lcom/baseflow/geolocator/a;->e:Lg2/b;

    invoke-static {}, Lf2/k;->b()Lf2/k;

    move-result-object v0

    iput-object v0, p0, Lcom/baseflow/geolocator/a;->f:Lf2/k;

    invoke-static {}, Lf2/m;->a()Lf2/m;

    move-result-object v0

    iput-object v0, p0, Lcom/baseflow/geolocator/a;->g:Lf2/m;

    return-void
.end method

.method static synthetic a(Lcom/baseflow/geolocator/a;Lcom/baseflow/geolocator/GeolocatorLocationService;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/baseflow/geolocator/a;->g(Lcom/baseflow/geolocator/GeolocatorLocationService;)V

    return-void
.end method

.method static synthetic b(Lcom/baseflow/geolocator/a;)Lcom/baseflow/geolocator/GeolocatorLocationService;
    .locals 0

    iget-object p0, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    return-object p0
.end method

.method static synthetic c(Lcom/baseflow/geolocator/a;Lcom/baseflow/geolocator/GeolocatorLocationService;)Lcom/baseflow/geolocator/GeolocatorLocationService;
    .locals 0

    iput-object p1, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    return-object p1
.end method

.method private d(Landroid/content/Context;)V
    .locals 3

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/baseflow/geolocator/GeolocatorLocationService;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v1, p0, Lcom/baseflow/geolocator/a;->k:Landroid/content/ServiceConnection;

    const/4 v2, 0x1

    invoke-virtual {p1, v0, v1, v2}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    return-void
.end method

.method private e()V
    .locals 2

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/baseflow/geolocator/a;->f:Lf2/k;

    invoke-interface {v0, v1}, Ly6/c;->b(Lf7/m;)V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    iget-object v1, p0, Lcom/baseflow/geolocator/a;->e:Lg2/b;

    invoke-interface {v0, v1}, Ly6/c;->c(Lf7/p;)V

    :cond_0
    return-void
.end method

.method private f()V
    .locals 2

    const-string v0, "FlutterGeolocator"

    const-string v1, "Disposing Geolocator services"

    invoke-static {v0, v1}, Lr6/b;->a(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->i:Lcom/baseflow/geolocator/j;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/baseflow/geolocator/j;->x()V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->i:Lcom/baseflow/geolocator/j;

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/j;->v(Landroid/app/Activity;)V

    iput-object v1, p0, Lcom/baseflow/geolocator/a;->i:Lcom/baseflow/geolocator/j;

    :cond_0
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->j:Lcom/baseflow/geolocator/m;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/baseflow/geolocator/m;->k()V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->j:Lcom/baseflow/geolocator/m;

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/m;->i(Lcom/baseflow/geolocator/GeolocatorLocationService;)V

    iput-object v1, p0, Lcom/baseflow/geolocator/a;->j:Lcom/baseflow/geolocator/m;

    :cond_1
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->l:Lcom/baseflow/geolocator/b;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/b;->d(Landroid/content/Context;)V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->l:Lcom/baseflow/geolocator/b;

    invoke-virtual {v0}, Lcom/baseflow/geolocator/b;->f()V

    iput-object v1, p0, Lcom/baseflow/geolocator/a;->l:Lcom/baseflow/geolocator/b;

    :cond_2
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->n(Landroid/app/Activity;)V

    :cond_3
    return-void
.end method

.method private g(Lcom/baseflow/geolocator/GeolocatorLocationService;)V
    .locals 2

    const-string v0, "FlutterGeolocator"

    const-string v1, "Initializing Geolocator services"

    invoke-static {v0, v1}, Lr6/b;->a(Ljava/lang/String;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->f:Lf2/k;

    invoke-virtual {p1, v0}, Lcom/baseflow/geolocator/GeolocatorLocationService;->o(Lf2/k;)V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    invoke-virtual {v0}, Lcom/baseflow/geolocator/GeolocatorLocationService;->g()V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->j:Lcom/baseflow/geolocator/m;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lcom/baseflow/geolocator/m;->i(Lcom/baseflow/geolocator/GeolocatorLocationService;)V

    :cond_0
    return-void
.end method

.method private h()V
    .locals 2

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/baseflow/geolocator/a;->f:Lf2/k;

    invoke-interface {v0, v1}, Ly6/c;->a(Lf7/m;)V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    iget-object v1, p0, Lcom/baseflow/geolocator/a;->e:Lg2/b;

    invoke-interface {v0, v1}, Ly6/c;->e(Lf7/p;)V

    :cond_0
    return-void
.end method

.method private i(Landroid/content/Context;)V
    .locals 1

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/baseflow/geolocator/GeolocatorLocationService;->h()V

    :cond_0
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->k:Landroid/content/ServiceConnection;

    invoke-virtual {p1, v0}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    return-void
.end method


# virtual methods
.method public onAttachedToActivity(Ly6/c;)V
    .locals 2

    const-string v0, "FlutterGeolocator"

    const-string v1, "Attaching Geolocator to activity"

    invoke-static {v0, v1}, Lr6/b;->a(Ljava/lang/String;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    invoke-direct {p0}, Lcom/baseflow/geolocator/a;->h()V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->i:Lcom/baseflow/geolocator/j;

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/j;->v(Landroid/app/Activity;)V

    :cond_0
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->j:Lcom/baseflow/geolocator/m;

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/baseflow/geolocator/m;->h(Landroid/app/Activity;)V

    :cond_1
    iget-object p1, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    if-eqz p1, :cond_2

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    invoke-interface {v0}, Ly6/c;->getActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/baseflow/geolocator/GeolocatorLocationService;->n(Landroid/app/Activity;)V

    :cond_2
    return-void
.end method

.method public onAttachedToEngine(Lx6/a$b;)V
    .locals 4

    new-instance v0, Lcom/baseflow/geolocator/j;

    iget-object v1, p0, Lcom/baseflow/geolocator/a;->e:Lg2/b;

    iget-object v2, p0, Lcom/baseflow/geolocator/a;->f:Lf2/k;

    iget-object v3, p0, Lcom/baseflow/geolocator/a;->g:Lf2/m;

    invoke-direct {v0, v1, v2, v3}, Lcom/baseflow/geolocator/j;-><init>(Lg2/b;Lf2/k;Lf2/m;)V

    iput-object v0, p0, Lcom/baseflow/geolocator/a;->i:Lcom/baseflow/geolocator/j;

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/baseflow/geolocator/j;->w(Landroid/content/Context;Lf7/c;)V

    new-instance v0, Lcom/baseflow/geolocator/m;

    iget-object v1, p0, Lcom/baseflow/geolocator/a;->e:Lg2/b;

    iget-object v2, p0, Lcom/baseflow/geolocator/a;->f:Lf2/k;

    invoke-direct {v0, v1, v2}, Lcom/baseflow/geolocator/m;-><init>(Lg2/b;Lf2/k;)V

    iput-object v0, p0, Lcom/baseflow/geolocator/a;->j:Lcom/baseflow/geolocator/m;

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/baseflow/geolocator/m;->j(Landroid/content/Context;Lf7/c;)V

    new-instance v0, Lcom/baseflow/geolocator/b;

    invoke-direct {v0}, Lcom/baseflow/geolocator/b;-><init>()V

    iput-object v0, p0, Lcom/baseflow/geolocator/a;->l:Lcom/baseflow/geolocator/b;

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/b;->d(Landroid/content/Context;)V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->l:Lcom/baseflow/geolocator/b;

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p1}, Lx6/a$b;->b()Lf7/c;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/baseflow/geolocator/b;->e(Landroid/content/Context;Lf7/c;)V

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/baseflow/geolocator/a;->d(Landroid/content/Context;)V

    return-void
.end method

.method public onDetachedFromActivity()V
    .locals 2

    const-string v0, "FlutterGeolocator"

    const-string v1, "Detaching Geolocator from activity"

    invoke-static {v0, v1}, Lr6/b;->a(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/baseflow/geolocator/a;->e()V

    iget-object v0, p0, Lcom/baseflow/geolocator/a;->i:Lcom/baseflow/geolocator/j;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/j;->v(Landroid/app/Activity;)V

    :cond_0
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->j:Lcom/baseflow/geolocator/m;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/m;->h(Landroid/app/Activity;)V

    :cond_1
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->h:Lcom/baseflow/geolocator/GeolocatorLocationService;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->n(Landroid/app/Activity;)V

    :cond_2
    iget-object v0, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    if-eqz v0, :cond_3

    iput-object v1, p0, Lcom/baseflow/geolocator/a;->m:Ly6/c;

    :cond_3
    return-void
.end method

.method public onDetachedFromActivityForConfigChanges()V
    .locals 0

    invoke-virtual {p0}, Lcom/baseflow/geolocator/a;->onDetachedFromActivity()V

    return-void
.end method

.method public onDetachedFromEngine(Lx6/a$b;)V
    .locals 0

    invoke-virtual {p1}, Lx6/a$b;->a()Landroid/content/Context;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/baseflow/geolocator/a;->i(Landroid/content/Context;)V

    invoke-direct {p0}, Lcom/baseflow/geolocator/a;->f()V

    return-void
.end method

.method public onReattachedToActivityForConfigChanges(Ly6/c;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/baseflow/geolocator/a;->onAttachedToActivity(Ly6/c;)V

    return-void
.end method
