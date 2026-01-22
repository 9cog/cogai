.class final Llcm;
.super Ljava/util/AbstractQueue;
.source "PG"


# instance fields
.field final a:Llcp;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/AbstractQueue;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Llck;

    .line 5
    .line 6
    invoke-direct {v0}, Llck;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Llcm;->a:Llcp;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a()Llcp;
    .locals 1

    .line 1
    iget-object p0, p0, Llcm;->a:Llcp;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, Llck;

    .line 5
    .line 6
    iget-object v0, v0, Llck;->a:Llcp;

    .line 7
    .line 8
    if-ne v0, p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_0
    return-object v0
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final clear()V
    .locals 2

    .line 1
    iget-object v0, p0, Llcm;->a:Llcp;

    .line 2
    .line 3
    check-cast v0, Llck;

    .line 4
    .line 5
    iget-object v0, v0, Llck;->a:Llcp;

    .line 6
    .line 7
    :goto_0
    iget-object v1, p0, Llcm;->a:Llcp;

    .line 8
    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-interface {v0}, Llcp;->g()Llcp;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-static {v0}, Llco;->f(Llcp;)V

    .line 16
    .line 17
    .line 18
    move-object v0, v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p0, v1

    .line 21
    check-cast p0, Llck;

    .line 22
    .line 23
    iput-object v1, p0, Llck;->a:Llcp;

    .line 24
    .line 25
    iput-object v1, p0, Llck;->b:Llcp;

    .line 26
    .line 27
    return-void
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

.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Llcp;

    .line 2
    .line 3
    invoke-interface {p1}, Llcp;->g()Llcp;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object p1, Llbs;->a:Llbs;

    .line 8
    .line 9
    if-eq p0, p1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0

    .line 13
    :cond_0
    const/4 p0, 0x0

    .line 14
    return p0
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

.method public final isEmpty()Z
    .locals 1

    .line 1
    iget-object p0, p0, Llcm;->a:Llcp;

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    check-cast v0, Llck;

    .line 5
    .line 6
    iget-object v0, v0, Llck;->a:Llcp;

    .line 7
    .line 8
    if-ne v0, p0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2

    .line 1
    new-instance v0, Llcl;

    .line 2
    .line 3
    invoke-virtual {p0}, Llcm;->a()Llcp;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p0, v1}, Llcl;-><init>(Llcm;Llcp;)V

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

.method public final bridge synthetic offer(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    check-cast p1, Llcp;

    .line 2
    .line 3
    invoke-interface {p1}, Llcp;->i()Llcp;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {p1}, Llcp;->g()Llcp;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-static {v0, v1}, Llco;->d(Llcp;Llcp;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Llcm;->a:Llcp;

    .line 15
    .line 16
    check-cast v0, Llck;

    .line 17
    .line 18
    iget-object v0, v0, Llck;->b:Llcp;

    .line 19
    .line 20
    invoke-static {v0, p1}, Llco;->d(Llcp;Llcp;)V

    .line 21
    .line 22
    .line 23
    iget-object p0, p0, Llcm;->a:Llcp;

    .line 24
    .line 25
    invoke-static {p1, p0}, Llco;->d(Llcp;Llcp;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x1

    .line 29
    return p0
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

.method public final bridge synthetic peek()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Llcm;->a()Llcp;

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

.method public final bridge synthetic poll()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Llcm;->a:Llcp;

    .line 2
    .line 3
    move-object v1, v0

    .line 4
    check-cast v1, Llck;

    .line 5
    .line 6
    iget-object v1, v1, Llck;->a:Llcp;

    .line 7
    .line 8
    if-ne v1, v0, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0, v1}, Llcm;->remove(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    return-object v1
    .line 16
    .line 17
    .line 18
.end method

.method public final remove(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    check-cast p1, Llcp;

    .line 2
    .line 3
    invoke-interface {p1}, Llcp;->i()Llcp;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p1}, Llcp;->g()Llcp;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-static {p0, v0}, Llco;->d(Llcp;Llcp;)V

    .line 12
    .line 13
    .line 14
    invoke-static {p1}, Llco;->f(Llcp;)V

    .line 15
    .line 16
    .line 17
    sget-object p0, Llbs;->a:Llbs;

    .line 18
    .line 19
    if-eq v0, p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
    .line 25
.end method

.method public final size()I
    .locals 3

    .line 1
    iget-object v0, p0, Llcm;->a:Llcp;

    .line 2
    .line 3
    check-cast v0, Llck;

    .line 4
    .line 5
    iget-object v0, v0, Llck;->a:Llcp;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    iget-object v2, p0, Llcm;->a:Llcp;

    .line 9
    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 13
    .line 14
    invoke-interface {v0}, Llcp;->g()Llcp;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return v1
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
