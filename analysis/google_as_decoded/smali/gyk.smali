.class final Lgyk;
.super Lkyz;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkyz;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method protected final synthetic a(Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p1, Lgvs;

    .line 2
    .line 3
    iget-object p0, p1, Lgvs;->d:Lgvq;

    .line 4
    .line 5
    iget-object p0, p0, Lgvq;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p1, Lgvs;->c:Lgvq;

    .line 8
    .line 9
    iget-object v0, v0, Lgvq;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-boolean p1, p1, Lgvs;->e:Z

    .line 12
    .line 13
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    filled-new-array {p0, v0, p1}, [Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {p0}, Lj$/util/Objects;->hash([Ljava/lang/Object;)I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    return p0
.end method

.method protected final synthetic b(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p1, Lgvs;

    .line 2
    .line 3
    iget-object p0, p1, Lgvs;->d:Lgvq;

    .line 4
    .line 5
    check-cast p2, Lgvs;

    .line 6
    .line 7
    iget-object v0, p2, Lgvs;->d:Lgvq;

    .line 8
    .line 9
    iget-object p0, p0, Lgvq;->c:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v0, v0, Lgvq;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    iget-object p0, p1, Lgvs;->c:Lgvq;

    .line 20
    .line 21
    iget-object v0, p2, Lgvs;->c:Lgvq;

    .line 22
    .line 23
    iget-object p0, p0, Lgvq;->c:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v0, v0, Lgvq;->c:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    iget-boolean p0, p1, Lgvs;->e:Z

    .line 34
    .line 35
    iget-boolean p1, p2, Lgvs;->e:Z

    .line 36
    .line 37
    if-ne p0, p1, :cond_0

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_0
    const/4 p0, 0x0

    .line 42
    return p0
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
