.class public final Lfcl;
.super Lafr;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lafr;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method protected final a()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR ABORT INTO `echo_events` (`event_id`,`entity_type`,`entity_version`,`trigger_time`,`blob`) VALUES (nullif(?, 0),?,?,?,?)"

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

.method public final synthetic b(Lajk;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p2, Lfcs;

    .line 2
    .line 3
    iget p0, p2, Lfcs;->a:I

    .line 4
    .line 5
    int-to-long v0, p0

    .line 6
    const/4 p0, 0x1

    .line 7
    invoke-interface {p1, p0, v0, v1}, Lajk;->g(IJ)V

    .line 8
    .line 9
    .line 10
    iget p0, p2, Lfcs;->b:I

    .line 11
    .line 12
    int-to-long v0, p0

    .line 13
    const/4 p0, 0x2

    .line 14
    invoke-interface {p1, p0, v0, v1}, Lajk;->g(IJ)V

    .line 15
    .line 16
    .line 17
    iget p0, p2, Lfcs;->c:I

    .line 18
    .line 19
    int-to-long v0, p0

    .line 20
    const/4 p0, 0x3

    .line 21
    invoke-interface {p1, p0, v0, v1}, Lajk;->g(IJ)V

    .line 22
    .line 23
    .line 24
    iget-wide v0, p2, Lfcs;->d:J

    .line 25
    .line 26
    const/4 p0, 0x4

    .line 27
    invoke-interface {p1, p0, v0, v1}, Lajk;->g(IJ)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p2, Lfcs;->e:[B

    .line 31
    .line 32
    invoke-interface {p1, p0}, Lajk;->o([B)V

    .line 33
    .line 34
    .line 35
    return-void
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
