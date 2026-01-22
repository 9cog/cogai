.class public final Lbka;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lncq;
.implements Lndn;
.implements Lndw;


# instance fields
.field private a:Lneh;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>([B)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Lbki;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Lbki;-><init>(I)V

    invoke-static {p1}, Lnec;->c(Lneh;)Lneh;

    move-result-object p1

    iput-object p1, p0, Lbka;->a:Lneh;

    return-void
.end method


# virtual methods
.method public final a()Lncz;
    .locals 0

    .line 1
    iget-object p0, p0, Lbka;->a:Lneh;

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
