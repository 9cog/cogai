.class public final Lhqg;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;

.field public c:Ljava/lang/Object;

.field public d:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object p1, Lkyi;->a:Lkyi;

    iput-object p1, p0, Lhqg;->b:Ljava/lang/Object;

    iput-object p1, p0, Lhqg;->c:Ljava/lang/Object;

    iput-object p1, p0, Lhqg;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>([C)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lhqh;
    .locals 4

    .line 1
    iget-object v0, p0, Lhqg;->a:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lhqh;

    .line 6
    .line 7
    iget-object v2, p0, Lhqg;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object v3, p0, Lhqg;->c:Ljava/lang/Object;

    .line 10
    .line 11
    iget-object p0, p0, Lhqg;->d:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p0, Lkzi;

    .line 14
    .line 15
    check-cast v3, Lkzi;

    .line 16
    .line 17
    check-cast v2, Lkzi;

    .line 18
    .line 19
    check-cast v0, Lmza;

    .line 20
    .line 21
    invoke-direct {v1, v0, v2, v3, p0}, Lhqh;-><init>(Lmza;Lkzi;Lkzi;Lkzi;)V

    .line 22
    .line 23
    .line 24
    iget-object p0, v1, Lhqh;->a:Lmza;

    .line 25
    .line 26
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 31
    .line 32
    const-string v0, "Missing required properties: sodaCoreConfig"

    .line 33
    .line 34
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    throw p0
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

.method public final b(Lmza;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lhqg;->a:Ljava/lang/Object;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null sodaCoreConfig"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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

.method public final c(Lhqn;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, Lhqg;->c:Ljava/lang/Object;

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

.method public final d()Lfqz;
    .locals 4

    .line 1
    new-instance v0, Lfqz;

    .line 2
    .line 3
    iget-object v1, p0, Lhqg;->d:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lhqg;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object v3, p0, Lhqg;->b:Ljava/lang/Object;

    .line 8
    .line 9
    iget-object p0, p0, Lhqg;->a:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Ljava/lang/Integer;

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Float;

    .line 14
    .line 15
    check-cast v2, Lmlk;

    .line 16
    .line 17
    check-cast v1, Lmlk;

    .line 18
    .line 19
    invoke-direct {v0, v1, v2, v3, p0}, Lfqz;-><init>(Lmlk;Lmlk;Ljava/lang/Float;Ljava/lang/Integer;)V

    .line 20
    .line 21
    .line 22
    return-object v0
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
