.class public final Lq3/ec;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/Long;

.field private final b:Ljava/lang/Long;

.field private final c:Ljava/lang/Long;

.field private final d:Ljava/lang/Long;

.field private final e:Ljava/lang/Long;

.field private final f:Ljava/lang/Long;


# direct methods
.method synthetic constructor <init>(Lq3/cc;Lq3/dc;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/cc;->j(Lq3/cc;)Ljava/lang/Long;

    move-result-object p2

    iput-object p2, p0, Lq3/ec;->a:Ljava/lang/Long;

    invoke-static {p1}, Lq3/cc;->l(Lq3/cc;)Ljava/lang/Long;

    move-result-object p2

    iput-object p2, p0, Lq3/ec;->b:Ljava/lang/Long;

    invoke-static {p1}, Lq3/cc;->h(Lq3/cc;)Ljava/lang/Long;

    move-result-object p2

    iput-object p2, p0, Lq3/ec;->c:Ljava/lang/Long;

    invoke-static {p1}, Lq3/cc;->i(Lq3/cc;)Ljava/lang/Long;

    move-result-object p2

    iput-object p2, p0, Lq3/ec;->d:Ljava/lang/Long;

    invoke-static {p1}, Lq3/cc;->k(Lq3/cc;)Ljava/lang/Long;

    move-result-object p2

    iput-object p2, p0, Lq3/ec;->e:Ljava/lang/Long;

    invoke-static {p1}, Lq3/cc;->m(Lq3/cc;)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lq3/ec;->f:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Long;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x3
    .end annotation

    iget-object v0, p0, Lq3/ec;->c:Ljava/lang/Long;

    return-object v0
.end method

.method public final b()Ljava/lang/Long;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x4
    .end annotation

    iget-object v0, p0, Lq3/ec;->d:Ljava/lang/Long;

    return-object v0
.end method

.method public final c()Ljava/lang/Long;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/ec;->a:Ljava/lang/Long;

    return-object v0
.end method

.method public final d()Ljava/lang/Long;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x5
    .end annotation

    iget-object v0, p0, Lq3/ec;->e:Ljava/lang/Long;

    return-object v0
.end method

.method public final e()Ljava/lang/Long;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lq3/ec;->b:Ljava/lang/Long;

    return-object v0
.end method

.method public final f()Ljava/lang/Long;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x6
    .end annotation

    iget-object v0, p0, Lq3/ec;->f:Ljava/lang/Long;

    return-object v0
.end method
