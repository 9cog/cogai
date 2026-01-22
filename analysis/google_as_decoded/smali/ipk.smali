.class public final Lipk;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Lily;

.field public final b:Ljava/io/File;

.field private final c:Likz;

.field private final d:Lilg;

.field private final e:Liog;

.field private final f:Lioh;

.field private g:J

.field private h:Liog;


# direct methods
.method public constructor <init>(Ljgx;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, -0x1

    .line 5
    .line 6
    iput-wide v0, p0, Lipk;->g:J

    .line 7
    .line 8
    iget-object v0, p1, Ljgx;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Lily;

    .line 11
    .line 12
    iput-object v0, p0, Lipk;->a:Lily;

    .line 13
    .line 14
    iget-object v0, p1, Ljgx;->e:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Ljava/io/File;

    .line 17
    .line 18
    iput-object v0, p0, Lipk;->b:Ljava/io/File;

    .line 19
    .line 20
    iget-object v0, p1, Ljgx;->f:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Liog;

    .line 23
    .line 24
    iput-object v0, p0, Lipk;->e:Liog;

    .line 25
    .line 26
    iget-object v0, p1, Ljgx;->d:Ljava/lang/Object;

    .line 27
    .line 28
    iput-object v0, p0, Lipk;->f:Lioh;

    .line 29
    .line 30
    iget-object v0, p1, Ljgx;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v0, Likz;

    .line 33
    .line 34
    iput-object v0, p0, Lipk;->c:Likz;

    .line 35
    .line 36
    iget-object p1, p1, Ljgx;->c:Ljava/lang/Object;

    .line 37
    .line 38
    if-nez p1, :cond_0

    .line 39
    .line 40
    sget-object p1, Lilg;->a:Lilg;

    .line 41
    .line 42
    :cond_0
    check-cast p1, Lilg;

    .line 43
    .line 44
    iput-object p1, p0, Lipk;->d:Lilg;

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


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lipk;->c()Liog;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Liog;->a()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object p0, p0, Lipk;->c:Likz;

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Likz;->c(I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
    .line 16
    .line 17
    .line 18
.end method

.method public final b()J
    .locals 4

    .line 1
    iget-wide v0, p0, Lipk;->g:J

    .line 2
    .line 3
    const-wide/16 v2, 0x0

    .line 4
    .line 5
    cmp-long v2, v0, v2

    .line 6
    .line 7
    if-gez v2, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lipk;->d:Lilg;

    .line 10
    .line 11
    iget-object v1, p0, Lipk;->b:Ljava/io/File;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lilg;->a(Ljava/io/File;)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    iput-wide v0, p0, Lipk;->g:J

    .line 18
    .line 19
    :cond_0
    return-wide v0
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

.method public final c()Liog;
    .locals 2

    .line 1
    iget-object v0, p0, Lipk;->h:Liog;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lipk;->e:Liog;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lipk;->f:Lioh;

    .line 10
    .line 11
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lipk;->a:Lily;

    .line 15
    .line 16
    invoke-interface {v0, v1}, Lioh;->a(Lily;)Liog;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    :cond_0
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lipk;->h:Liog;

    .line 24
    .line 25
    :cond_1
    iget-object p0, p0, Lipk;->h:Liog;

    .line 26
    .line 27
    return-object p0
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

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lipk;->a:Lily;

    .line 2
    .line 3
    invoke-virtual {p0}, Lily;->toString()Ljava/lang/String;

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
