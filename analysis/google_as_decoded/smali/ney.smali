.class public final Lney;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljio;


# instance fields
.field private final a:Ljin;

.field private b:Lnez;


# direct methods
.method public constructor <init>(Ljin;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnez;

    .line 5
    .line 6
    invoke-direct {v0}, Lnez;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lney;->b:Lnez;

    .line 10
    .line 11
    iput-object p1, p0, Lney;->a:Ljin;

    .line 12
    .line 13
    return-void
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
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lney;->b:Lnez;

    .line 2
    .line 3
    new-instance v1, Lnez;

    .line 4
    .line 5
    invoke-direct {v1}, Lnez;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v1, p0, Lney;->b:Lnez;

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

.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "PccFlogger"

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

.method public final c()[Ljava/lang/String;
    .locals 1

    .line 1
    const-string p0, "PccFlogger__enable_flogger_redaction"

    .line 2
    .line 3
    const-string v0, "PccFlogger__enable_pcc_flogger_backend"

    .line 4
    .line 5
    filled-new-array {p0, v0}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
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

.method public final bridge synthetic d()V
    .locals 4

    .line 1
    iget-object v0, p0, Lney;->a:Ljin;

    .line 2
    .line 3
    iget-object v1, p0, Lney;->b:Lnez;

    .line 4
    .line 5
    const-string v2, "PccFlogger__enable_flogger_redaction"

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-interface {v0, v2, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    iput-boolean v0, v1, Lnez;->a:Z

    .line 13
    .line 14
    iget-object v0, p0, Lney;->a:Ljin;

    .line 15
    .line 16
    iget-object p0, p0, Lney;->b:Lnez;

    .line 17
    .line 18
    const-string v1, "PccFlogger__enable_pcc_flogger_backend"

    .line 19
    .line 20
    invoke-interface {v0, v1, v3}, Ljin;->b(Ljava/lang/String;Z)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput-boolean v0, p0, Lnez;->b:Z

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
.end method
