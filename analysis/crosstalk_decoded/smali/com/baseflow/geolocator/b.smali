.class public Lcom/baseflow/geolocator/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf7/d$d;


# instance fields
.field private e:Lf7/d;

.field private f:Landroid/content/Context;

.field private g:Lf2/v;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private c()V
    .locals 2

    iget-object v0, p0, Lcom/baseflow/geolocator/b;->f:Landroid/content/Context;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/baseflow/geolocator/b;->g:Lf2/v;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Lcom/baseflow/geolocator/b;->c()V

    return-void
.end method

.method public b(Ljava/lang/Object;Lf7/d$b;)V
    .locals 2

    iget-object p1, p0, Lcom/baseflow/geolocator/b;->f:Landroid/content/Context;

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Landroid/content/IntentFilter;

    const-string v0, "android.location.PROVIDERS_CHANGED"

    invoke-direct {p1, v0}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const-string v0, "android.intent.action.PROVIDER_CHANGED"

    invoke-virtual {p1, v0}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    new-instance v0, Lf2/v;

    invoke-direct {v0, p2}, Lf2/v;-><init>(Lf7/d$b;)V

    iput-object v0, p0, Lcom/baseflow/geolocator/b;->g:Lf2/v;

    iget-object p2, p0, Lcom/baseflow/geolocator/b;->f:Landroid/content/Context;

    const/4 v1, 0x2

    invoke-static {p2, v0, p1, v1}, Landroidx/core/content/a;->k(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    return-void
.end method

.method d(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/baseflow/geolocator/b;->f:Landroid/content/Context;

    return-void
.end method

.method e(Landroid/content/Context;Lf7/c;)V
    .locals 2

    iget-object v0, p0, Lcom/baseflow/geolocator/b;->e:Lf7/d;

    if-eqz v0, :cond_0

    const-string v0, "LocationServiceHandler"

    const-string v1, "Setting a event call handler before the last was disposed."

    invoke-static {v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lcom/baseflow/geolocator/b;->f()V

    :cond_0
    new-instance v0, Lf7/d;

    const-string v1, "flutter.baseflow.com/geolocator_service_updates_android"

    invoke-direct {v0, p2, v1}, Lf7/d;-><init>(Lf7/c;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/baseflow/geolocator/b;->e:Lf7/d;

    invoke-virtual {v0, p0}, Lf7/d;->d(Lf7/d$d;)V

    iput-object p1, p0, Lcom/baseflow/geolocator/b;->f:Landroid/content/Context;

    return-void
.end method

.method f()V
    .locals 2

    iget-object v0, p0, Lcom/baseflow/geolocator/b;->e:Lf7/d;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/baseflow/geolocator/b;->c()V

    iget-object v0, p0, Lcom/baseflow/geolocator/b;->e:Lf7/d;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lf7/d;->d(Lf7/d$d;)V

    iput-object v1, p0, Lcom/baseflow/geolocator/b;->e:Lf7/d;

    return-void
.end method
