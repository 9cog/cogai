.class public final Lbkd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lncx;
.implements Lndw;


# instance fields
.field public final a:Labs;

.field private b:Lneh;

.field private c:Lneh;

.field private final d:Lbkd;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Labs;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p0, p0, Lbkd;->d:Lbkd;

    iput-object p1, p0, Lbkd;->a:Labs;

    new-instance p1, Lbkk;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0, v0}, Lbkk;-><init>(Ljava/lang/Object;II)V

    iput-object p1, p0, Lbkd;->b:Lneh;

    new-instance p1, Lbkk;

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1, v0}, Lbkk;-><init>(Ljava/lang/Object;II)V

    iput-object p1, p0, Lbkd;->c:Lneh;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 0

    .line 1
    sget-object p0, Llmh;->a:Llgy;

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

.method public final b()Ljava/util/Map;
    .locals 3

    .line 1
    iget-object v0, p0, Lbkd;->b:Lneh;

    .line 2
    .line 3
    const-string v1, "cyy"

    .line 4
    .line 5
    iget-object p0, p0, Lbkd;->c:Lneh;

    .line 6
    .line 7
    const-string v2, "cyq"

    .line 8
    .line 9
    invoke-static {v2, v0, v1, p0}, Llgy;->k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    new-instance v0, Lnef;

    .line 14
    .line 15
    invoke-direct {v0, p0}, Lnef;-><init>(Ljava/util/Map;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
