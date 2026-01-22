.class final Ligz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Liha;


# direct methods
.method public constructor <init>(Liha;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ligz;->a:Liha;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p0, p0, Ligz;->a:Liha;

    .line 2
    .line 3
    iget-object p0, p0, Liha;->a:Lhvn;

    .line 4
    .line 5
    iget-object p0, p0, Lhvn;->c:Lhvs;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    sget-object p0, Lhvs;->a:Lhvs;

    .line 10
    .line 11
    :cond_0
    iget-object p0, p0, Lhvs;->c:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "NetworkUsageMonitor"

    .line 14
    .line 15
    filled-new-array {v0, p0}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string v0, "%s: Unable to increment LoggingStateStore network usage for %s"

    .line 20
    .line 21
    invoke-static {p1, v0, p0}, Liey;->g(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    return-void
    .line 25
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p0, p0, Ligz;->a:Liha;

    .line 4
    .line 5
    iget-object p0, p0, Liha;->a:Lhvn;

    .line 6
    .line 7
    iget-object p0, p0, Lhvn;->c:Lhvs;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lhvs;->a:Lhvs;

    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lhvs;->c:Ljava/lang/String;

    .line 14
    .line 15
    sget p0, Liey;->a:I

    .line 16
    .line 17
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
