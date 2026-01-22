.class public final Lbkb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lndw;


# instance fields
.field public final a:Landroid/app/Service;

.field public b:Lneh;

.field public c:Lneh;

.field public d:Lneh;

.field public final e:Lbkc;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lbkc;Landroid/app/Service;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbkb;->e:Lbkc;

    iput-object p2, p0, Lbkb;->a:Landroid/app/Service;

    sget-object p2, Lbkm;->b:Lneh;

    iput-object p2, p0, Lbkb;->b:Lneh;

    new-instance p2, Lbkk;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p2, p1, v0, v1}, Lbkk;-><init>(Ljava/lang/Object;II)V

    iput-object p2, p0, Lbkb;->c:Lneh;

    new-instance p2, Lbkk;

    invoke-direct {p2, p1, v1, v1}, Lbkk;-><init>(Ljava/lang/Object;II)V

    iput-object p2, p0, Lbkb;->d:Lneh;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 3

    .line 1
    iget-object v0, p0, Lbkb;->e:Lbkc;

    .line 2
    .line 3
    invoke-virtual {v0}, Lbkc;->j()Lhfq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sget v1, Leor;->a:I

    .line 12
    .line 13
    new-instance v1, Leoq;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v0, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Liyi;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Leoq;-><init>(Liyi;)V

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lbkb;->e:Lbkc;

    .line 26
    .line 27
    iget-object p0, p0, Lbkc;->gY:Lneh;

    .line 28
    .line 29
    invoke-interface {p0}, Lneh;->a()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Leot;

    .line 34
    .line 35
    invoke-static {v1, p0}, Llhz;->J(Ljava/lang/Object;Ljava/lang/Object;)Llhz;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
