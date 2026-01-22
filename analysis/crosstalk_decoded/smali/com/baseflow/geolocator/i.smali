.class public final synthetic Lcom/baseflow/geolocator/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le2/a;


# instance fields
.field public final synthetic a:Lcom/baseflow/geolocator/j;

.field public final synthetic b:[Z

.field public final synthetic c:Lf2/p;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Lf7/k$d;


# direct methods
.method public synthetic constructor <init>(Lcom/baseflow/geolocator/j;[ZLf2/p;Ljava/lang/String;Lf7/k$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/baseflow/geolocator/i;->a:Lcom/baseflow/geolocator/j;

    iput-object p2, p0, Lcom/baseflow/geolocator/i;->b:[Z

    iput-object p3, p0, Lcom/baseflow/geolocator/i;->c:Lf2/p;

    iput-object p4, p0, Lcom/baseflow/geolocator/i;->d:Ljava/lang/String;

    iput-object p5, p0, Lcom/baseflow/geolocator/i;->e:Lf7/k$d;

    return-void
.end method


# virtual methods
.method public final a(Le2/b;)V
    .locals 6

    iget-object v0, p0, Lcom/baseflow/geolocator/i;->a:Lcom/baseflow/geolocator/j;

    iget-object v1, p0, Lcom/baseflow/geolocator/i;->b:[Z

    iget-object v2, p0, Lcom/baseflow/geolocator/i;->c:Lf2/p;

    iget-object v3, p0, Lcom/baseflow/geolocator/i;->d:Ljava/lang/String;

    iget-object v4, p0, Lcom/baseflow/geolocator/i;->e:Lf7/k$d;

    move-object v5, p1

    invoke-static/range {v0 .. v5}, Lcom/baseflow/geolocator/j;->a(Lcom/baseflow/geolocator/j;[ZLf2/p;Ljava/lang/String;Lf7/k$d;Le2/b;)V

    return-void
.end method
