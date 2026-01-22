.class public final synthetic Lcom/baseflow/geolocator/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf2/c0;


# instance fields
.field public final synthetic a:Lf7/k$d;


# direct methods
.method public synthetic constructor <init>(Lf7/k$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/baseflow/geolocator/c;->a:Lf7/k$d;

    return-void
.end method


# virtual methods
.method public final a(Landroid/location/Location;)V
    .locals 1

    iget-object v0, p0, Lcom/baseflow/geolocator/c;->a:Lf7/k$d;

    invoke-static {v0, p1}, Lcom/baseflow/geolocator/j;->d(Lf7/k$d;Landroid/location/Location;)V

    return-void
.end method
