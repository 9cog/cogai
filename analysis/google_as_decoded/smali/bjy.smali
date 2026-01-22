.class public final Lbjy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnda;
.implements Lndf;
.implements Lndl;
.implements Lndw;


# instance fields
.field private a:Lneh;

.field private final b:Lbkc;

.field private final c:Lbjy;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lbkc;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p0, p0, Lbjy;->c:Lbjy;

    iput-object p1, p0, Lbjy;->b:Lbkc;

    new-instance p1, Lbki;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lbki;-><init>(I)V

    invoke-static {p1}, Lnec;->c(Lneh;)Lneh;

    move-result-object p1

    iput-object p1, p0, Lbjy;->a:Lneh;

    return-void
.end method


# virtual methods
.method public final a()Lncz;
    .locals 0

    .line 1
    iget-object p0, p0, Lbjy;->a:Lneh;

    .line 2
    .line 3
    invoke-interface {p0}, Lneh;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lncz;

    .line 8
    .line 9
    return-object p0
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final c()Liru;
    .locals 2

    .line 1
    new-instance v0, Liru;

    .line 2
    .line 3
    iget-object v1, p0, Lbjy;->b:Lbkc;

    .line 4
    .line 5
    iget-object p0, p0, Lbjy;->c:Lbjy;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0}, Liru;-><init>(Lbkc;Lbjy;)V

    .line 8
    .line 9
    .line 10
    return-object v0
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
