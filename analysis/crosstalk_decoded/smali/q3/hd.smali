.class public final Lq3/hd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lq3/eg;

.field private final b:Lq3/ed;

.field private final c:Lq3/cd;

.field private final d:Lq3/td;

.field private final e:Lq3/xd;

.field private final f:Lq3/i3;

.field private final g:Lq3/zf;


# direct methods
.method synthetic constructor <init>(Lq3/fd;Lq3/gd;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/fd;->n(Lq3/fd;)Lq3/eg;

    move-result-object p2

    iput-object p2, p0, Lq3/hd;->a:Lq3/eg;

    invoke-static {p1}, Lq3/fd;->c(Lq3/fd;)Lq3/ed;

    move-result-object p2

    iput-object p2, p0, Lq3/hd;->b:Lq3/ed;

    invoke-static {p1}, Lq3/fd;->b(Lq3/fd;)Lq3/cd;

    move-result-object p2

    iput-object p2, p0, Lq3/hd;->c:Lq3/cd;

    invoke-static {p1}, Lq3/fd;->k(Lq3/fd;)Lq3/td;

    move-result-object p2

    iput-object p2, p0, Lq3/hd;->d:Lq3/td;

    invoke-static {p1}, Lq3/fd;->l(Lq3/fd;)Lq3/xd;

    move-result-object p2

    iput-object p2, p0, Lq3/hd;->e:Lq3/xd;

    invoke-static {p1}, Lq3/fd;->a(Lq3/fd;)Lq3/i3;

    move-result-object p2

    iput-object p2, p0, Lq3/hd;->f:Lq3/i3;

    invoke-static {p1}, Lq3/fd;->m(Lq3/fd;)Lq3/zf;

    move-result-object p1

    iput-object p1, p0, Lq3/hd;->g:Lq3/zf;

    return-void
.end method


# virtual methods
.method public final a()Lq3/i3;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x21
    .end annotation

    iget-object v0, p0, Lq3/hd;->f:Lq3/i3;

    return-object v0
.end method

.method public final b()Lq3/cd;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x3d
    .end annotation

    iget-object v0, p0, Lq3/hd;->c:Lq3/cd;

    return-object v0
.end method

.method public final c()Lq3/ed;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lq3/hd;->b:Lq3/ed;

    return-object v0
.end method

.method public final d()Lq3/td;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x7
    .end annotation

    iget-object v0, p0, Lq3/hd;->d:Lq3/td;

    return-object v0
.end method

.method public final e()Lq3/xd;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x3a
    .end annotation

    iget-object v0, p0, Lq3/hd;->e:Lq3/xd;

    return-object v0
.end method

.method public final f()Lq3/zf;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x6a
    .end annotation

    iget-object v0, p0, Lq3/hd;->g:Lq3/zf;

    return-object v0
.end method

.method public final g()Lq3/eg;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/hd;->a:Lq3/eg;

    return-object v0
.end method
