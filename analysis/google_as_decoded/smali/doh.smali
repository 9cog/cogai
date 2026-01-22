.class final Ldoh;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lheb;

.field public static final b:Lheb;

.field public static final c:Lheb;

.field public static final d:Lheb;

.field public static final e:Lheb;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lheb;

    .line 7
    .line 8
    const-string v2, "Cell__enable_cell"

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Ldoh;->a:Lheb;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Lheb;

    .line 21
    .line 22
    const-string v3, "Cell__enable_fa_score_cell"

    .line 23
    .line 24
    invoke-direct {v2, v3, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 25
    .line 26
    .line 27
    sput-object v2, Ldoh;->b:Lheb;

    .line 28
    .line 29
    new-instance v2, Lheb;

    .line 30
    .line 31
    const-string v3, "Cell__enable_pnb_aggregation"

    .line 32
    .line 33
    invoke-direct {v2, v3, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 34
    .line 35
    .line 36
    sput-object v2, Ldoh;->c:Lheb;

    .line 37
    .line 38
    new-instance v0, Lheb;

    .line 39
    .line 40
    const-string v2, "Cell__enable_search_events"

    .line 41
    .line 42
    invoke-direct {v0, v2, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 43
    .line 44
    .line 45
    sput-object v0, Ldoh;->d:Lheb;

    .line 46
    .line 47
    new-instance v0, Lheb;

    .line 48
    .line 49
    const-string v2, "Cell__enable_smartspace_events"

    .line 50
    .line 51
    invoke-direct {v0, v2, v1}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 52
    .line 53
    .line 54
    sput-object v0, Ldoh;->e:Lheb;

    .line 55
    .line 56
    return-void
    .line 57
    .line 58
    .line 59
.end method
