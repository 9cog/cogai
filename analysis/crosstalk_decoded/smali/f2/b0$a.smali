.class Lf2/b0$a;
.super Landroid/location/GnssStatus$Callback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lf2/b0;-><init>(Landroid/content/Context;Lf2/t;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lf2/b0;


# direct methods
.method constructor <init>(Lf2/b0;)V
    .locals 0

    iput-object p1, p0, Lf2/b0$a;->a:Lf2/b0;

    invoke-direct {p0}, Landroid/location/GnssStatus$Callback;-><init>()V

    return-void
.end method


# virtual methods
.method public onSatelliteStatusChanged(Landroid/location/GnssStatus;)V
    .locals 6

    iget-object v0, p0, Lf2/b0$a;->a:Lf2/b0;

    invoke-virtual {p1}, Landroid/location/GnssStatus;->getSatelliteCount()I

    move-result v1

    int-to-double v1, v1

    invoke-static {v0, v1, v2}, Lf2/b0;->c(Lf2/b0;D)D

    iget-object v0, p0, Lf2/b0$a;->a:Lf2/b0;

    const-wide/16 v1, 0x0

    invoke-static {v0, v1, v2}, Lf2/b0;->d(Lf2/b0;D)D

    const/4 v0, 0x0

    :goto_0
    int-to-double v1, v0

    iget-object v3, p0, Lf2/b0$a;->a:Lf2/b0;

    invoke-static {v3}, Lf2/b0;->b(Lf2/b0;)D

    move-result-wide v3

    cmpg-double v5, v1, v3

    if-gez v5, :cond_1

    invoke-virtual {p1, v0}, Landroid/location/GnssStatus;->usedInFix(I)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lf2/b0$a;->a:Lf2/b0;

    invoke-static {v1}, Lf2/b0;->e(Lf2/b0;)D

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method
