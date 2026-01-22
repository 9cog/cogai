.class final Lfdf;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Lfdh;


# direct methods
.method public constructor <init>(Lfdh;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lfdf;->a:Lfdh;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lewi;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lewi;

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p1, Lewi;->b:Ljava/lang/String;

    .line 14
    .line 15
    sget-object v2, Lfdh;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v2, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v2, 0x1

    .line 22
    if-nez v0, :cond_0

    .line 23
    .line 24
    iget-object p0, p0, Lfdf;->a:Lfdh;

    .line 25
    .line 26
    iget-object v0, p1, Lewi;->a:Levx;

    .line 27
    .line 28
    sget-object v3, Levx;->b:Levx;

    .line 29
    .line 30
    if-eq v0, v3, :cond_1

    .line 31
    .line 32
    iget-object p0, p0, Lfdh;->b:Lhdy;

    .line 33
    .line 34
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lexb;

    .line 39
    .line 40
    iget-boolean p0, p0, Lexb;->C:Z

    .line 41
    .line 42
    if-eqz p0, :cond_0

    .line 43
    .line 44
    iget-object p0, p1, Lewi;->a:Levx;

    .line 45
    .line 46
    sget-object p1, Levx;->c:Levx;

    .line 47
    .line 48
    if-ne p0, p1, :cond_0

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    move v1, v2

    .line 52
    :cond_1
    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
