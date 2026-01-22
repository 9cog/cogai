.class public final Lr3/z7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/Long;

.field private final b:Lr3/x7;

.field private final c:Lr3/r7;

.field private final d:Ljava/lang/Integer;

.field private final e:Ljava/lang/Integer;

.field private final f:Ljava/lang/Integer;

.field private final g:Ljava/lang/Integer;


# direct methods
.method synthetic constructor <init>(Lr3/w7;Lr3/y7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lr3/w7;->o(Lr3/w7;)Ljava/lang/Long;

    move-result-object p2

    iput-object p2, p0, Lr3/z7;->a:Ljava/lang/Long;

    invoke-static {p1}, Lr3/w7;->i(Lr3/w7;)Lr3/x7;

    move-result-object p2

    iput-object p2, p0, Lr3/z7;->b:Lr3/x7;

    invoke-static {p1}, Lr3/w7;->a(Lr3/w7;)Lr3/r7;

    move-result-object p2

    iput-object p2, p0, Lr3/z7;->c:Lr3/r7;

    invoke-static {p1}, Lr3/w7;->k(Lr3/w7;)Ljava/lang/Integer;

    move-result-object p2

    iput-object p2, p0, Lr3/z7;->d:Ljava/lang/Integer;

    invoke-static {p1}, Lr3/w7;->m(Lr3/w7;)Ljava/lang/Integer;

    move-result-object p2

    iput-object p2, p0, Lr3/z7;->e:Ljava/lang/Integer;

    invoke-static {p1}, Lr3/w7;->l(Lr3/w7;)Ljava/lang/Integer;

    move-result-object p2

    iput-object p2, p0, Lr3/z7;->f:Ljava/lang/Integer;

    invoke-static {p1}, Lr3/w7;->n(Lr3/w7;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lr3/z7;->g:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final a()Lr3/r7;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x3
    .end annotation

    iget-object v0, p0, Lr3/z7;->c:Lr3/r7;

    return-object v0
.end method

.method public final b()Lr3/x7;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x2
    .end annotation

    iget-object v0, p0, Lr3/z7;->b:Lr3/x7;

    return-object v0
.end method

.method public final c()Ljava/lang/Integer;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x4
    .end annotation

    iget-object v0, p0, Lr3/z7;->d:Ljava/lang/Integer;

    return-object v0
.end method

.method public final d()Ljava/lang/Integer;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x6
    .end annotation

    iget-object v0, p0, Lr3/z7;->f:Ljava/lang/Integer;

    return-object v0
.end method

.method public final e()Ljava/lang/Integer;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x5
    .end annotation

    iget-object v0, p0, Lr3/z7;->e:Ljava/lang/Integer;

    return-object v0
.end method

.method public final f()Ljava/lang/Integer;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x7
    .end annotation

    iget-object v0, p0, Lr3/z7;->g:Ljava/lang/Integer;

    return-object v0
.end method

.method public final g()Ljava/lang/Long;
    .locals 1
    .annotation build Lr3/j;
        zza = 0x1
    .end annotation

    iget-object v0, p0, Lr3/z7;->a:Ljava/lang/Long;

    return-object v0
.end method
