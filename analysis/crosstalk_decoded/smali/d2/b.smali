.class public final synthetic Ld2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le2/a;


# instance fields
.field public final synthetic a:Lf7/d$b;


# direct methods
.method public synthetic constructor <init>(Lf7/d$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ld2/b;->a:Lf7/d$b;

    return-void
.end method


# virtual methods
.method public final a(Le2/b;)V
    .locals 1

    iget-object v0, p0, Ld2/b;->a:Lf7/d$b;

    invoke-static {v0, p1}, Lcom/baseflow/geolocator/GeolocatorLocationService;->b(Lf7/d$b;Le2/b;)V

    return-void
.end method
