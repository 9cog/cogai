.class final Lmdy;
.super Lmdp;
.source "PG"


# instance fields
.field final synthetic c:Lmei;

.field private final d:Lmel;


# direct methods
.method public constructor <init>(Lmei;Lmel;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lmdy;->c:Lmei;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lmdp;-><init>(Lmei;)V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lmdy;->d:Lmel;

    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final bridge synthetic a()Lmdl;
    .locals 3

    .line 1
    :try_start_0
    invoke-super {p0}, Lmdp;->j()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lmdy;->c:Lmei;

    .line 5
    .line 6
    iget-object v0, v0, Lmei;->d:Lmef;

    .line 7
    .line 8
    const-string v1, "Failed"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lmef;->a(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lmdy;->c:Lmei;

    .line 14
    .line 15
    iget-object v0, v0, Lmei;->a:Lmbc;

    .line 16
    .line 17
    iget-object v1, p0, Lmdy;->d:Lmel;

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lmbc;->n(Ljava/lang/Throwable;)Z

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lmdy;->c:Lmei;

    .line 23
    .line 24
    iget-object v1, v0, Lmei;->g:Lmen;

    .line 25
    .line 26
    iget-object v0, v0, Lmei;->f:Lmeu;

    .line 27
    .line 28
    iget-object v2, p0, Lmdy;->d:Lmel;

    .line 29
    .line 30
    invoke-interface {v1, v0, v2}, Lmen;->a(Lmeu;Ljava/lang/Exception;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :catch_0
    move-exception v0

    .line 35
    iget-object v1, p0, Lmdy;->c:Lmei;

    .line 36
    .line 37
    iget-object v2, v1, Lmei;->f:Lmeu;

    .line 38
    .line 39
    iget-object p0, p0, Lmdy;->d:Lmel;

    .line 40
    .line 41
    filled-new-array {v2, p0, v0}, [Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iget-object v0, v1, Lmei;->j:Liht;

    .line 46
    .line 47
    const-string v1, "Additional failure occurred while entering FailedState; pirUri=%s, original exception=%s, new exception=%s"

    .line 48
    .line 49
    invoke-virtual {v0, v1, p0}, Liht;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :goto_0
    const/4 p0, 0x0

    .line 53
    return-object p0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public final c()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lmdy;->d:Lmel;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmel;->getMessage()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lmdy;->d:Lmel;

    .line 10
    .line 11
    invoke-virtual {v0}, Lmel;->getMessage()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, Lmdy;->d:Lmel;

    .line 22
    .line 23
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 24
    .line 25
    invoke-virtual {p0}, Lmel;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string v1, "Failed[%s]"

    .line 34
    .line 35
    invoke-static {v0, v1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    const-string p0, "Failed"

    .line 41
    .line 42
    return-object p0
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

.method public final e()Llwb;
    .locals 0

    .line 1
    sget-object p0, Llwb;->j:Llwb;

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
