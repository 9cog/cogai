.class final Ldhp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldho;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Liwy;

.field private final c:Ljava/util/Set;

.field private d:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Ldhp;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Liwy;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Ldhp;->d:Z

    .line 6
    .line 7
    iput-object p1, p0, Ldhp;->b:Liwy;

    .line 8
    .line 9
    new-instance p1, Ljava/util/HashSet;

    .line 10
    .line 11
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ldhp;->c:Ljava/util/Set;

    .line 15
    .line 16
    return-void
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
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Ldhp;->c:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Ldhp;->d:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Ldhp;->b:Liwy;

    .line 11
    .line 12
    invoke-virtual {v0}, Liwy;->b()V

    .line 13
    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Ldhp;->d:Z

    .line 17
    .line 18
    return-void
.end method

.method public final b(Ldhg;)V
    .locals 7

    .line 1
    iget-object v0, p0, Ldhp;->b:Liwy;

    .line 2
    .line 3
    invoke-virtual {v0}, Liwy;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x2

    .line 8
    const/4 v2, 0x1

    .line 9
    const/4 v3, 0x0

    .line 10
    if-ne v0, v1, :cond_1

    .line 11
    .line 12
    iget-object v0, p0, Ldhp;->c:Ljava/util/Set;

    .line 13
    .line 14
    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    iput-boolean v2, p0, Ldhp;->d:Z

    .line 21
    .line 22
    :cond_0
    move v2, v3

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iput-boolean v3, p0, Ldhp;->d:Z

    .line 25
    .line 26
    :goto_0
    iget-object v0, p0, Ldhp;->c:Ljava/util/Set;

    .line 27
    .line 28
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    :try_start_0
    iget-object p0, p0, Ldhp;->b:Liwy;

    .line 34
    .line 35
    invoke-virtual {p0}, Liwy;->a()V
    :try_end_0
    .catch Liwz; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catch_0
    move-exception p0

    .line 40
    move-object v6, p0

    .line 41
    sget-object p0, Ldhp;->a:Llph;

    .line 42
    .line 43
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    const-string v3, "maybeMute"

    .line 48
    .line 49
    const/16 v4, 0x2f

    .line 50
    .line 51
    const-string v1, "Error muting call"

    .line 52
    .line 53
    const-string v2, "com/google/android/apps/miphone/aiai/captions/tulip/uplink/impl/UplinkMuteMediatorImpl"

    .line 54
    .line 55
    const-string v5, "UplinkMuteMediatorImpl.java"

    .line 56
    .line 57
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    return-void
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

.method public final c(Ldhg;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ldhp;->c:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Ldhp;->c:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    iget-boolean p1, p0, Ldhp;->d:Z

    .line 15
    .line 16
    if-nez p1, :cond_0

    .line 17
    .line 18
    iget-object p1, p0, Ldhp;->b:Liwy;

    .line 19
    .line 20
    invoke-virtual {p1}, Liwy;->b()V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Ldhp;->d:Z

    .line 25
    .line 26
    :cond_0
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
