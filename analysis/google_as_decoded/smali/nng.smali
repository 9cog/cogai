.class public final Lnng;
.super Lngz;
.source "PG"


# instance fields
.field public final a:Lntm;

.field public b:Ljava/util/concurrent/ScheduledExecutorService;

.field public c:Z


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lngz;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lnng;->c:Z

    .line 6
    .line 7
    new-instance v1, Lntm;

    .line 8
    .line 9
    new-instance v2, Lnne;

    .line 10
    .line 11
    invoke-direct {v2, p0}, Lnne;-><init>(Lnng;)V

    .line 12
    .line 13
    .line 14
    const-string v3, "inprocess:"

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    invoke-direct {v1, v3, v2, v4}, Lntm;-><init>(Ljava/lang/String;Lnti;Lnth;)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lnng;->a:Lntm;

    .line 21
    .line 22
    iput-boolean v0, v1, Lntm;->t:Z

    .line 23
    .line 24
    iput-boolean v0, v1, Lntm;->u:Z

    .line 25
    .line 26
    iput-boolean v0, v1, Lntm;->v:Z

    .line 27
    .line 28
    sget-boolean p0, Lnnv;->b:Z

    .line 29
    .line 30
    if-nez p0, :cond_0

    .line 31
    .line 32
    iput-boolean v0, v1, Lntm;->q:Z

    .line 33
    .line 34
    :cond_0
    return-void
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


# virtual methods
.method public final b()Lnio;
    .locals 0

    .line 1
    iget-object p0, p0, Lnng;->a:Lntm;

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
