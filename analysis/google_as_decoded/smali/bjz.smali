.class public final Lbjz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnct;
.implements Lndw;


# instance fields
.field public a:Lneh;

.field public final b:Lbkc;

.field public final c:Lbjx;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lbkc;Lbjx;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbjz;->b:Lbkc;

    iput-object p2, p0, Lbjz;->c:Lbjx;

    new-instance p2, Lbkh;

    invoke-direct {p2, p1}, Lbkh;-><init>(Lbkc;)V

    invoke-static {p2}, Lnej;->b(Lneh;)Lneh;

    move-result-object p1

    iput-object p1, p0, Lbjz;->a:Lneh;

    return-void
.end method


# virtual methods
.method public final a()Licq;
    .locals 2

    .line 1
    iget-object v0, p0, Lbjz;->a:Lneh;

    .line 2
    .line 3
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Loan;

    .line 8
    .line 9
    iget-object p0, p0, Lbjz;->b:Lbkc;

    .line 10
    .line 11
    iget-object p0, p0, Lbkc;->I:Lneh;

    .line 12
    .line 13
    invoke-interface {p0}, Lneh;->a()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lmar;

    .line 18
    .line 19
    new-instance v1, Licq;

    .line 20
    .line 21
    invoke-direct {v1, v0, p0}, Licq;-><init>(Loan;Lmar;)V

    .line 22
    .line 23
    .line 24
    return-object v1
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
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

.method public final b()Lpar;
    .locals 0

    .line 1
    iget-object p0, p0, Lbjz;->c:Lbjx;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbjx;->f()Lpar;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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
