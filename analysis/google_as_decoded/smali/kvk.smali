.class abstract Lkvk;
.super Lkvf;
.source "PG"


# instance fields
.field private final a:Lkwg;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/util/UUID;Lkwg;Lnvp;)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2, p4}, Lkvf;-><init>(Ljava/lang/String;Ljava/util/UUID;Lnvp;)V

    iget-boolean p1, p3, Lkwg;->d:Z

    .line 4
    invoke-static {p1}, Lhgz;->aa(Z)V

    iput-object p3, p0, Lkvk;->a:Lkwg;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lkwl;Lkwg;Lnvp;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p4}, Lkvf;-><init>(Ljava/lang/String;Lkwl;Lnvp;)V

    iget-boolean p1, p3, Lkwg;->d:Z

    .line 2
    invoke-static {p1}, Lhgz;->aa(Z)V

    iput-object p3, p0, Lkvk;->a:Lkwg;

    return-void
.end method


# virtual methods
.method public final g()Lkwg;
    .locals 1

    .line 1
    iget-object v0, p0, Lkvk;->a:Lkwg;

    .line 2
    .line 3
    invoke-virtual {p0}, Lkvk;->i()Lkwg;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-static {v0, p0}, Lkwg;->d(Lkwg;Lkwg;)Lkwg;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public h(Lknj;)Lkwd;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkvk;->g()Lkwg;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lkxa;->a:Lkxa;

    .line 6
    .line 7
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lkwg;->g(Lknj;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    if-nez p1, :cond_1

    .line 15
    .line 16
    iget-object p0, p0, Lkwg;->c:Lqa;

    .line 17
    .line 18
    sget-object p1, Lkwg;->e:Lknj;

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Lqa;->containsKey(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    if-eqz p0, :cond_0

    .line 25
    .line 26
    const/4 p0, 0x2

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x3

    .line 29
    :goto_0
    invoke-static {p0}, Lkwd;->a(I)Lkwd;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    new-instance p0, Lkwd;

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    invoke-direct {p0, p1}, Lkwd;-><init>(I)V

    .line 38
    .line 39
    .line 40
    :goto_1
    return-object p0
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
