.class public final Lq3/rc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/Long;

.field private final b:Lq3/dd;

.field private final c:Ljava/lang/Boolean;

.field private final d:Ljava/lang/Boolean;

.field private final e:Ljava/lang/Boolean;


# direct methods
.method synthetic constructor <init>(Lq3/pc;Lq3/qc;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lq3/pc;->k(Lq3/pc;)Ljava/lang/Long;

    move-result-object p2

    iput-object p2, p0, Lq3/rc;->a:Ljava/lang/Long;

    invoke-static {p1}, Lq3/pc;->g(Lq3/pc;)Lq3/dd;

    move-result-object p2

    iput-object p2, p0, Lq3/rc;->b:Lq3/dd;

    invoke-static {p1}, Lq3/pc;->j(Lq3/pc;)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p0, Lq3/rc;->c:Ljava/lang/Boolean;

    invoke-static {p1}, Lq3/pc;->h(Lq3/pc;)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, p0, Lq3/rc;->d:Ljava/lang/Boolean;

    invoke-static {p1}, Lq3/pc;->i(Lq3/pc;)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Lq3/rc;->e:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public final a()Lq3/dd;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lq3/rc;->b:Lq3/dd;

    return-object v0
.end method

.method public final b()Ljava/lang/Boolean;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x4
    .end annotation

    iget-object v0, p0, Lq3/rc;->d:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final c()Ljava/lang/Boolean;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x5
    .end annotation

    iget-object v0, p0, Lq3/rc;->e:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final d()Ljava/lang/Boolean;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x3
    .end annotation

    iget-object v0, p0, Lq3/rc;->c:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final e()Ljava/lang/Long;
    .locals 1
    .annotation build Lq3/r2;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lq3/rc;->a:Ljava/lang/Long;

    return-object v0
.end method
