.class public final Lq3/td;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lq3/rc;

.field private final b:Lq3/bh;

.field private final c:Lq3/k1;

.field private final d:Lq3/k1;

.field private final e:Lq3/lc;


# direct methods
.method synthetic constructor <init>(Lq3/rd;Lq3/sd;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/rd;->d(Lq3/rd;)Lq3/rc;

    move-result-object p2

    iput-object p2, p0, Lq3/td;->a:Lq3/rc;

    invoke-static {p1}, Lq3/rd;->k(Lq3/rd;)Lq3/bh;

    move-result-object p2

    iput-object p2, p0, Lq3/td;->b:Lq3/bh;

    invoke-static {p1}, Lq3/rd;->a(Lq3/rd;)Lq3/k1;

    move-result-object p2

    iput-object p2, p0, Lq3/td;->c:Lq3/k1;

    invoke-static {p1}, Lq3/rd;->b(Lq3/rd;)Lq3/k1;

    move-result-object p2

    iput-object p2, p0, Lq3/td;->d:Lq3/k1;

    invoke-static {p1}, Lq3/rd;->c(Lq3/rd;)Lq3/lc;

    move-result-object p1

    iput-object p1, p0, Lq3/td;->e:Lq3/lc;

    return-void
.end method


# virtual methods
.method public final a()Lq3/k1;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x3
    .end annotation

    iget-object v0, p0, Lq3/td;->c:Lq3/k1;

    return-object v0
.end method

.method public final b()Lq3/k1;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x4
    .end annotation

    iget-object v0, p0, Lq3/td;->d:Lq3/k1;

    return-object v0
.end method

.method public final c()Lq3/lc;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x5
    .end annotation

    iget-object v0, p0, Lq3/td;->e:Lq3/lc;

    return-object v0
.end method

.method public final d()Lq3/rc;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/td;->a:Lq3/rc;

    return-object v0
.end method

.method public final e()Lq3/bh;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lq3/td;->b:Lq3/bh;

    return-object v0
.end method
