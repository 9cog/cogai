.class public Lmns;
.super Lmmg;
.source "PG"

# interfaces
.implements Lmpl;


# instance fields
.field public final a:Lmnz;

.field public b:Lmnz;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lmnz;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lmmg;-><init>()V

    iput-object p1, p0, Lmns;->a:Lmnz;

    invoke-virtual {p1}, Lmnz;->isMutable()Z

    move-result p1

    if-nez p1, :cond_0

    .line 3
    invoke-virtual {p0}, Lmns;->l()Lmnz;

    move-result-object p1

    iput-object p1, p0, Lmns;->b:Lmnz;

    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Default instance must be immutable."

    .line 5
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private static ap(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lmpt;->a:Lmpt;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lmpt;->b(Ljava/lang/Object;)Lmpz;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0, p0, p1}, Lmpz;->h(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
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
.end method


# virtual methods
.method public final A(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfos;

    .line 15
    .line 16
    sget-object v0, Lfos;->a:Lfos;

    .line 17
    .line 18
    iget-object v0, p0, Lfos;->Y:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lfos;->Y:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lfos;->Y:Lmoo;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final B(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfos;

    .line 15
    .line 16
    sget-object v0, Lfos;->a:Lfos;

    .line 17
    .line 18
    iget-object v0, p0, Lfos;->P:Lmof;

    .line 19
    .line 20
    invoke-interface {v0}, Lmof;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmof;)Lmof;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lfos;->P:Lmof;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lfos;->P:Lmof;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final C(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfos;

    .line 15
    .line 16
    sget-object v0, Lfos;->a:Lfos;

    .line 17
    .line 18
    iget-object v0, p0, Lfos;->O:Lmof;

    .line 19
    .line 20
    invoke-interface {v0}, Lmof;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmof;)Lmof;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lfos;->O:Lmof;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lfos;->O:Lmof;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final D(Lfos;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfos;

    .line 15
    .line 16
    sget-object v0, Lfos;->a:Lfos;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lfos;->e:Lmoo;

    .line 22
    .line 23
    invoke-interface {v0}, Lmoo;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lfos;->e:Lmoo;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lfos;->e:Lmoo;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final E(Lfoz;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfoy;

    .line 15
    .line 16
    sget-object v0, Lfoy;->a:Lfoy;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lfoy;->a()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lfoy;->e:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final F(Lfov;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfoz;

    .line 15
    .line 16
    sget-object v0, Lfoz;->a:Lfoz;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lfoz;->a()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lfoz;->d:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final G(Lfpa;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfoz;

    .line 15
    .line 16
    sget-object v0, Lfoz;->a:Lfoz;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lfoz;->b()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lfoz;->e:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final H(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfpa;

    .line 15
    .line 16
    sget-object v0, Lfpa;->a:Lfpa;

    .line 17
    .line 18
    invoke-virtual {p0}, Lfpa;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lfpa;->e:Lmof;

    .line 22
    .line 23
    invoke-interface {p0, p1}, Lmof;->g(I)V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final I(Lfow;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfpa;

    .line 15
    .line 16
    sget-object v0, Lfpa;->a:Lfpa;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lfpa;->b()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lfpa;->c:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final J(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgaw;

    .line 15
    .line 16
    sget-object v0, Lgaw;->a:Lgaw;

    .line 17
    .line 18
    iget-object v0, p0, Lgaw;->f:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lgaw;->f:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lgaw;->f:Lmoo;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final K(Lgbc;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgaw;

    .line 15
    .line 16
    sget-object v0, Lgaw;->a:Lgaw;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lgaw;->c:Lmoo;

    .line 22
    .line 23
    invoke-interface {v0}, Lmoo;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lgaw;->c:Lmoo;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lgaw;->c:Lmoo;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final L(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgba;

    .line 15
    .line 16
    sget-object v0, Lgba;->a:Lmog;

    .line 17
    .line 18
    iget-object v0, p0, Lgba;->d:Lmof;

    .line 19
    .line 20
    invoke-interface {v0}, Lmof;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmof;)Lmof;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lgba;->d:Lmof;

    .line 31
    .line 32
    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lgax;

    .line 47
    .line 48
    iget-object v1, p0, Lgba;->d:Lmof;

    .line 49
    .line 50
    iget v0, v0, Lgax;->D:I

    .line 51
    .line 52
    invoke-interface {v1, v0}, Lmof;->g(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    return-void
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

.method public final M(Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgbc;

    .line 15
    .line 16
    sget-object v0, Lgbc;->a:Lgbc;

    .line 17
    .line 18
    invoke-virtual {p0}, Lgbc;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lgbc;->d:Lmoo;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final N(Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgbc;

    .line 15
    .line 16
    sget-object v0, Lgbc;->a:Lgbc;

    .line 17
    .line 18
    invoke-virtual {p0}, Lgbc;->b()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lgbc;->c:Lmoo;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final O(Lgay;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgbc;

    .line 15
    .line 16
    sget-object v0, Lgbc;->a:Lgbc;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lgbc;->a()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lgbc;->d:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final P(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgbc;

    .line 15
    .line 16
    sget-object v0, Lgbc;->a:Lgbc;

    .line 17
    .line 18
    iget-object v0, p0, Lgbc;->e:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lgbc;->e:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lgbc;->e:Lmoo;

    .line 33
    .line 34
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final Q(Lgay;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lgbc;

    .line 15
    .line 16
    sget-object v0, Lgbc;->a:Lgbc;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lgbc;->b()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lgbc;->c:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final R(Lhue;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lhug;

    .line 15
    .line 16
    sget-object v0, Lhug;->a:Lhug;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lhug;->a()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lhug;->h:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final S(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lhvj;

    .line 15
    .line 16
    sget-object v0, Lhvj;->a:Lhvj;

    .line 17
    .line 18
    iget-object v0, p0, Lhvj;->o:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lhvj;->o:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lhvj;->o:Lmoo;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final T(Ljava/lang/String;Lhvj;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 8
    .line 9
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lmns;->o()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 19
    .line 20
    check-cast p0, Lhvq;

    .line 21
    .line 22
    sget-object v0, Lhvq;->a:Lhvq;

    .line 23
    .line 24
    invoke-virtual {p0}, Lhvq;->a()Lmpf;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void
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
.end method

.method public final U(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 5
    .line 6
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lmns;->o()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 16
    .line 17
    check-cast p0, Lhvq;

    .line 18
    .line 19
    sget-object v0, Lhvq;->a:Lhvq;

    .line 20
    .line 21
    invoke-virtual {p0}, Lhvq;->a()Lmpf;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final V(Ljava/lang/String;Lhvy;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 8
    .line 9
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lmns;->o()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 19
    .line 20
    check-cast p0, Lhwa;

    .line 21
    .line 22
    sget-object v0, Lhwa;->a:Lhwa;

    .line 23
    .line 24
    invoke-virtual {p0}, Lhwa;->a()Lmpf;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void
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
.end method

.method public final W(Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 5
    .line 6
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lmns;->o()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 16
    .line 17
    check-cast p0, Lhwa;

    .line 18
    .line 19
    sget-object v0, Lhwa;->a:Lhwa;

    .line 20
    .line 21
    invoke-virtual {p0}, Lhwa;->a()Lmpf;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final X(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Ljcf;

    .line 15
    .line 16
    sget-object v0, Ljcf;->a:Ljcf;

    .line 17
    .line 18
    invoke-virtual {p0}, Ljcf;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Ljcf;->d:Lmoo;

    .line 22
    .line 23
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final Y(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Ljno;

    .line 15
    .line 16
    sget-object v0, Ljno;->a:Lmog;

    .line 17
    .line 18
    iget-object v0, p0, Ljno;->g:Lmof;

    .line 19
    .line 20
    invoke-interface {v0}, Lmof;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmof;)Lmof;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Ljno;->g:Lmof;

    .line 31
    .line 32
    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Lmsv;

    .line 47
    .line 48
    iget-object v1, p0, Ljno;->g:Lmof;

    .line 49
    .line 50
    iget v0, v0, Lmsv;->r:I

    .line 51
    .line 52
    invoke-interface {v1, v0}, Lmof;->g(I)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_2
    return-void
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

.method public final Z(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Ljnp;

    .line 15
    .line 16
    sget-object v0, Ljnp;->a:Ljnp;

    .line 17
    .line 18
    iget-object v0, p0, Ljnp;->b:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Ljnp;->b:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Ljnp;->b:Lmoo;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final bridge synthetic a()Lmmg;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmns;->i()Lmns;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final aa(Ljava/lang/String;Lmxu;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 5
    .line 6
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lmns;->o()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 16
    .line 17
    check-cast p0, Ljpv;

    .line 18
    .line 19
    sget-object v0, Ljpv;->a:Ljpv;

    .line 20
    .line 21
    new-instance v0, Lmon;

    .line 22
    .line 23
    iget-object v1, p0, Ljpv;->b:Lmpf;

    .line 24
    .line 25
    iget-boolean v2, v1, Lmpf;->b:Z

    .line 26
    .line 27
    if-nez v2, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1}, Lmpf;->a()Lmpf;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Ljpv;->b:Lmpf;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Ljpv;->b:Lmpf;

    .line 36
    .line 37
    sget-object v1, Ljpv;->c:Lmoj;

    .line 38
    .line 39
    invoke-direct {v0, p0, v1}, Lmon;-><init>(Ljava/util/Map;Lmoj;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    return-void
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final ab(Lmbr;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lmbs;

    .line 15
    .line 16
    sget-object v0, Lmbs;->a:Lmbs;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lmbs;->b:Lmoo;

    .line 22
    .line 23
    invoke-interface {v0}, Lmoo;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lmbs;->b:Lmoo;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lmbs;->b:Lmoo;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final ac(I)Lmll;
    .locals 0

    .line 1
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    check-cast p0, Lmlm;

    .line 4
    .line 5
    iget-object p0, p0, Lmlm;->b:Lmoo;

    .line 6
    .line 7
    invoke-interface {p0, p1}, Lmoo;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Lmll;

    .line 12
    .line 13
    return-object p0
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

.method public final ad(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lmtw;

    .line 15
    .line 16
    sget-object v0, Lmtw;->a:Lmtw;

    .line 17
    .line 18
    iget-object v0, p0, Lmtw;->d:Lmof;

    .line 19
    .line 20
    invoke-interface {v0}, Lmof;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmof;)Lmof;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lmtw;->d:Lmof;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lmtw;->d:Lmof;

    .line 33
    .line 34
    add-int/lit8 p1, p1, -0x2

    .line 35
    .line 36
    invoke-interface {p0, p1}, Lmof;->g(I)V

    .line 37
    .line 38
    .line 39
    return-void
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

.method public final ae(Lmwc;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lmvz;

    .line 15
    .line 16
    sget-object v0, Lmvz;->a:Lmvz;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lmvz;->b:Lmoo;

    .line 22
    .line 23
    invoke-interface {v0}, Lmoo;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lmvz;->b:Lmoo;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lmvz;->b:Lmoo;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final af(Lnay;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lmyg;

    .line 15
    .line 16
    sget-object v0, Lmyg;->a:Lmyg;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lmyg;->e:Lmoo;

    .line 22
    .line 23
    invoke-interface {v0}, Lmoo;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lmyg;->e:Lmoo;

    .line 34
    .line 35
    :cond_1
    iget-object p0, p0, Lmyg;->e:Lmoo;

    .line 36
    .line 37
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    return-void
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

.method public final ag(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lmyt;

    .line 15
    .line 16
    sget-object v0, Lmyt;->a:Lmyt;

    .line 17
    .line 18
    iget-object v0, p0, Lmyt;->d:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lmyt;->d:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lmyt;->d:Lmoo;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public final ah(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 8
    .line 9
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lmns;->o()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 19
    .line 20
    check-cast p0, Lmyx;

    .line 21
    .line 22
    sget-object v0, Lmyx;->a:Lmyx;

    .line 23
    .line 24
    invoke-virtual {p0}, Lmyx;->a()Lmpf;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    return-void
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
.end method

.method public final ai(Ljava/lang/String;Lnbj;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 5
    .line 6
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lmns;->o()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 16
    .line 17
    check-cast p0, Lnbl;

    .line 18
    .line 19
    sget-object v0, Lnbl;->a:Lnbl;

    .line 20
    .line 21
    invoke-virtual {p0}, Lnbl;->a()Lmpf;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    return-void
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
.end method

.method public final aj(Lmns;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfnp;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lfnt;

    .line 21
    .line 22
    sget-object v0, Lfnp;->a:Lfnp;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lfnp;->b()V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lfnp;->d:Lmoo;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final ak(Lmns;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfoy;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lfoz;

    .line 21
    .line 22
    sget-object v0, Lfoy;->a:Lfoy;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lfoy;->a()V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lfoy;->e:Lmoo;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final al(Lmns;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfoz;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lfpa;

    .line 21
    .line 22
    sget-object v0, Lfoz;->a:Lfoz;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lfoz;->b()V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lfoz;->e:Lmoo;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final am(Lmns;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfpe;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lfpf;

    .line 21
    .line 22
    sget-object v0, Lfpe;->a:Lfpe;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lfpe;->a()V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lfpe;->c:Lmoo;

    .line 31
    .line 32
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final an(Lmnu;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lhum;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lhul;

    .line 21
    .line 22
    sget-object v0, Lhum;->a:Lhum;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lhum;->h:Lmoo;

    .line 28
    .line 29
    invoke-interface {v0}, Lmoo;->c()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lhum;->h:Lmoo;

    .line 40
    .line 41
    :cond_1
    iget-object p0, p0, Lhum;->h:Lmoo;

    .line 42
    .line 43
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    return-void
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

.method public final ao(Lmns;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lncm;

    .line 15
    .line 16
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lncl;

    .line 21
    .line 22
    sget-object v0, Lncm;->a:Lncm;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lncm;->b:Lmoo;

    .line 28
    .line 29
    invoke-interface {v0}, Lmoo;->c()Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_1

    .line 34
    .line 35
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Lncm;->b:Lmoo;

    .line 40
    .line 41
    :cond_1
    iget-object p0, p0, Lncm;->b:Lmoo;

    .line 42
    .line 43
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    return-void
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

.method protected final synthetic b(Lmmh;)Lmmg;
    .locals 0

    .line 1
    check-cast p1, Lmnz;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lmns;->q(Lmnz;)V

    .line 4
    .line 5
    .line 6
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmns;->i()Lmns;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final bridge synthetic g(Lmnc;Lmnl;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lmns;->p(Lmnc;Lmnl;)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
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
.end method

.method public final synthetic getDefaultInstanceForType()Lmpk;
    .locals 0

    .line 1
    iget-object p0, p0, Lmns;->a:Lmnz;

    .line 2
    .line 3
    return-object p0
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

.method public final bridge synthetic h([BILmnl;)Lmmg;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lmns;->r([BILmnl;)V

    .line 2
    .line 3
    .line 4
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final i()Lmns;
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->a:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->newBuilderForType()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p0}, Lmns;->k()Lmnz;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    iput-object p0, v0, Lmns;->b:Lmnz;

    .line 12
    .line 13
    return-object v0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final isInitialized()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p0, v0}, Lmnz;->-$$Nest$smisInitialized(Lmnz;Z)Z

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    return p0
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

.method public final j()Lmnz;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lmns;->k()Lmnz;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Lmnz;->isInitialized()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Lmqh;

    .line 13
    .line 14
    invoke-direct {p0}, Lmqh;-><init>()V

    .line 15
    .line 16
    .line 17
    throw p0
    .line 18
.end method

.method public k()Lmnz;
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    invoke-virtual {v0}, Lmnz;->makeImmutable()V

    .line 15
    .line 16
    .line 17
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 18
    .line 19
    return-object p0
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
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

.method public final l()Lmnz;
    .locals 0

    .line 1
    iget-object p0, p0, Lmns;->a:Lmnz;

    .line 2
    .line 3
    invoke-virtual {p0}, Lmnz;->newMutableInstance()Lmnz;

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

.method public bridge synthetic m()Lmpk;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public bridge synthetic n()Lmpk;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lmns;->k()Lmnz;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public o()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lmns;->l()Lmnz;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lmns;->ap(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lmns;->b:Lmnz;

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final p(Lmnc;Lmnl;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    :try_start_0
    sget-object v0, Lmpt;->a:Lmpt;

    .line 13
    .line 14
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lmpt;->b(Ljava/lang/Object;)Lmpz;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 21
    .line 22
    invoke-static {p1}, Lmnd;->p(Lmnc;)Lmnd;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {v0, p0, p1, p2}, Lmpz;->l(Ljava/lang/Object;Lmnd;Lmnl;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :catch_0
    move-exception p0

    .line 31
    invoke-virtual {p0}, Ljava/lang/RuntimeException;->getCause()Ljava/lang/Throwable;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    instance-of p1, p1, Ljava/io/IOException;

    .line 36
    .line 37
    if-eqz p1, :cond_1

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/RuntimeException;->getCause()Ljava/lang/Throwable;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Ljava/io/IOException;

    .line 44
    .line 45
    throw p0

    .line 46
    :cond_1
    throw p0
    .line 47
    .line 48
    .line 49
    .line 50
.end method

.method public final q(Lmnz;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->a:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lmnz;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 10
    .line 11
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lmns;->o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 21
    .line 22
    invoke-static {p0, p1}, Lmns;->ap(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final r([BILmnl;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    :try_start_0
    sget-object v0, Lmpt;->a:Lmpt;

    .line 13
    .line 14
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lmpt;->b(Ljava/lang/Object;)Lmpz;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget-object v3, p0, Lmns;->b:Lmnz;

    .line 21
    .line 22
    new-instance v7, Lmmn;

    .line 23
    .line 24
    invoke-direct {v7, p3}, Lmmn;-><init>(Lmnl;)V

    .line 25
    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    move-object v4, p1

    .line 29
    move v6, p2

    .line 30
    invoke-interface/range {v2 .. v7}, Lmpz;->i(Ljava/lang/Object;[BIILmmn;)V
    :try_end_0
    .catch Lmor; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception p0

    .line 35
    new-instance p1, Ljava/lang/RuntimeException;

    .line 36
    .line 37
    const-string p2, "Reading from byte array should not throw IOException."

    .line 38
    .line 39
    invoke-direct {p1, p2, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    throw p1

    .line 43
    :catch_1
    new-instance p0, Lmor;

    .line 44
    .line 45
    const-string p1, "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."

    .line 46
    .line 47
    invoke-direct {p0, p1}, Lmor;-><init>(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    throw p0

    .line 51
    :catch_2
    move-exception p0

    .line 52
    throw p0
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final s(Lmxi;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lbjj;

    .line 15
    .line 16
    sget-object v0, Lbjj;->a:Lbjj;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lbjj;->d:Lmxi;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    sget-object v1, Lmxi;->a:Lmxi;

    .line 26
    .line 27
    if-eq v0, v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lmnz;->createBuilder(Lmnz;)Lmns;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Lmnu;

    .line 34
    .line 35
    invoke-virtual {v0, p1}, Lmns;->q(Lmnz;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Lmnu;->ap()Lmnv;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    check-cast p1, Lmxi;

    .line 43
    .line 44
    :cond_1
    iput-object p1, p0, Lbjj;->d:Lmxi;

    .line 45
    .line 46
    iget p1, p0, Lbjj;->b:I

    .line 47
    .line 48
    or-int/lit8 p1, p1, 0x2

    .line 49
    .line 50
    iput p1, p0, Lbjj;->b:I

    .line 51
    .line 52
    return-void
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

.method public final t(Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfnp;

    .line 15
    .line 16
    sget-object v0, Lfnp;->a:Lfnp;

    .line 17
    .line 18
    invoke-virtual {p0}, Lfnp;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lfnp;->c:Lmoo;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final u(Lfow;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfnp;

    .line 15
    .line 16
    sget-object v0, Lfnp;->a:Lfnp;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lfnp;->a()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lfnp;->c:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final v(Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfnq;

    .line 15
    .line 16
    sget-object v0, Lfnq;->a:Lfnq;

    .line 17
    .line 18
    invoke-virtual {p0}, Lfnq;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lfnq;->e:Lmoo;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final w(Lfnp;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfnq;

    .line 15
    .line 16
    sget-object v0, Lfnq;->a:Lfnq;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lfnq;->a()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lfnq;->e:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final x(Ljava/lang/Iterable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfnt;

    .line 15
    .line 16
    sget-object v0, Lfnt;->a:Lfnt;

    .line 17
    .line 18
    invoke-virtual {p0}, Lfnt;->a()V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, Lfnt;->c:Lmof;

    .line 22
    .line 23
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final y(Lfot;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfor;

    .line 15
    .line 16
    sget-object v0, Lfor;->a:Lfor;

    .line 17
    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Lfor;->a()V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, Lfor;->f:Lmoo;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Lmoo;->add(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    return-void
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

.method public final z(Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lmns;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lmns;->b:Lmnz;

    .line 13
    .line 14
    check-cast p0, Lfos;

    .line 15
    .line 16
    sget-object v0, Lfos;->a:Lfos;

    .line 17
    .line 18
    iget-object v0, p0, Lfos;->W:Lmoo;

    .line 19
    .line 20
    invoke-interface {v0}, Lmoo;->c()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 25
    .line 26
    invoke-static {v0}, Lmnz;->mutableCopy(Lmoo;)Lmoo;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lfos;->W:Lmoo;

    .line 31
    .line 32
    :cond_1
    iget-object p0, p0, Lfos;->W:Lmoo;

    .line 33
    .line 34
    invoke-static {p1, p0}, Lmmh;->addAll(Ljava/lang/Iterable;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    return-void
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
