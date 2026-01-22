.class public final Lhim;
.super Lhdv;
.source "PG"


# static fields
.field static final a:Lheb;


# instance fields
.field public final b:Lhei;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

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
    const-string v2, "PcsSurvey__enable_survey"

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lhim;->a:Lheb;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>(Lhei;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lhdv;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhim;->b:Lhei;

    .line 5
    .line 6
    return-void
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


# virtual methods
.method public final synthetic a()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lhij;

    .line 2
    .line 3
    invoke-direct {v0}, Lhij;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lhij;->a(Z)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lhim;->b:Lhei;

    .line 11
    .line 12
    sget-object v1, Lhim;->a:Lheb;

    .line 13
    .line 14
    invoke-static {p0, v1}, Lhfc;->c(Lhei;Lheb;)Ljava/lang/Boolean;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    invoke-virtual {v0, p0}, Lhij;->a(Z)V

    .line 23
    .line 24
    .line 25
    iget-byte p0, v0, Lhij;->b:B

    .line 26
    .line 27
    const/4 v1, 0x1

    .line 28
    if-ne p0, v1, :cond_0

    .line 29
    .line 30
    new-instance p0, Lhik;

    .line 31
    .line 32
    iget-boolean v0, v0, Lhij;->a:Z

    .line 33
    .line 34
    invoke-direct {p0, v0}, Lhik;-><init>(Z)V

    .line 35
    .line 36
    .line 37
    return-object p0

    .line 38
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 39
    .line 40
    const-string v0, "Missing required properties: enableSurvey"

    .line 41
    .line 42
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0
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
