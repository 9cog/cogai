.class public final synthetic Ld2/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf2/c0;


# instance fields
.field public final synthetic a:Lf7/d$b;


# direct methods
.method public synthetic constructor <init>(Lf7/d$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld2/a;->a:Lf7/d$b;

    return-void
.end method


# virtual methods
.method public final a(Landroid/location/Location;)V
    .locals 1

    iget-object v0, p0, Ld2/a;->a:Lf7/d$b;

    invoke-static {v0, p1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->a(Lf7/d$b;Landroid/location/Location;)V

    return-void
.end method
