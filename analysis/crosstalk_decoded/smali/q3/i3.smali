.class public final Lq3/i3;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lq3/g3;

.field private final b:Ljava/lang/Integer;

.field private final c:Lq3/ec;


# direct methods
.method synthetic constructor <init>(Lq3/d3;Lq3/h3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/d3;->d(Lq3/d3;)Lq3/g3;

    move-result-object p2

    iput-object p2, p0, Lq3/i3;->a:Lq3/g3;

    invoke-static {p1}, Lq3/d3;->g(Lq3/d3;)Ljava/lang/Integer;

    move-result-object p2

    iput-object p2, p0, Lq3/i3;->b:Ljava/lang/Integer;

    invoke-static {p1}, Lq3/d3;->f(Lq3/d3;)Lq3/ec;

    move-result-object p1

    iput-object p1, p0, Lq3/i3;->c:Lq3/ec;

    return-void
.end method


# virtual methods
.method public final a()Lq3/g3;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/i3;->a:Lq3/g3;

    return-object v0
.end method

.method public final b()Lq3/ec;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x3
    .end annotation

    iget-object v0, p0, Lq3/i3;->c:Lq3/ec;

    return-object v0
.end method

.method public final c()Ljava/lang/Integer;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lq3/i3;->b:Ljava/lang/Integer;

    return-object v0
.end method
